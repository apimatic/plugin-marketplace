package com.chemicalinsightsapisciapi.core.request

import com.chemicalinsightsapisciapi.core.http.HttpRequestBody
import java.io.OutputStream

internal class TextRequest(text: String) : RequestType {
    private val bytes = text.toByteArray(Charsets.UTF_8)

    override val canRetry = true

    override fun toHttpRequestBody(): HttpRequestBody =
        object : HttpRequestBody {
            override val contentType = "text/plain; charset=utf-8"
            override val contentLength = bytes.size.toLong()
            override val repeatable = true

            override fun writeTo(outputStream: OutputStream) = outputStream.write(bytes)
        }
}
