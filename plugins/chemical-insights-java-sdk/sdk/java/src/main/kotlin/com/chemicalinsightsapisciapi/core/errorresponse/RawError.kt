package com.chemicalinsightsapisciapi.core.errorresponse

import com.chemicalinsightsapisciapi.core.exceptions.ApiErrorException
import com.chemicalinsightsapisciapi.core.exceptions.RawErrorException
import com.chemicalinsightsapisciapi.core.http.HttpResponse
import com.chemicalinsightsapisciapi.core.models.CallContext
import java.nio.ByteBuffer
import java.util.Optional

class RawError internal constructor(val statusCode: Int, private val content: ByteArray) :
    ApiError() {

    fun bytes(): ByteBuffer = ByteBuffer.wrap(content).asReadOnlyBuffer()

    fun string(): String = String(content, Charsets.UTF_8)

    override fun rawError(): Optional<RawError> = Optional.of(this)

    @JvmSynthetic
    override fun toException(
        message: String,
        call: CallContext,
        statusCode: Int,
        headers: Map<String, List<String>>,
    ): ApiErrorException = RawErrorException(message, call, statusCode, headers, this)

    override fun toString(): String = "RawError(statusCode=$statusCode, length=${content.size})"
}

internal object RawErrorType : ErrorType<RawError> {
    override fun map(response: HttpResponse, call: CallContext): RawError = response.use {
        RawError(response.statusCode, response.body.readBytes())
    }
}
