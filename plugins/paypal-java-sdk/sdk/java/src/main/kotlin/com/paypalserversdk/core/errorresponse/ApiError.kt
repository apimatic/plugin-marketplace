package com.paypalserversdk.core.errorresponse

import com.paypalserversdk.core.exceptions.ApiErrorException
import com.paypalserversdk.core.models.CallContext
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
