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

class GetRefundError
private constructor(
    private val errorValue: Error?,
    private val noContentValue: RawError?,
    private val rawErrorValue: RawError?,
) : ApiError() {

    fun error(): Optional<Error> = Optional.ofNullable(errorValue)

    fun noContent(): Optional<RawError> = Optional.ofNullable(noContentValue)

    override fun rawError(): Optional<RawError> = Optional.ofNullable(rawErrorValue)

    @JvmSynthetic
    override fun toException(
        message: String,
        call: CallContext,
        statusCode: Int,
        headers: Map<String, List<String>>,
    ): ApiErrorException = GetRefundException(message, call, statusCode, headers, this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GetRefundError &&
                errorValue == other.errorValue &&
                noContentValue == other.noContentValue &&
                rawErrorValue == other.rawErrorValue)

    override fun hashCode(): Int = Objects.hash(errorValue, noContentValue, rawErrorValue)

    override fun toString(): String =
        "GetRefundError{error=$errorValue, noContent=$noContentValue, rawError=$rawErrorValue}"

    internal companion object {
        private fun ofError(value: Error): GetRefundError = GetRefundError(value, null, null)

        private fun ofNoContent(value: RawError): GetRefundError = GetRefundError(null, value, null)

        private fun ofFallback(value: RawError): GetRefundError = GetRefundError(null, null, value)

        private fun create(response: HttpResponse, call: CallContext): GetRefundError =
            when (response.statusCode) {
                401,
                403,
                404 -> ofError(JsonResponse.of<Error>().map(response, call))
                500 -> ofNoContent(RawErrorType.map(response, call))
                else -> ofFallback(RawErrorType.map(response, call))
            }

        val errorType: ErrorType<GetRefundError> = ErrorType(::create)
    }
}

class GetRefundException
internal constructor(
    message: String,
    call: CallContext,
    statusCode: Int,
    headers: Map<String, List<String>>,
    override val error: GetRefundError,
) : ApiErrorException(message, call, statusCode, headers)
