package com.chemicalinsightsapisciapi.core.response

import com.chemicalinsightsapisciapi.core.http.HttpResponse
import com.chemicalinsightsapisciapi.core.models.CallContext
import kotlinx.serialization.SerializationException

/**
 * A `text/plain` body read whole and parsed into [T]; a value that does not parse is a codec
 * failure.
 */
internal class TextResponse<T> private constructor(private val parse: (String) -> T) :
    ResponseType<T> {
    override fun map(response: HttpResponse, call: CallContext): T {
        val text = response.use { response.body.reader().readText() }
        try {
            return parse(text)
        } catch (failure: SerializationException) {
            throw failure
        } catch (failure: RuntimeException) {
            throw SerializationException("'$text' could not be parsed", failure)
        }
    }

    override fun discard(value: T) {}

    companion object {
        val string: ResponseType<String> = TextResponse { text -> text }
        val nullableString: ResponseType<String?> = TextResponse { text ->
            text.ifBlank { null }
        }
        val long: ResponseType<Long> = of(String::toLong)

        fun <T> of(parse: (String) -> T): ResponseType<T> = TextResponse { text ->
            parse(text.trim())
        }

        fun <T : Any> nullable(parse: (String) -> T): ResponseType<T?> = TextResponse { text ->
            if (text.isBlank()) null else parse(text.trim())
        }
    }
}
