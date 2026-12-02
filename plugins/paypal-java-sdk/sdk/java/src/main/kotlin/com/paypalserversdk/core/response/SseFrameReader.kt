package com.paypalserversdk.core.response

import com.paypalserversdk.core.exceptions.SdkConnectionException
import com.paypalserversdk.core.exceptions.SdkTimeoutException
import com.paypalserversdk.core.http.HttpResponse
import com.paypalserversdk.core.http.TransportTimeoutException
import com.paypalserversdk.core.models.CallContext
import java.io.Closeable
import java.io.IOException

internal class SseFrameReader(
    private val response: HttpResponse,
    private val call: CallContext,
    sentinel: String?,
) : Closeable {

    private val parser = SseParser(response.body)
    private val sentinelBytes: ByteArray? = sentinel?.toByteArray(Charsets.UTF_8)

    fun next(): ByteArray? {
        val frame =
            try {
                parser.next()
            } catch (failure: TransportTimeoutException) {
                throw SdkTimeoutException.idleStream(call, failure.limit, failure)
            } catch (failure: IOException) {
                throw SdkConnectionException(call, failure)
            }
        if (frame == null) return null
        return if (sentinelBytes != null && frame.contentEquals(sentinelBytes)) null else frame
    }

    override fun close() {
        try {
            response.close()
        } catch (failure: IOException) {
            throw SdkConnectionException(call, failure)
        }
    }
}
