package com.chemicalinsightsapisciapi.core.errorresponse

import com.chemicalinsightsapisciapi.core.http.HttpResponse
import com.chemicalinsightsapisciapi.core.models.CallContext
import com.chemicalinsightsapisciapi.core.response.ResponseType
import com.chemicalinsightsapisciapi.core.response.fileName
import com.chemicalinsightsapisciapi.core.response.header
import java.nio.ByteBuffer

/**
 * A declared binary error body, read whole: the bytes with the `Content-Type` and
 * `Content-Disposition` file name.
 */
class ErrorByteContent
internal constructor(
    private val content: ByteArray,
    @get:JvmName("contentType") val contentType: String?,
    @get:JvmName("fileName") val fileName: String?,
) {

    fun bytes(): ByteBuffer = ByteBuffer.wrap(content).asReadOnlyBuffer()

    override fun toString(): String =
        "ErrorByteContent{contentType=$contentType, fileName=$fileName, length=${content.size}}"
}

internal object ErrorByteResponse : ResponseType<ErrorByteContent> {
    override fun map(response: HttpResponse, call: CallContext): ErrorByteContent = response.use {
        ErrorByteContent(
            response.body.readBytes(),
            response.header("Content-Type"),
            fileName(response.header("Content-Disposition")),
        )
    }

    override fun discard(value: ErrorByteContent) {}
}
