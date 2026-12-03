package com.chemicalinsightsapisciapi.core.exceptions

import com.chemicalinsightsapisciapi.core.models.CallContext
import java.io.IOException

open class SdkConnectionException
internal constructor(
    call: CallContext,
    message: String,
    cause: IOException,
) : SdkException(message, call, cause) {

    internal constructor(
        call: CallContext,
        cause: IOException,
    ) : this(call, "$call failed: ${cause.message}", cause)
}
