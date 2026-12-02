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

class ListSubscriptionsError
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
    ): ApiErrorException = ListSubscriptionsException(message, call, statusCode, headers, this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ListSubscriptionsError &&
                subscriptionErrorValue == other.subscriptionErrorValue &&
                rawErrorValue == other.rawErrorValue)

    override fun hashCode(): Int = Objects.hash(subscriptionErrorValue, rawErrorValue)

    override fun toString(): String =
        "ListSubscriptionsError{subscriptionError=$subscriptionErrorValue, rawError=$rawErrorValue}"

    internal companion object {
        private fun create(response: HttpResponse, call: CallContext): ListSubscriptionsError =
            when (response.statusCode) {
                400,
                401,
                403,
                500 ->
                    ListSubscriptionsError(
                        JsonResponse.of<SubscriptionError>().map(response, call),
                        null,
                    )
                else -> ListSubscriptionsError(null, RawErrorType.map(response, call))
            }

        val errorType: ErrorType<ListSubscriptionsError> = ErrorType(::create)
    }
}

class ListSubscriptionsException
internal constructor(
    message: String,
    call: CallContext,
    statusCode: Int,
    headers: Map<String, List<String>>,
    override val error: ListSubscriptionsError,
) : ApiErrorException(message, call, statusCode, headers)
