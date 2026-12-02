package com.paypalserversdk.core.exceptions

import com.paypalserversdk.core.models.CallContext

abstract class ApiException
internal constructor(
    message: String,
    call: CallContext,
    val statusCode: Int,
    val headers: Map<String, List<String>>,
    cause: Throwable?,
) : SdkException(message, call, cause)
