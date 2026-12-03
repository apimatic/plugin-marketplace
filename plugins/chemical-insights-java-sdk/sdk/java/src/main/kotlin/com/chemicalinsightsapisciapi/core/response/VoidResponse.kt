package com.chemicalinsightsapisciapi.core.response

import com.chemicalinsightsapisciapi.core.http.HttpResponse
import com.chemicalinsightsapisciapi.core.models.CallContext

internal object VoidResponse : ResponseType<Void?> {
    override fun map(response: HttpResponse, call: CallContext): Void? {
        response.close()
        return null
    }

    override fun discard(value: Void?) {}
}
