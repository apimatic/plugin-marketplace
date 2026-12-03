package com.chemicalinsightsapisciapi.core.retry

import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.auth.isRevocable
import com.chemicalinsightsapisciapi.core.http.CancellationToken
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.http.HttpResponse
import java.io.IOException
import java.io.InterruptedIOException
import java.time.Clock
import java.time.Duration
import java.time.Instant
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.util.concurrent.CompletableFuture
import java.util.concurrent.ScheduledThreadPoolExecutor
import java.util.concurrent.ThreadLocalRandom
import java.util.concurrent.TimeUnit
import kotlin.math.pow

/**
 * Runs an attempt until it gives a final response. The caller passes the attempt, which builds,
 * authenticates and sends one request; this class decides whether to run it again, waits, and
 * closes each response it discards. A 401 from a revocable scheme is re-sent once and is not
 * counted as a retry. Whatever the attempt throws, or fails its future with, is final.
 */
internal class RetryPolicy(
    private val configuration: RetryConfiguration,
    private val clock: Clock,
    private val jitter: () -> Double = { ThreadLocalRandom.current().nextDouble() },
) {

    @Throws(IOException::class)
    fun execute(
        method: HttpMethod,
        auth: AuthScheme,
        canRetry: Boolean,
        attempt: () -> Attempt,
    ): HttpResponse {
        var retries = 0
        var resent = false
        while (true) {
            val outcome = attempt()
            // An interrupt is the caller stopping the call, so an attempt that failed under one is
            // final.
            if (outcome is Attempt.Faulted && Thread.currentThread().isInterrupted)
                throw outcome.failure
            when (
                val decision =
                    decide(
                        configuration,
                        method,
                        auth,
                        canRetry,
                        retries,
                        resent,
                        outcome,
                        clock.instant(),
                        jitter(),
                    )
            ) {
                is RetryDecision.Deliver -> return decision.response
                is RetryDecision.Fail -> throw decision.failure
                is RetryDecision.Resend -> {
                    outcome.close()
                    resent = true
                }

                is RetryDecision.Retry -> {
                    outcome.close()
                    try {
                        Thread.sleep(decision.wait.toMillis())
                    } catch (_: InterruptedException) {
                        Thread.currentThread().interrupt()
                        throw InterruptedIOException(
                            "Interrupted while waiting ${decision.wait} before retry ${retries + 1}"
                        )
                    }
                    retries++
                }
            }
        }
    }

    /**
     * Once [cancellation] is cancelled no attempt starts, and a wait before the next attempt ends
     * at once; the returned future is then cancelled. The attempt in flight is the attempt's own to
     * stop.
     */
    fun executeAsync(
        method: HttpMethod,
        auth: AuthScheme,
        canRetry: Boolean,
        cancellation: CancellationToken,
        attempt: () -> CompletableFuture<Attempt>,
    ): CompletableFuture<HttpResponse> {
        val result = CompletableFuture<HttpResponse>()

        fun send(retries: Int, resent: Boolean) {
            if (cancellation.isCancelled) {
                result.cancel(false)
                return
            }
            val sending =
                try {
                    attempt()
                } catch (failure: Exception) {
                    result.completeExceptionally(failure)
                    return
                }
            sending
                .thenAccept { outcome ->
                    when (
                        val decision =
                            decide(
                                configuration,
                                method,
                                auth,
                                canRetry,
                                retries,
                                resent,
                                outcome,
                                clock.instant(),
                                jitter(),
                            )
                    ) {
                        is RetryDecision.Deliver -> result.complete(decision.response)
                        is RetryDecision.Fail -> result.completeExceptionally(decision.failure)
                        is RetryDecision.Resend -> {
                            outcome.close()
                            send(retries, true)
                        }

                        is RetryDecision.Retry -> {
                            outcome.close()
                            val waiting =
                                SCHEDULER.schedule(
                                    { send(retries + 1, resent) },
                                    decision.wait.toMillis(),
                                    TimeUnit.MILLISECONDS,
                                )
                            // A wait that already ran is left to the check at the top of send.
                            cancellation.onCancel {
                                if (waiting.cancel(false)) result.cancel(false)
                            }
                        }
                    }
                }
                .exceptionally { failure ->
                    result.completeExceptionally(failure.cause ?: failure)
                    null
                }
        }

        send(0, false)
        return result
    }

    companion object {
        private val MAX_DELAY: Duration = Duration.ofMinutes(1)

        // One daemon thread starts the next attempt of every waiting async call; an attempt's start
        // never blocks.
        private val SCHEDULER: ScheduledThreadPoolExecutor by lazy {
            ScheduledThreadPoolExecutor(1) { task ->
                    Thread(
                            task,
                            "sdk-retry-wait",
                        )
                        .apply { isDaemon = true }
                }
                .apply { removeOnCancelPolicy = true }
        }

        /**
         * Pure: the same arguments give the same decision. [retries] is the number already made,
         * [resent] whether a 401 was already re-sent, [jitter] a fraction of the configured maximum
         * jitter from 0 to 1.
         */
        fun decide(
            configuration: RetryConfiguration,
            method: HttpMethod,
            auth: AuthScheme,
            canRetry: Boolean,
            retries: Int,
            resent: Boolean,
            outcome: Attempt,
            now: Instant,
            jitter: Double,
        ): RetryDecision {
            val mayRetry =
                canRetry &&
                    retries < configuration.maxRetries &&
                    method in configuration.httpMethodsToRetry
            return when (outcome) {
                is Attempt.Faulted ->
                    if (mayRetry) RetryDecision.Retry(backoff(configuration, retries, jitter))
                    else RetryDecision.Fail(outcome.failure)

                is Attempt.Responded -> {
                    val statusCode = outcome.response.statusCode
                    when {
                        statusCode == 401 && !resent && canRetry && auth.isRevocable() ->
                            RetryDecision.Resend
                        mayRetry && statusCode in configuration.statusCodesToRetry ->
                            RetryDecision.Retry(
                                retryAfter(outcome.response.headers, now)
                                    ?: backoff(
                                        configuration,
                                        retries,
                                        jitter,
                                    )
                            )

                        else -> RetryDecision.Deliver(outcome.response)
                    }
                }
            }
        }

        /**
         * The server's Retry-After, in seconds or as an HTTP date, held between zero and the
         * longest wait.
         */
        private fun retryAfter(headers: Map<String, List<String>>, now: Instant): Duration? {
            val value = headers["Retry-After"]?.firstOrNull()?.trim() ?: return null
            val seconds = value.toLongOrNull()
            val wait =
                if (seconds != null) {
                    Duration.ofSeconds(seconds)
                } else {
                    try {
                        Duration.between(
                            now,
                            ZonedDateTime.parse(value, DateTimeFormatter.RFC_1123_DATE_TIME)
                                .toInstant(),
                        )
                    } catch (_: DateTimeParseException) {
                        return null
                    }
                }
            return when {
                wait.isNegative -> Duration.ZERO
                wait > MAX_DELAY -> MAX_DELAY
                else -> wait
            }
        }

        private fun backoff(
            configuration: RetryConfiguration,
            retries: Int,
            jitter: Double,
        ): Duration {
            val baseMillis = configuration.delay.toMillis().toDouble()
            val backoffMillis =
                if (configuration.useExponentialBackoff)
                    baseMillis * configuration.backoffFactor.pow(retries.toDouble())
                else baseMillis
            val jitterMillis = jitter * configuration.maxJitter.toMillis()
            return Duration.ofMillis(
                (backoffMillis + jitterMillis)
                    .coerceAtMost(MAX_DELAY.toMillis().toDouble())
                    .toLong()
            )
        }
    }
}

/** What one send produced. */
internal sealed class Attempt {
    /** Releases the response, when there is one. */
    open fun close() {}

    class Responded(val response: HttpResponse) : Attempt() {
        override fun close() = response.close()
    }

    class Faulted(val failure: IOException) : Attempt()
}

/** What to do with an attempt's outcome. */
internal sealed class RetryDecision {
    class Deliver(val response: HttpResponse) : RetryDecision()

    class Fail(val failure: IOException) : RetryDecision()

    /** Send again at once with a fresh credential; not counted as a retry. */
    data object Resend : RetryDecision()

    class Retry(val wait: Duration) : RetryDecision()
}
