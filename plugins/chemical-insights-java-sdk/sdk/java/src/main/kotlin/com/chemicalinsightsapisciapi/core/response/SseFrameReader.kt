package com.chemicalinsightsapisciapi.core.response

import com.chemicalinsightsapisciapi.core.exceptions.SdkConnectionException
import com.chemicalinsightsapisciapi.core.exceptions.SdkTimeoutException
import com.chemicalinsightsapisciapi.core.http.HttpResponse
import com.chemicalinsightsapisciapi.core.http.TransportTimeoutException
import com.chemicalinsightsapisciapi.core.models.CallContext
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
