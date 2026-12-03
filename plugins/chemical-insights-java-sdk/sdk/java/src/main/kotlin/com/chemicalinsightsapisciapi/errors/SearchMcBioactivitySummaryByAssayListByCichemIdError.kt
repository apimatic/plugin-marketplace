package com.chemicalinsightsapisciapi.errors

import com.chemicalinsightsapisciapi.core.errorresponse.ApiError
import com.chemicalinsightsapisciapi.core.errorresponse.ErrorType
import com.chemicalinsightsapisciapi.core.errorresponse.RawError
import com.chemicalinsightsapisciapi.core.errorresponse.RawErrorType
import com.chemicalinsightsapisciapi.core.exceptions.ApiErrorException
import com.chemicalinsightsapisciapi.core.http.HttpResponse
import com.chemicalinsightsapisciapi.core.models.CallContext
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.models.ProblemDetail
import java.util.Objects
import java.util.Optional

class SearchMcBioactivitySummaryByAssayListByCichemIdError
private constructor(
    private val problemDetailValue: ProblemDetail?,
    private val rawErrorValue: RawError?,
) : ApiError() {

    fun problemDetail(): Optional<ProblemDetail> = Optional.ofNullable(problemDetailValue)

    override fun rawError(): Optional<RawError> = Optional.ofNullable(rawErrorValue)

    @JvmSynthetic
    override fun toException(
        message: String,
        call: CallContext,
        statusCode: Int,
        headers: Map<String, List<String>>,
    ): ApiErrorException =
        SearchMcBioactivitySummaryByAssayListByCichemIdException(
            message,
            call,
            statusCode,
            headers,
            this,
        )

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SearchMcBioactivitySummaryByAssayListByCichemIdError &&
                problemDetailValue == other.problemDetailValue &&
                rawErrorValue == other.rawErrorValue)

    override fun hashCode(): Int = Objects.hash(problemDetailValue, rawErrorValue)

    override fun toString(): String =
        "SearchMcBioactivitySummaryByAssayListByCichemIdError{problemDetail=$problemDetailValue, rawError=$rawErrorValue}"

    internal companion object {
        private fun create(
            response: HttpResponse,
            call: CallContext,
        ): SearchMcBioactivitySummaryByAssayListByCichemIdError =
            when (response.statusCode) {
                400,
                500 ->
                    SearchMcBioactivitySummaryByAssayListByCichemIdError(
                        JsonResponse.of<ProblemDetail>().map(response, call),
                        null,
                    )
                else ->
                    SearchMcBioactivitySummaryByAssayListByCichemIdError(
                        null,
                        RawErrorType.map(response, call),
                    )
            }

        val errorType: ErrorType<SearchMcBioactivitySummaryByAssayListByCichemIdError> =
            ErrorType(::create)
    }
}

class SearchMcBioactivitySummaryByAssayListByCichemIdException
internal constructor(
    message: String,
    call: CallContext,
    statusCode: Int,
    headers: Map<String, List<String>>,
    override val error: SearchMcBioactivitySummaryByAssayListByCichemIdError,
) : ApiErrorException(message, call, statusCode, headers)
