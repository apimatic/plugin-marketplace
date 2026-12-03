package com.chemicalinsightsapisciapi.core.exceptions

import com.chemicalinsightsapisciapi.core.models.CallContext

abstract class ApiException
internal constructor(
    message: String,
    call: CallContext,
    val statusCode: Int,
    val headers: Map<String, List<String>>,
    cause: Throwable?,
) : SdkException(message, call, cause)
