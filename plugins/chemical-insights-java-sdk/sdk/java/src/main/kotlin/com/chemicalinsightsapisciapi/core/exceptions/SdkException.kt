package com.chemicalinsightsapisciapi.core.exceptions

import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.CallContext
import java.net.URI

abstract class SdkException
internal constructor(
    message: String,
    call: CallContext,
    cause: Throwable?,
) : RuntimeException(message, cause) {

    val method: HttpMethod = call.method

    val requestUri: URI = call.requestUri
}
