package com.chemicalinsightsapisciapi.core.request

import com.chemicalinsightsapisciapi.core.http.HttpRequestBody

internal interface RequestType {
    val canRetry: Boolean

    fun toHttpRequestBody(): HttpRequestBody?
}
