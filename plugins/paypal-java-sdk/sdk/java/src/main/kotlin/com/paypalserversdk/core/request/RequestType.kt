package com.paypalserversdk.core.request

import com.paypalserversdk.core.http.HttpRequestBody

internal interface RequestType {
    val canRetry: Boolean

    fun toHttpRequestBody(): HttpRequestBody?
}
