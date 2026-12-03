package com.chemicalinsightsapisciapi.core.exceptions

import com.chemicalinsightsapisciapi.core.errorresponse.RawError
import com.chemicalinsightsapisciapi.core.models.CallContext

class RawErrorException
internal constructor(
    message: String,
    call: CallContext,
    statusCode: Int,
    headers: Map<String, List<String>>,
    override val error: RawError,
) : ApiErrorException(message, call, statusCode, headers)
