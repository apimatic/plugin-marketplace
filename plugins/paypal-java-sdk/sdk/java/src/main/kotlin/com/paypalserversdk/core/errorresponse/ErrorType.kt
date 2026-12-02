package com.paypalserversdk.core.errorresponse

import com.paypalserversdk.core.http.HttpResponse
import com.paypalserversdk.core.models.CallContext

internal fun interface ErrorType<E : ApiError> {
    fun map(response: HttpResponse, call: CallContext): E
}
