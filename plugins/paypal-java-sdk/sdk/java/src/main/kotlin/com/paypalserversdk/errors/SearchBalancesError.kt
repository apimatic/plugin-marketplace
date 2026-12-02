package com.paypalserversdk.errors

import com.paypalserversdk.core.errorresponse.ApiError
import com.paypalserversdk.core.errorresponse.ErrorType
import com.paypalserversdk.core.errorresponse.RawError
import com.paypalserversdk.core.errorresponse.RawErrorType
import com.paypalserversdk.core.exceptions.ApiErrorException
import com.paypalserversdk.core.http.HttpResponse
import com.paypalserversdk.core.models.CallContext
import com.paypalserversdk.core.response.JsonResponse
import com.paypalserversdk.models.DefaultError
import java.util.Objects
import java.util.Optional

class SearchBalancesError
private constructor(
    private val defaultErrorValue: DefaultError?,
    private val rawErrorValue: RawError?,
) : ApiError() {

    fun defaultError(): Optional<DefaultError> = Optional.ofNullable(defaultErrorValue)

    override fun rawError(): Optional<RawError> = Optional.ofNullable(rawErrorValue)

    @JvmSynthetic
    override fun toException(
        message: String,
        call: CallContext,
        statusCode: Int,
        headers: Map<String, List<String>>,
    ): ApiErrorException = SearchBalancesException(message, call, statusCode, headers, this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SearchBalancesError &&
                defaultErrorValue == other.defaultErrorValue &&
                rawErrorValue == other.rawErrorValue)

    override fun hashCode(): Int = Objects.hash(defaultErrorValue, rawErrorValue)

    override fun toString(): String =
        "SearchBalancesError{defaultError=$defaultErrorValue, rawError=$rawErrorValue}"

    internal companion object {
        private fun create(response: HttpResponse, call: CallContext): SearchBalancesError =
            when (response.statusCode) {
                400,
                403,
                500 ->
                    SearchBalancesError(JsonResponse.of<DefaultError>().map(response, call), null)
                else -> SearchBalancesError(null, RawErrorType.map(response, call))
            }

        val errorType: ErrorType<SearchBalancesError> = ErrorType(::create)
    }
}

class SearchBalancesException
internal constructor(
    message: String,
    call: CallContext,
    statusCode: Int,
    headers: Map<String, List<String>>,
    override val error: SearchBalancesError,
) : ApiErrorException(message, call, statusCode, headers)
