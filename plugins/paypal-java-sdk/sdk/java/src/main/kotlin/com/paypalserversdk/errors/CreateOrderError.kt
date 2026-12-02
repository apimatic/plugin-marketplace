package com.paypalserversdk.errors

import com.paypalserversdk.core.errorresponse.ApiError
import com.paypalserversdk.core.errorresponse.ErrorType
import com.paypalserversdk.core.errorresponse.RawError
import com.paypalserversdk.core.errorresponse.RawErrorType
import com.paypalserversdk.core.exceptions.ApiErrorException
import com.paypalserversdk.core.http.HttpResponse
import com.paypalserversdk.core.models.CallContext
import com.paypalserversdk.core.response.JsonResponse
import com.paypalserversdk.models.Error
import java.util.Objects
import java.util.Optional

class CreateOrderError
private constructor(private val errorValue: Error?, private val rawErrorValue: RawError?) :
    ApiError() {

    fun error(): Optional<Error> = Optional.ofNullable(errorValue)

    override fun rawError(): Optional<RawError> = Optional.ofNullable(rawErrorValue)

    @JvmSynthetic
    override fun toException(
        message: String,
        call: CallContext,
        statusCode: Int,
        headers: Map<String, List<String>>,
    ): ApiErrorException = CreateOrderException(message, call, statusCode, headers, this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CreateOrderError &&
                errorValue == other.errorValue &&
                rawErrorValue == other.rawErrorValue)

    override fun hashCode(): Int = Objects.hash(errorValue, rawErrorValue)

    override fun toString(): String = "CreateOrderError{error=$errorValue, rawError=$rawErrorValue}"

    internal companion object {
        private fun create(response: HttpResponse, call: CallContext): CreateOrderError =
            when (response.statusCode) {
                400,
                401,
                422 -> CreateOrderError(JsonResponse.of<Error>().map(response, call), null)
                else -> CreateOrderError(null, RawErrorType.map(response, call))
            }

        val errorType: ErrorType<CreateOrderError> = ErrorType(::create)
    }
}

class CreateOrderException
internal constructor(
    message: String,
    call: CallContext,
    statusCode: Int,
    headers: Map<String, List<String>>,
    override val error: CreateOrderError,
) : ApiErrorException(message, call, statusCode, headers)
