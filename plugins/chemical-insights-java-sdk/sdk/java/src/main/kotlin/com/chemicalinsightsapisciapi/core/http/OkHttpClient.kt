package com.chemicalinsightsapisciapi.core.http

import java.io.FilterInputStream
import java.io.IOException
import java.io.InputStream
import java.io.InterruptedIOException
import java.net.SocketTimeoutException
import java.time.Duration
import java.util.concurrent.CancellationException
import java.util.concurrent.CompletableFuture
import java.util.concurrent.TimeUnit
import okhttp3.Call
import okhttp3.Callback
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Request
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import okio.AsyncTimeout
import okio.BufferedSink

class OkHttpClient
@JvmOverloads
constructor(
    okHttpClient: okhttp3.OkHttpClient,
    private val timeout: Duration? = null,
) : HttpClient {

    private val okHttpClient: okhttp3.OkHttpClient =
        okHttpClient.newBuilder().retryOnConnectionFailure(false).build()

    /**
     * A cancelled call throws [CancellationException], with what OkHttp reported as its cause. A
     * call whose headers do not arrive within this client's timeout fails with an
     * [InterruptedIOException].
     */
    @Throws(IOException::class)
    override fun execute(request: HttpRequest): HttpResponse =
        request.body.use {
            val call = okHttpClient.newCall(request.toOkHttp())
            val registration = request.cancellation.onCancel { call.cancel() }
            val timer = AttemptTimer(call, timeout)
            timer.enter()
            val response =
                try {
                    call.execute()
                } catch (failure: IOException) {
                    registration.unregister()
                    throw failureOf(request, call, timer.stop(), failure)
                }
            val ranOut = timer.stop()
            val received = response.toHttpResponse(call, registration)
            if (ranOut != null) {
                // The headers arrived as the limit ran out, and the timer has cancelled the call
                // under them.
                received.close()
                throw TransportTimeoutException(ranOut, null)
            }
            received
        }

    /**
     * A cancelled call cancels the returned future. A call whose headers do not arrive within this
     * client's timeout, counted from this method, fails the future with an
     * [InterruptedIOException].
     */
    override fun executeAsync(request: HttpRequest): CompletableFuture<HttpResponse> {
        val future = CompletableFuture<HttpResponse>()

        val call = okHttpClient.newCall(request.toOkHttp())
        val registration = request.cancellation.onCancel { call.cancel() }
        val timer = AttemptTimer(call, timeout)
        timer.enter()
        call.enqueue(
            object : Callback {
                override fun onResponse(call: Call, response: Response) {
                    val ranOut = timer.stop()
                    val received = response.toHttpResponse(call, registration)
                    if (ranOut != null) {
                        // The headers arrived as the limit ran out, and the timer has cancelled the
                        // call under them.
                        received.close()
                        future.completeExceptionally(TransportTimeoutException(ranOut, null))
                        return
                    }
                    if (!future.complete(received)) received.close()
                }

                override fun onFailure(call: Call, e: IOException) {
                    registration.unregister()
                    val ended = failureOf(request, call, timer.stop(), e)
                    if (ended is CancellationException) future.cancel(false)
                    else future.completeExceptionally(ended)
                }
            }
        )

        future.whenComplete { _, e ->
            if (e is CancellationException) {
                call.cancel()
            }
            request.body?.close()
        }

        return future
    }

    private fun HttpRequest.toOkHttp(): Request {
        val builder =
            Request.Builder()
                .url(uri.toString())
                .method(method.name, body?.toOkHttp() ?: emptyBodyFor(method))
        headers.forEach { (name, values) ->
            values.forEach { value -> builder.addHeader(name, value) }
        }
        return builder.build()
    }

    private fun HttpRequestBody.toOkHttp(): RequestBody =
        object : RequestBody() {
            override fun contentType(): MediaType? = this@toOkHttp.contentType?.toMediaType()

            override fun contentLength(): Long = this@toOkHttp.contentLength

            // OkHttp replays a body on connection retries, 307/308, 408 and 503 unless it is
            // one-shot.
            override fun isOneShot(): Boolean = !this@toOkHttp.repeatable

            override fun writeTo(sink: BufferedSink) = this@toOkHttp.writeTo(sink.outputStream())
        }

    // OkHttp rejects POST, PUT and PATCH without a body, so a body-less request gets an empty one.
    private fun emptyBodyFor(method: HttpMethod): RequestBody? =
        when (method) {
            HttpMethod.POST,
            HttpMethod.PUT,
            HttpMethod.PATCH -> EMPTY_BODY
            else -> null
        }

    // What a failed call ended as, told by the call's state and never by the exception's message.
    // The request's token fired: a cancel. This client's timeout ran out, [ranOut] being that
    // limit: a timeout, though the timer cancelled the call to end it. OkHttp cancelled the call
    // and reports anything but its own timeout, which arrives as an InterruptedIOException: a
    // cancel from outside the SDK. Anything else is the failure itself.
    private fun failureOf(
        request: HttpRequest,
        call: Call,
        ranOut: Duration?,
        failure: IOException,
    ): Throwable =
        when {
            request.cancellation.isCancelled ->
                CancellationException("The call was cancelled.").initCause(failure)
            ranOut != null -> TransportTimeoutException(ranOut, failure)
            call.isCanceled() && failure !is InterruptedIOException ->
                CancellationException("The call was cancelled.").initCause(failure)
            else -> failure
        }

    private fun Response.toHttpResponse(
        call: Call,
        registration: CancellationToken.Registration,
    ): HttpResponse {
        // The read timeout the call ran under. Zero is no limit.
        val readLimit = Duration.ofMillis(okHttpClient.readTimeoutMillis.toLong())
        return HttpResponse(
            code,
            headers.toMultimap(),
            ResponseBodyStream(
                body.byteStream(),
                call,
                registration,
                readLimit.takeUnless(Duration::isZero),
            ),
        )
    }

    /**
     * Times a call until its response headers arrive, and cancels the call when the limit runs out
     * first.
     */
    private class AttemptTimer(private val call: Call, private val limit: Duration?) :
        AsyncTimeout() {
        init {
            if (limit != null) timeout(limit.toMillis().coerceAtLeast(1), TimeUnit.MILLISECONDS)
        }

        override fun timedOut() = call.cancel()

        /** Stops the clock; answers the limit when it ran out first, and null otherwise. */
        fun stop(): Duration? = if (exit()) limit else null
    }

    /**
     * The response body, never closed under a read. OkHttp's stream may be closed by any thread but
     * not while another thread is reading it, so a close that arrives during a read cancels the
     * call instead, which is safe from any thread: the read then fails and the reader closes the
     * stream on its way out. With no read in progress the stream is closed as OkHttp closes it,
     * which keeps the connection when little of the body is left. The call stays cancellable while
     * the body is open, so the token's registration ends when the stream is closed. A read that
     * waits longer than the read timeout the call ran under, [readLimit], fails with
     * [TransportTimeoutException].
     */
    private class ResponseBodyStream(
        body: InputStream,
        private val call: Call,
        private val registration: CancellationToken.Registration,
        private val readLimit: Duration?,
    ) : FilterInputStream(body) {

        private val lock = Any()
        private var reads = 0
        private var closed = false

        override fun read(): Int {
            synchronized(lock) {
                if (closed) throw IOException("The response body is closed.")
                reads++
            }
            try {
                return super.read()
            } catch (failure: SocketTimeoutException) {
                throw if (readLimit != null) TransportTimeoutException(readLimit, failure)
                else failure
            } finally {
                val closeNow = synchronized(lock) { --reads == 0 && closed }
                if (closeNow) {
                    try {
                        super.close()
                    } finally {
                        registration.unregister()
                    }
                }
            }
        }

        override fun read(buffer: ByteArray, offset: Int, length: Int): Int {
            synchronized(lock) {
                if (closed) throw IOException("The response body is closed.")
                reads++
            }
            try {
                return super.read(buffer, offset, length)
            } catch (failure: SocketTimeoutException) {
                throw if (readLimit != null) TransportTimeoutException(readLimit, failure)
                else failure
            } finally {
                val closeNow = synchronized(lock) { --reads == 0 && closed }
                if (closeNow) {
                    try {
                        super.close()
                    } finally {
                        registration.unregister()
                    }
                }
            }
        }

        override fun close() {
            val closeNow =
                synchronized(lock) {
                    if (closed) return
                    closed = true
                    reads == 0
                }
            if (!closeNow) {
                call.cancel()
                return
            }
            try {
                super.close()
            } finally {
                registration.unregister()
            }
        }
    }

    private companion object {
        val EMPTY_BODY: RequestBody = ByteArray(0).toRequestBody(null)
    }
}
