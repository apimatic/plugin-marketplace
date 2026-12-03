package com.chemicalinsightsapisciapi.core.errorresponse

import com.chemicalinsightsapisciapi.core.http.HttpResponse
import com.chemicalinsightsapisciapi.core.models.CallContext

internal fun interface ErrorType<E : ApiError> {
    fun map(response: HttpResponse, call: CallContext): E
}
