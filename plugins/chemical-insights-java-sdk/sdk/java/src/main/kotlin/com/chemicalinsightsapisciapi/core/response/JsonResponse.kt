package com.chemicalinsightsapisciapi.core.response

import com.chemicalinsightsapisciapi.core.http.HttpResponse
import com.chemicalinsightsapisciapi.core.json.SdkJson
import com.chemicalinsightsapisciapi.core.models.CallContext
import java.time.OffsetDateTime
import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.KSerializer
import kotlinx.serialization.serializer

internal class JsonResponse<T>
private constructor(private val deserializer: DeserializationStrategy<T>) : ResponseType<T> {

    // JSON is UTF-8 (RFC 8259). decodeFromString is the stable entry point; decodeFromStream is
    // experimental.
    override fun map(response: HttpResponse, call: CallContext): T = response.use {
        SdkJson.instance.decodeFromString(
            deserializer,
            String(response.body.readBytes(), Charsets.UTF_8),
        )
    }

    override fun discard(value: T) {}

    companion object {
        inline fun <reified T> of(): ResponseType<T> =
            JsonResponse(SdkJson.instance.serializersModule.serializer<T>())

        inline fun <reified T> of(converter: KSerializer<OffsetDateTime>): ResponseType<T> =
            JsonResponse(SdkJson.serializersModule(converter).serializer<T>())
    }
}
