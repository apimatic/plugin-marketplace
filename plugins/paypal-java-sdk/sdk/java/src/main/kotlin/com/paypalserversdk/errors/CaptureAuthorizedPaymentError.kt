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

class CaptureAuthorizedPaymentError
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
    ): ApiErrorException =
        CaptureAuthorizedPaymentException(message, call, statusCode, headers, this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CaptureAuthorizedPaymentError &&
                errorValue == other.errorValue &&
                noContentValue == other.noContentValue &&
                rawErrorValue == other.rawErrorValue)

    override fun hashCode(): Int = Objects.hash(errorValue, noContentValue, rawErrorValue)

    override fun toString(): String =
        "CaptureAuthorizedPaymentError{error=$errorValue, noContent=$noContentValue, rawError=$rawErrorValue}"

    internal companion object {
        private fun ofError(value: Error): CaptureAuthorizedPaymentError =
            CaptureAuthorizedPaymentError(value, null, null)

        private fun ofNoContent(value: RawError): CaptureAuthorizedPaymentError =
            CaptureAuthorizedPaymentError(null, value, null)

        private fun ofFallback(value: RawError): CaptureAuthorizedPaymentError =
            CaptureAuthorizedPaymentError(null, null, value)

        private fun create(
            response: HttpResponse,
            call: CallContext,
        ): CaptureAuthorizedPaymentError =
            when (response.statusCode) {
                400,
                401,
                403,
                404,
                409,
                422 -> ofError(JsonResponse.of<Error>().map(response, call))
                500 -> ofNoContent(RawErrorType.map(response, call))
                else -> ofFallback(RawErrorType.map(response, call))
            }

        val errorType: ErrorType<CaptureAuthorizedPaymentError> = ErrorType(::create)
    }
}

class CaptureAuthorizedPaymentException
internal constructor(
    message: String,
    call: CallContext,
    statusCode: Int,
    headers: Map<String, List<String>>,
    override val error: CaptureAuthorizedPaymentError,
) : ApiErrorException(message, call, statusCode, headers)
