package com.chemicalinsightsapisciapi.core.exceptions

import com.chemicalinsightsapisciapi.core.models.CallContext

class ResponseDeserializationException
internal constructor(
    message: String,
    call: CallContext,
    statusCode: Int,
    headers: Map<String, List<String>>,
    cause: RuntimeException,
) : ApiException(message, call, statusCode, headers, cause)
