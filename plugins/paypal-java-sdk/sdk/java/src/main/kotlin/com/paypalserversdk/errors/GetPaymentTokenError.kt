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

class GetPaymentTokenError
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
    ): ApiErrorException = GetPaymentTokenException(message, call, statusCode, headers, this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GetPaymentTokenError &&
                errorValue == other.errorValue &&
                rawErrorValue == other.rawErrorValue)

    override fun hashCode(): Int = Objects.hash(errorValue, rawErrorValue)

    override fun toString(): String =
        "GetPaymentTokenError{error=$errorValue, rawError=$rawErrorValue}"

    internal companion object {
        private fun create(response: HttpResponse, call: CallContext): GetPaymentTokenError =
            when (response.statusCode) {
                403,
                404,
                422,
                500 -> GetPaymentTokenError(JsonResponse.of<Error>().map(response, call), null)
                else -> GetPaymentTokenError(null, RawErrorType.map(response, call))
            }

        val errorType: ErrorType<GetPaymentTokenError> = ErrorType(::create)
    }
}

class GetPaymentTokenException
internal constructor(
    message: String,
    call: CallContext,
    statusCode: Int,
    headers: Map<String, List<String>>,
    override val error: GetPaymentTokenError,
) : ApiErrorException(message, call, statusCode, headers)
