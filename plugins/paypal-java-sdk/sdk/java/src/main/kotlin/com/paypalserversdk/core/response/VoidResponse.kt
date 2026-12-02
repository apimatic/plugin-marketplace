package com.paypalserversdk.core.response

import com.paypalserversdk.core.http.HttpResponse
import com.paypalserversdk.core.models.CallContext

internal object VoidResponse : ResponseType<Void?> {
    override fun map(response: HttpResponse, call: CallContext): Void? {
        response.close()
        return null
    }

    override fun discard(value: Void?) {}
}
