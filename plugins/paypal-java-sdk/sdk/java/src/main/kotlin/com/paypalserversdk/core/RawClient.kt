package com.paypalserversdk.core

import com.paypalserversdk.core.auth.AuthOutcome
import com.paypalserversdk.core.auth.AuthScheme
import com.paypalserversdk.core.auth.invalidate
import com.paypalserversdk.core.errorresponse.ApiError
import com.paypalserversdk.core.errorresponse.ErrorType
import com.paypalserversdk.core.exceptions.AuthException
import com.paypalserversdk.core.exceptions.ResponseDeserializationException
import com.paypalserversdk.core.exceptions.SdkConnectionException
import com.paypalserversdk.core.exceptions.SdkTimeoutException
import com.paypalserversdk.core.http.CancellationToken
import com.paypalserversdk.core.http.ConfiguredHttpClient
import com.paypalserversdk.core.http.HttpMethod
import com.paypalserversdk.core.http.HttpRequest
import com.paypalserversdk.core.http.TransportTimeoutException
import com.paypalserversdk.core.models.ApiResult
import com.paypalserversdk.core.models.CallContext
import com.paypalserversdk.core.models.HeaderParam
import com.paypalserversdk.core.models.Param
import com.paypalserversdk.core.models.TemplateParam
import com.paypalserversdk.core.models.UrlTemplate
import com.paypalserversdk.core.request.RequestType
import com.paypalserversdk.core.response.ResponseType
import com.paypalserversdk.core.retry.Attempt
import com.paypalserversdk.core.retry.RetryConfiguration
import com.paypalserversdk.core.retry.RetryPolicy
import java.io.IOException
import java.time.Clock
import java.util.concurrent.CancellationException
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CompletionException
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.serialization.SerializationException

internal class RawClient(
    private val httpClient: ConfiguredHttpClient,
    private val uriFactory: UriFactory,
    private val headersFactory: HeadersFactory,
    private val retry: RetryConfiguration,
    private val clock: Clock,
) : AutoCloseable {

    private val closed = AtomicBoolean()

    fun <T, E : ApiError> execute(
        urlTemplate: UrlTemplate,
        templateParams: List<TemplateParam>,
        queryParams: List<Param>,
        headerParams: List<HeaderParam>,
        method: HttpMethod,
        requestType: RequestType,
        responseType: ResponseType<T>,
        errorType: ErrorType<E>,
        auth: AuthScheme,
    ): T =
        executeResult(
                urlTemplate,
                templateParams,
                queryParams,
                headerParams,
                method,
                requestType,
                responseType,
                errorType,
                auth,
            )
            .responseOrThrow()

    fun <T, E : ApiError> executeResult(
        urlTemplate: UrlTemplate,
        templateParams: List<TemplateParam>,
        queryParams: List<Param>,
        headerParams: List<HeaderParam>,
        method: HttpMethod,
        requestType: RequestType,
        responseType: ResponseType<T>,
        errorType: ErrorType<E>,
        auth: AuthScheme,
    ): ApiResult<T, E> {
        val uri = uriFactory.create(urlTemplate, templateParams, queryParams)
        val call = CallContext.of(method, uri)
        val retryPolicy = RetryPolicy(retry, clock)

        val response =
            try {
                retryPolicy.execute(method, auth, requestType.canRetry) {
                    // A retry or a re-send scheduled before the client closed is not sent.
                    check(!closed.get()) { "The client is closed." }
                    val requestBuilder = HttpRequest.builder(method, uri)
                    headersFactory.create(headerParams).forEach { (name, value) ->
                        requestBuilder.addHeader(name, value)
                    }

                    val outcome =
                        try {
                            auth.apply(requestBuilder)
                        } catch (failure: AuthException) {
                            throw failure
                        } catch (failure: Exception) {
                            throw AuthException.faulted(call, failure)
                        }
                    if (outcome is AuthOutcome.Unsatisfied)
                        throw AuthException.unsatisfied(call, outcome.schemes)

                    val request = requestBuilder.body(requestType.toHttpRequestBody()).build()

                    // The client closed while this attempt was authenticating.
                    check(!closed.get()) { "The client is closed." }
                    try {
                        val received = httpClient.execute(request)
                        // A 401 drops the token the request carried, so a re-send is authenticated
                        // with a new one.
                        if (received.statusCode == 401) auth.invalidate(request)
                        Attempt.Responded(received)
                    } catch (failure: IOException) {
                        Attempt.Faulted(failure)
                    }
                }
            } catch (failure: TransportTimeoutException) {
                throw SdkTimeoutException.noResponse(call, failure.limit, failure)
            } catch (failure: IOException) {
                throw SdkConnectionException(call, failure)
            }
        try {
            return if (response.statusCode in 200..299) {
                ApiResult.Success(
                    responseType.map(response, call),
                    response.statusCode,
                    response.headers,
                )
            } else {
                ApiResult.Failure(
                    errorType.map(response, call),
                    response.statusCode,
                    response.headers,
                    call,
                )
            }
        } catch (failure: SerializationException) {
            throw ResponseDeserializationException(
                "$call returned ${response.statusCode}, but its body could not be read: ${failure.message}",
                call,
                response.statusCode,
                response.headers,
                failure,
            )
        } catch (failure: TransportTimeoutException) {
            throw SdkTimeoutException.idleBody(call, failure.limit, failure)
        } catch (failure: IOException) {
            throw SdkConnectionException(call, failure)
        }
    }

    fun <T, E : ApiError> executeAsync(
        urlTemplate: UrlTemplate,
        templateParams: List<TemplateParam>,
        queryParams: List<Param>,
        headerParams: List<HeaderParam>,
        method: HttpMethod,
        requestType: RequestType,
        responseType: ResponseType<T>,
        errorType: ErrorType<E>,
        auth: AuthScheme,
        cancellation: CancellationToken = CancellationToken(),
    ): CompletableFuture<T> {
        val result = CallFuture<T>(cancellation)
        executeResultAsync(
                urlTemplate,
                templateParams,
                queryParams,
                headerParams,
                method,
                requestType,
                responseType,
                errorType,
                auth,
                cancellation,
            )
            .thenAccept { completed ->
                val value = completed.responseOrThrow()
                // The caller completed the future first, so the value reaches nobody.
                if (!result.complete(value)) responseType.discard(value)
            }
            .exceptionally { failure ->
                result.completeExceptionally(failure.cause ?: failure)
                null
            }
        return result
    }

    fun <T, E : ApiError> executeResultAsync(
        urlTemplate: UrlTemplate,
        templateParams: List<TemplateParam>,
        queryParams: List<Param>,
        headerParams: List<HeaderParam>,
        method: HttpMethod,
        requestType: RequestType,
        responseType: ResponseType<T>,
        errorType: ErrorType<E>,
        auth: AuthScheme,
        cancellation: CancellationToken = CancellationToken(),
    ): CompletableFuture<ApiResult<T, E>> {
        val uri = uriFactory.create(urlTemplate, templateParams, queryParams)
        val call = CallContext.of(method, uri)
        val retryPolicy = RetryPolicy(retry, clock)
        val result = CallFuture<ApiResult<T, E>>(cancellation)

        // One attempt: a new request, authenticated again, sent once. The policy runs it until the
        // response is final.
        retryPolicy
            .executeAsync(method, auth, requestType.canRetry, cancellation) {
                // A retry or a re-send scheduled before the client closed is not sent.
                check(!closed.get()) { "The client is closed." }
                val requestBuilder = HttpRequest.builder(method, uri).cancellation(cancellation)
                headersFactory.create(headerParams).forEach { (name, value) ->
                    requestBuilder.addHeader(name, value)
                }

                auth
                    .applyAsync(requestBuilder)
                    .exceptionally { failure ->
                        // A scheme's own future fails with the exception itself, a derived one with
                        // a wrapper around it.
                        val cause =
                            if (failure is CompletionException) failure.cause ?: failure
                            else failure
                        throw when (cause) {
                            is AuthException,
                            is CancellationException -> cause

                            else -> AuthException.faulted(call, cause)
                        }
                    }
                    .thenCompose { outcome ->
                        if (outcome is AuthOutcome.Unsatisfied)
                            throw AuthException.unsatisfied(call, outcome.schemes)
                        cancellation.throwIfCancelled()

                        val body = requestType.toHttpRequestBody()
                        val request = requestBuilder.body(body).build()

                        // The client closed while this attempt was authenticating.
                        check(!closed.get()) { "The client is closed." }
                        val sending = httpClient.executeAsync(request)
                        // A transport that does not read the request's token is still stopped
                        // through its own future.
                        val registration = cancellation.onCancel { sending.cancel(true) }
                        sending.handle { received, failure ->
                            registration.unregister()
                            val cause =
                                if (failure is CompletionException) failure.cause ?: failure
                                else failure
                            when (cause) {
                                null -> {
                                    // A 401 drops the token the request carried, so a re-send is
                                    // authenticated with a new one.
                                    if (received.statusCode == 401) auth.invalidate(request)
                                    Attempt.Responded(received)
                                }

                                is IOException -> Attempt.Faulted(cause)
                                else -> throw cause
                            }
                        }
                    }
            }
            .thenAccept { response ->
                // The caller cancelled or completed the future while the response was on its way.
                if (result.isDone) {
                    response.close()
                    return@thenAccept
                }
                try {
                    val completed: ApiResult<T, E> =
                        if (response.statusCode in 200..299) {
                            ApiResult.Success(
                                responseType.map(response, call),
                                response.statusCode,
                                response.headers,
                            )
                        } else {
                            ApiResult.Failure(
                                errorType.map(response, call),
                                response.statusCode,
                                response.headers,
                                call,
                            )
                        }
                    // Closing the response releases whatever the value still holds open on it.
                    if (!result.complete(completed)) response.close()
                } catch (failure: SerializationException) {
                    throw ResponseDeserializationException(
                        "$call returned ${response.statusCode}, but its body could not be read: ${failure.message}",
                        call,
                        response.statusCode,
                        response.headers,
                        failure,
                    )
                } catch (failure: TransportTimeoutException) {
                    throw SdkTimeoutException.idleBody(call, failure.limit, failure)
                }
            }
            .exceptionally { failure ->
                val cause = failure.cause ?: failure
                result.completeExceptionally(
                    when (cause) {
                        is TransportTimeoutException ->
                            SdkTimeoutException.noResponse(call, cause.limit, cause)

                        is IOException -> SdkConnectionException(call, cause)
                        else -> cause
                    }
                )
                null
            }
        return result
    }

    // Calls are refused before the HttpClient is closed.
    override fun close() {
        closed.set(true)
        httpClient.close()
    }
}
