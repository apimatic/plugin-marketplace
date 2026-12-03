package com.chemicalinsightsapisciapi.core.models

import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.http.HttpRequest
import java.net.URI

/**
 * Names a call in a message or an exception: the method and the request URI without its query
 * string or fragment, so a query-string credential never reaches a log. Built once per call through
 * [of], which does the stripping.
 */
internal data class CallContext(val method: HttpMethod, val requestUri: URI) {

    override fun toString(): String = "$method $requestUri"

    companion object {
        fun of(method: HttpMethod, requestUri: URI): CallContext =
            CallContext(
                method,
                URI(requestUri.scheme, requestUri.authority, requestUri.path, null, null),
            )

        fun of(request: HttpRequest.Builder): CallContext = of(request.method, request.uri)
    }
}
