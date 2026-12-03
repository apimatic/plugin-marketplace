package com.chemicalinsightsapisciapi.core.exceptions

import com.chemicalinsightsapisciapi.core.models.CallContext
import java.util.Collections

class AuthException
internal constructor(
    message: String,
    call: CallContext,
    schemeFailures: List<Throwable>,
) : SdkException(message, call, schemeFailures.firstOrNull()) {

    val schemeFailures: List<Throwable> = Collections.unmodifiableList(ArrayList(schemeFailures))

    init {
        for (failure in schemeFailures.drop(1)) addSuppressed(failure)
    }

    // Each factory names the call through its context, which carries no query string, so a
    // query-string credential never reaches a message.
    internal companion object {
        fun unconfigured(call: CallContext, missing: List<List<String>>): AuthException {
            require(missing.isNotEmpty()) { "At least one alternative is required." }
            val alternatives = missing.map { alternative -> alternative.joinWith("and") }.distinct()
            val conjunction = missing.any { alternative -> alternative.size > 1 }
            val required =
                when {
                    alternatives.size == 1 && !conjunction ->
                        "the ${alternatives[0]} scheme, which is not configured"
                    alternatives.size == 1 ->
                        "the ${alternatives[0]} schemes, which are not configured"
                    conjunction -> "${alternatives.joinToString(", or ")}; none is configured"
                    else -> "${alternatives.joinWith("or")}; none is configured"
                }
            return AuthException("$call requires $required.", call, emptyList())
        }

        fun unsatisfied(call: CallContext, schemes: List<String>): AuthException =
            AuthException(
                if (schemes.size == 1) {
                    "$call requires the ${schemes[0]} scheme, but its credential provider returned no credential."
                } else {
                    "$call requires the ${schemes.joinWith("or")} schemes, " +
                        "but their credential providers returned no credential."
                },
                call,
                emptyList(),
            )

        fun failed(
            call: CallContext,
            failures: List<Throwable>,
            unsatisfied: List<String>,
        ): AuthException {
            val named = unsatisfied.distinct()
            return AuthException(
                if (named.isEmpty()) {
                    "$call could not be authenticated: no configured scheme succeeded."
                } else {
                    "$call could not be authenticated: no configured scheme succeeded; " +
                        "${named.joinWith("and")} returned no credential."
                },
                call,
                failures,
            )
        }

        fun faulted(call: CallContext, cause: Throwable): AuthException =
            AuthException(
                "$call could not be authenticated: ${cause.message}",
                call,
                listOf(cause),
            )
    }
}

private fun List<String>.joinWith(conjunction: String): String =
    if (size == 1) single() else "${dropLast(1).joinToString(", ")} $conjunction ${last()}"
