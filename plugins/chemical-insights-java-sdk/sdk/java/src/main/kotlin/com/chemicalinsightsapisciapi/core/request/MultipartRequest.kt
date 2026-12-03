package com.chemicalinsightsapisciapi.core.request

import com.chemicalinsightsapisciapi.core.ParameterFlattener
import com.chemicalinsightsapisciapi.core.http.HttpRequestBody
import com.chemicalinsightsapisciapi.core.json.SdkJson
import com.chemicalinsightsapisciapi.core.models.BinaryContent
import com.chemicalinsightsapisciapi.core.models.MultipartParam
import com.chemicalinsightsapisciapi.core.models.Param
import java.io.OutputStream
import java.util.UUID
import kotlinx.serialization.json.JsonElement

internal class MultipartRequest private constructor(private val parts: List<MultipartParam>) :
    RequestType {

    override val canRetry = parts.none { (_, value) ->
        value is BinaryContent || (value is Iterable<*> && value.isFileList())
    }

    override fun toHttpRequestBody(): HttpRequestBody {
        val boundary = UUID.randomUUID().toString()
        val bodyParts = parts.flatMap { (key, value, contentType) ->
            val mediaType = contentType?.substringBefore(';')?.trim()
            when {
                value == null -> emptyList()
                key == null -> textParts(Param(null, value), mediaType)
                value is BinaryContent -> listOf(filePart(key, value, mediaType))
                value is Iterable<*> && value.isFileList() ->
                    value.map { item ->
                        filePart(
                            key,
                            item as BinaryContent,
                            mediaType,
                        )
                    }

                mediaType != null && mediaType.isJson() -> listOf(jsonPart(key, value, mediaType))
                else -> textParts(Param(key, value), mediaType)
            }
        }
        return object : HttpRequestBody {
            override val contentType = "multipart/form-data; boundary=$boundary"
            override val contentLength =
                if (bodyParts.all { bodyPart -> bodyPart.contentLength >= 0 })
                    framedLength(boundary, bodyParts)
                else -1L
            override val repeatable = bodyParts.none { bodyPart -> bodyPart is BodyPart.File }

            override fun writeTo(outputStream: OutputStream) {
                for (bodyPart in bodyParts) {
                    outputStream.write(header(boundary, bodyPart))
                    bodyPart.writeContent(outputStream)
                    outputStream.write(CRLF)
                }
                outputStream.write(closing(boundary))
            }
        }
    }

    private fun filePart(
        name: String,
        content: BinaryContent,
        declaredMediaType: String?,
    ): BodyPart {
        val fileName =
            content.fileName?.let { fileName ->
                "; filename=\"${fileName.escapeForDisposition()}\""
            } ?: ""
        val disposition = "name=\"${name.escapeForDisposition()}\"$fileName"
        return BodyPart.File(
            disposition,
            content.contentType ?: declaredMediaType ?: OCTET_STREAM,
            content,
        )
    }

    private fun jsonPart(name: String, value: Any, mediaType: String): BodyPart {
        val json =
            SdkJson.instance.encodeToString(JsonElement.serializer(), SdkJson.toJsonElement(value))
        return BodyPart.Encoded(
            "name=\"${name.escapeForDisposition()}\"",
            mediaType,
            json.toByteArray(Charsets.UTF_8),
        )
    }

    private fun textParts(param: Param, mediaType: String?): List<BodyPart> =
        ParameterFlattener.flatten(param).map { field ->
            BodyPart.Encoded(
                "name=\"${field.key.escapeForDisposition()}\"",
                mediaType ?: "text/plain",
                field.text.toByteArray(Charsets.UTF_8),
            )
        }

    private fun header(boundary: String, bodyPart: BodyPart): ByteArray =
        ("--$boundary\r\n" +
                "Content-Disposition: form-data; ${bodyPart.disposition}\r\n" +
                "Content-Type: ${bodyPart.contentType}\r\n" +
                "\r\n")
            .toByteArray(Charsets.UTF_8)

    // A body with no parts is the closing delimiter alone, as an empty form is sent.
    private fun closing(boundary: String): ByteArray =
        "--$boundary--\r\n".toByteArray(Charsets.UTF_8)

    private fun framedLength(boundary: String, bodyParts: List<BodyPart>): Long =
        bodyParts.sumOf { bodyPart ->
            header(
                    boundary,
                    bodyPart,
                )
                .size + bodyPart.contentLength + CRLF.size
        } + closing(boundary).size

    private fun Iterable<*>.isFileList(): Boolean = any() && all { item -> item is BinaryContent }

    private fun String.isJson(): Boolean =
        equals("application/json", ignoreCase = true) || endsWith("+json", ignoreCase = true)

    private fun String.escapeForDisposition(): String =
        replace("\"", "%22").replace("\r", "%0D").replace("\n", "%0A")

    private sealed class BodyPart(val disposition: String, val contentType: String) {
        init {
            require('\r' !in contentType && '\n' !in contentType) {
                "A part's content type cannot contain CR or LF: $contentType"
            }
        }

        abstract val contentLength: Long

        abstract fun writeContent(outputStream: OutputStream)

        class Encoded(disposition: String, contentType: String, private val bytes: ByteArray) :
            BodyPart(disposition, contentType) {
            override val contentLength = bytes.size.toLong()

            override fun writeContent(outputStream: OutputStream) = outputStream.write(bytes)
        }

        class File(disposition: String, contentType: String, private val content: BinaryContent) :
            BodyPart(disposition, contentType) {
            override val contentLength = -1L

            override fun writeContent(outputStream: OutputStream) {
                content.stream.copyTo(outputStream)
            }
        }
    }

    companion object {
        private const val OCTET_STREAM = "application/octet-stream"
        private val CRLF = "\r\n".toByteArray(Charsets.UTF_8)

        fun of(parts: List<MultipartParam>): RequestType = MultipartRequest(parts)
    }
}
