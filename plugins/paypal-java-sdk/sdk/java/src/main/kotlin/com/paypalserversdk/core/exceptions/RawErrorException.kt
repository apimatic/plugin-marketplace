package com.paypalserversdk.core.exceptions

import com.paypalserversdk.core.errorresponse.RawError
import com.paypalserversdk.core.models.CallContext

class RawErrorException
internal constructor(
    message: String,
    call: CallContext,
    statusCode: Int,
    headers: Map<String, List<String>>,
    override val error: RawError,
) : ApiErrorException(message, call, statusCode, headers)
