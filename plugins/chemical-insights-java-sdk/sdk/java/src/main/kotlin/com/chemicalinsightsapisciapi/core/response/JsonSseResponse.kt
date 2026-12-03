package com.chemicalinsightsapisciapi.core.response

import com.chemicalinsightsapisciapi.core.exceptions.ResponseDeserializationException
import com.chemicalinsightsapisciapi.core.http.HttpResponse
import com.chemicalinsightsapisciapi.core.json.SdkJson
import com.chemicalinsightsapisciapi.core.models.CallContext
import com.chemicalinsightsapisciapi.core.models.EventStream
import java.time.OffsetDateTime
import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.serializer

internal class JsonSseResponse<T : Any>
private constructor(
    private val deserializer: DeserializationStrategy<T>,
    private val sentinel: String?,
) : ResponseType<EventStream<T>> {

    override fun map(response: HttpResponse, call: CallContext): EventStream<T> {
        val frames = SseFrameReader(response, call, sentinel)
        val events = iterator {
            while (true) {
                val frame = frames.next() ?: break
                val event =
                    try {
                        SdkJson.instance.decodeFromString(
                            deserializer,
                            String(frame, Charsets.UTF_8),
                        )
                    } catch (failure: SerializationException) {
                        throw ResponseDeserializationException(
                            "$call received a Server-Sent Events frame that could not be read: ${failure.message}",
                            call,
                            response.statusCode,
                            response.headers,
                            failure,
                        )
                    }
                yield(event)
            }
        }
        return EventStream(events, frames)
    }

    override fun discard(value: EventStream<T>) = value.close()

    companion object {
        inline fun <reified T : Any> of(sentinel: String? = null): ResponseType<EventStream<T>> =
            JsonSseResponse(SdkJson.instance.serializersModule.serializer<T>(), sentinel)

        inline fun <reified T : Any> of(
            converter: KSerializer<OffsetDateTime>,
            sentinel: String? = null,
        ): ResponseType<EventStream<T>> =
            JsonSseResponse(SdkJson.serializersModule(converter).serializer<T>(), sentinel)
    }
}
