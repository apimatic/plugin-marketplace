package com.chemicalinsightsapisciapi.core.exceptions

import com.chemicalinsightsapisciapi.core.models.CallContext
import java.io.IOException
import java.math.BigDecimal
import java.time.Duration

/**
 * A call that got no answer in time: no response within the attempt timeout on its last attempt, or
 * no more of a response body or an event stream within the idle timeout. [timeout] is the limit
 * that ran out.
 */
class SdkTimeoutException
private constructor(
    call: CallContext,
    message: String,
    cause: IOException,
    val timeout: Duration,
) : SdkConnectionException(call, message, cause) {

    internal companion object {
        fun noResponse(
            call: CallContext,
            timeout: Duration,
            cause: IOException,
        ): SdkTimeoutException =
            SdkTimeoutException(
                call,
                "$call received no response within ${seconds(timeout)} s.",
                cause,
                timeout,
            )

        fun idleBody(
            call: CallContext,
            timeout: Duration,
            cause: IOException,
        ): SdkTimeoutException =
            SdkTimeoutException(
                call,
                "$call received no more of the response body within ${seconds(timeout)} s.",
                cause,
                timeout,
            )

        fun idleStream(
            call: CallContext,
            timeout: Duration,
            cause: IOException,
        ): SdkTimeoutException =
            SdkTimeoutException(
                call,
                "$call received no Server-Sent Events data within ${seconds(timeout)} s.",
                cause,
                timeout,
            )

        // Whole seconds print without a fraction: 100, 0.3, 1.5.
        private fun seconds(timeout: Duration): String =
            BigDecimal.valueOf(timeout.toMillis(), 3).stripTrailingZeros().toPlainString()
    }
}
