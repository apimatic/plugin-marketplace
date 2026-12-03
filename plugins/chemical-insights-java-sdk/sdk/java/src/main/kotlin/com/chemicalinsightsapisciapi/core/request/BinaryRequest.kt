package com.chemicalinsightsapisciapi.core.request

import com.chemicalinsightsapisciapi.core.http.HttpRequestBody
import com.chemicalinsightsapisciapi.core.models.BinaryContent
import java.io.OutputStream

internal class BinaryRequest
private constructor(
    private val content: BinaryContent?,
    private val declaredMediaType: String?,
) : RequestType {

    override val canRetry = content == null

    override fun toHttpRequestBody(): HttpRequestBody? {
        if (content == null) return null
        val mediaType = content.contentType ?: declaredMediaType ?: OCTET_STREAM
        return object : HttpRequestBody {
            override val contentType = mediaType

            override fun writeTo(outputStream: OutputStream) {
                content.stream.copyTo(outputStream)
            }
        }
    }

    companion object {
        const val OCTET_STREAM = "application/octet-stream"

        fun of(content: BinaryContent?): RequestType = BinaryRequest(content, null)

        fun of(content: BinaryContent?, declaredMediaType: String): RequestType =
            BinaryRequest(content, declaredMediaType)
    }
}
