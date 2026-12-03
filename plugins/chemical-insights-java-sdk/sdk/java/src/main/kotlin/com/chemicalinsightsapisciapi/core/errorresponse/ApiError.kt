package com.chemicalinsightsapisciapi.core.errorresponse

import com.chemicalinsightsapisciapi.core.exceptions.ApiErrorException
import com.chemicalinsightsapisciapi.core.models.CallContext
import java.util.Optional

abstract class ApiError internal constructor() {

    abstract fun rawError(): Optional<RawError>

    @JvmSynthetic
    internal abstract fun toException(
        message: String,
        call: CallContext,
        statusCode: Int,
        headers: Map<String, List<String>>,
    ): ApiErrorException
}
