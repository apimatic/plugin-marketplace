package com.paypalserversdk.core.request

import com.paypalserversdk.core.http.HttpRequestBody

internal object EmptyBody : RequestType {
    override val canRetry = true

    override fun toHttpRequestBody(): HttpRequestBody? = null
}
