package com.chemicalinsightsapisciapi.core.request

import com.chemicalinsightsapisciapi.core.http.HttpRequestBody
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.io.OutputStream
import java.time.OffsetDateTime
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerializationStrategy
import kotlinx.serialization.serializer

internal class JsonRequest<T>
private constructor(
    private val value: T,
    private val serializer: SerializationStrategy<T>,
) : RequestType {

    override val canRetry = true

    override fun toHttpRequestBody(): HttpRequestBody {
        val bytes = SdkJson.instance.encodeToString(serializer, value).toByteArray(Charsets.UTF_8)
        return object : HttpRequestBody {
            override val contentType = "application/json; charset=utf-8"
            override val contentLength = bytes.size.toLong()
            override val repeatable = true

            override fun writeTo(outputStream: OutputStream) = outputStream.write(bytes)
        }
    }

    companion object {
        inline fun <reified T> of(value: T): RequestType =
            JsonRequest(value, SdkJson.instance.serializersModule.serializer<T>())

        inline fun <reified T> of(value: T, converter: KSerializer<OffsetDateTime>): RequestType =
            JsonRequest(value, SdkJson.serializersModule(converter).serializer<T>())
    }
}
