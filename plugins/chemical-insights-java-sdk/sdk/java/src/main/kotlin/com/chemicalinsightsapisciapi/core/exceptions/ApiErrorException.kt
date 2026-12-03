package com.chemicalinsightsapisciapi.core.exceptions

import com.chemicalinsightsapisciapi.core.errorresponse.ApiError
import com.chemicalinsightsapisciapi.core.models.CallContext
import java.util.Optional

abstract class ApiErrorException
internal constructor(
    message: String,
    call: CallContext,
    statusCode: Int,
    headers: Map<String, List<String>>,
) : ApiException(message, call, statusCode, headers, null) {

    abstract val error: ApiError

    fun <E : ApiError> errorAs(type: Class<E>): Optional<E> =
        if (type.isInstance(error)) Optional.of(type.cast(error)) else Optional.empty()
}
