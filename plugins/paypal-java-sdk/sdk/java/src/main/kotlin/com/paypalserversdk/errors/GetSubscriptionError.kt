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

class GetSubscriptionError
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
    ): ApiErrorException = GetSubscriptionException(message, call, statusCode, headers, this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GetSubscriptionError &&
                subscriptionErrorValue == other.subscriptionErrorValue &&
                rawErrorValue == other.rawErrorValue)

    override fun hashCode(): Int = Objects.hash(subscriptionErrorValue, rawErrorValue)

    override fun toString(): String =
        "GetSubscriptionError{subscriptionError=$subscriptionErrorValue, rawError=$rawErrorValue}"

    internal companion object {
        private fun create(response: HttpResponse, call: CallContext): GetSubscriptionError =
            when (response.statusCode) {
                401,
                403,
                404,
                500 ->
                    GetSubscriptionError(
                        JsonResponse.of<SubscriptionError>().map(response, call),
                        null,
                    )
                else -> GetSubscriptionError(null, RawErrorType.map(response, call))
            }

        val errorType: ErrorType<GetSubscriptionError> = ErrorType(::create)
    }
}

class GetSubscriptionException
internal constructor(
    message: String,
    call: CallContext,
    statusCode: Int,
    headers: Map<String, List<String>>,
    override val error: GetSubscriptionError,
) : ApiErrorException(message, call, statusCode, headers)
