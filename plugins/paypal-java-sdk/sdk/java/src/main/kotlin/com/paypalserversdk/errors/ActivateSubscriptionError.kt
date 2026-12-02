package com.paypalserversdk.errors

import com.paypalserversdk.core.errorresponse.ApiError
import com.paypalserversdk.core.errorresponse.ErrorType
import com.paypalserversdk.core.errorresponse.RawError
import com.paypalserversdk.core.errorresponse.RawErrorType
import com.paypalserversdk.core.exceptions.ApiErrorException
import com.paypalserversdk.core.http.HttpResponse
import com.paypalserversdk.core.models.CallContext
import com.paypalserversdk.core.response.JsonResponse
import com.paypalserversdk.models.SubscriptionError
import java.util.Objects
import java.util.Optional

class ActivateSubscriptionError
private constructor(
    private val subscriptionErrorValue: SubscriptionError?,
    private val rawErrorValue: RawError?,
) : ApiError() {

    fun subscriptionError(): Optional<SubscriptionError> =
        Optional.ofNullable(subscriptionErrorValue)

    override fun rawError(): Optional<RawError> = Optional.ofNullable(rawErrorValue)

    @JvmSynthetic
    override fun toException(
        message: String,
        call: CallContext,
        statusCode: Int,
        headers: Map<String, List<String>>,
    ): ApiErrorException = ActivateSubscriptionException(message, call, statusCode, headers, this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ActivateSubscriptionError &&
                subscriptionErrorValue == other.subscriptionErrorValue &&
                rawErrorValue == other.rawErrorValue)

    override fun hashCode(): Int = Objects.hash(subscriptionErrorValue, rawErrorValue)

    override fun toString(): String =
        "ActivateSubscriptionError{subscriptionError=$subscriptionErrorValue, rawError=$rawErrorValue}"

    internal companion object {
        private fun create(response: HttpResponse, call: CallContext): ActivateSubscriptionError =
            when (response.statusCode) {
                400,
                401,
                403,
                404,
                422,
                500 ->
                    ActivateSubscriptionError(
                        JsonResponse.of<SubscriptionError>().map(response, call),
                        null,
                    )
                else -> ActivateSubscriptionError(null, RawErrorType.map(response, call))
            }

        val errorType: ErrorType<ActivateSubscriptionError> = ErrorType(::create)
    }
}

class ActivateSubscriptionException
internal constructor(
    message: String,
    call: CallContext,
    statusCode: Int,
    headers: Map<String, List<String>>,
    override val error: ActivateSubscriptionError,
) : ApiErrorException(message, call, statusCode, headers)
