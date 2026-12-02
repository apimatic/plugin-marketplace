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

class GetSetupTokenError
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
    ): ApiErrorException = GetSetupTokenException(message, call, statusCode, headers, this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GetSetupTokenError &&
                errorValue == other.errorValue &&
                rawErrorValue == other.rawErrorValue)

    override fun hashCode(): Int = Objects.hash(errorValue, rawErrorValue)

    override fun toString(): String =
        "GetSetupTokenError{error=$errorValue, rawError=$rawErrorValue}"

    internal companion object {
        private fun create(response: HttpResponse, call: CallContext): GetSetupTokenError =
            when (response.statusCode) {
                403,
                404,
                422,
                500 -> GetSetupTokenError(JsonResponse.of<Error>().map(response, call), null)
                else -> GetSetupTokenError(null, RawErrorType.map(response, call))
            }

        val errorType: ErrorType<GetSetupTokenError> = ErrorType(::create)
    }
}

class GetSetupTokenException
internal constructor(
    message: String,
    call: CallContext,
    statusCode: Int,
    headers: Map<String, List<String>>,
    override val error: GetSetupTokenError,
) : ApiErrorException(message, call, statusCode, headers)
