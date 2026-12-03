package com.chemicalinsightsapisciapi.core.request

import com.chemicalinsightsapisciapi.core.http.HttpRequestBody

internal object EmptyBody : RequestType {
    override val canRetry = true

    override fun toHttpRequestBody(): HttpRequestBody? = null
}
