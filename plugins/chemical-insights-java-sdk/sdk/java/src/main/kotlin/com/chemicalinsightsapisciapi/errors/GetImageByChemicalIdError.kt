package com.chemicalinsightsapisciapi.errors

import com.chemicalinsightsapisciapi.core.errorresponse.ApiError
import com.chemicalinsightsapisciapi.core.errorresponse.ErrorByteContent
import com.chemicalinsightsapisciapi.core.errorresponse.ErrorByteResponse
import com.chemicalinsightsapisciapi.core.errorresponse.ErrorType
import com.chemicalinsightsapisciapi.core.errorresponse.RawError
import com.chemicalinsightsapisciapi.core.errorresponse.RawErrorType
import com.chemicalinsightsapisciapi.core.exceptions.ApiErrorException
import com.chemicalinsightsapisciapi.core.http.HttpResponse
import com.chemicalinsightsapisciapi.core.models.CallContext
import java.util.Objects
import java.util.Optional

class GetImageByChemicalIdError
private constructor(
    private val errorByteContentValue: ErrorByteContent?,
    private val rawErrorValue: RawError?,
) : ApiError() {

    fun errorByteContent(): Optional<ErrorByteContent> = Optional.ofNullable(errorByteContentValue)

    override fun rawError(): Optional<RawError> = Optional.ofNullable(rawErrorValue)

    @JvmSynthetic
    override fun toException(
        message: String,
        call: CallContext,
        statusCode: Int,
        headers: Map<String, List<String>>,
    ): ApiErrorException = GetImageByChemicalIdException(message, call, statusCode, headers, this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GetImageByChemicalIdError &&
                errorByteContentValue == other.errorByteContentValue &&
                rawErrorValue == other.rawErrorValue)

    override fun hashCode(): Int = Objects.hash(errorByteContentValue, rawErrorValue)

    override fun toString(): String =
        "GetImageByChemicalIdError{errorByteContent=$errorByteContentValue, rawError=$rawErrorValue}"

    internal companion object {
        private fun create(response: HttpResponse, call: CallContext): GetImageByChemicalIdError =
            when (response.statusCode) {
                400,
                404,
                422,
                500 -> GetImageByChemicalIdError(ErrorByteResponse.map(response, call), null)
                else -> GetImageByChemicalIdError(null, RawErrorType.map(response, call))
            }

        val errorType: ErrorType<GetImageByChemicalIdError> = ErrorType(::create)
    }
}

class GetImageByChemicalIdException
internal constructor(
    message: String,
    call: CallContext,
    statusCode: Int,
    headers: Map<String, List<String>>,
    override val error: GetImageByChemicalIdError,
) : ApiErrorException(message, call, statusCode, headers)
