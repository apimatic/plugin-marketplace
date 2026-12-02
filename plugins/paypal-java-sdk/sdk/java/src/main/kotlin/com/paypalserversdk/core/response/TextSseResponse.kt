package com.paypalserversdk.core.response

import com.paypalserversdk.core.exceptions.ResponseDeserializationException
import com.paypalserversdk.core.http.HttpResponse
import com.paypalserversdk.core.models.CallContext
import com.paypalserversdk.core.models.EventStream

internal class TextSseResponse<T : Any>
private constructor(
    private val parse: (String) -> T,
    private val sentinel: String?,
) : ResponseType<EventStream<T>> {

    override fun map(response: HttpResponse, call: CallContext): EventStream<T> {
        val frames = SseFrameReader(response, call, sentinel)
        val events = iterator {
            while (true) {
                val frame = frames.next() ?: break
                val text = String(frame, Charsets.UTF_8)
                val event =
                    try {
                        parse(text)
                    } catch (failure: RuntimeException) {
                        throw ResponseDeserializationException(
                            "$call received a Server-Sent Events frame that could not be parsed: '$text'",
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
        fun string(sentinel: String? = null): ResponseType<EventStream<String>> =
            TextSseResponse({ text -> text }, sentinel)

        fun <T : Any> of(
            parse: (String) -> T,
            sentinel: String? = null,
        ): ResponseType<EventStream<T>> = TextSseResponse({ text -> parse(text.trim()) }, sentinel)
    }
}
