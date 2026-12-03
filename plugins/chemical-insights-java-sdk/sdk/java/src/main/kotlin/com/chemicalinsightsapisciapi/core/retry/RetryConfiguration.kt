package com.chemicalinsightsapisciapi.core.retry

import com.chemicalinsightsapisciapi.core.http.HttpMethod
import java.time.Duration
import java.util.Collections

class RetryConfiguration
private constructor(
    val statusCodesToRetry: Set<Int>,
    val httpMethodsToRetry: Set<HttpMethod>,
    val maxRetries: Int,
    val delay: Duration,
    val timeout: Duration,
    val backoffFactor: Double,
    val useExponentialBackoff: Boolean,
    val maxJitter: Duration,
) {

    class Builder {
        private var statusCodesToRetry: Collection<Int> = listOf(408, 429, 500, 502, 503, 504)
        private var httpMethodsToRetry: Collection<HttpMethod> =
            listOf(HttpMethod.GET, HttpMethod.HEAD, HttpMethod.PUT, HttpMethod.OPTIONS)
        private var maxRetries: Int = 3
        private var delay: Duration = Duration.ofSeconds(1)
        private var timeout: Duration = Duration.ofSeconds(100)
        private var backoffFactor: Double = 2.0
        private var useExponentialBackoff: Boolean = true
        private var maxJitter: Duration = Duration.ofMillis(500)

        fun statusCodesToRetry(statusCodesToRetry: Collection<Int>): Builder = apply {
            this.statusCodesToRetry = statusCodesToRetry
        }

        fun httpMethodsToRetry(httpMethodsToRetry: Collection<HttpMethod>): Builder = apply {
            this.httpMethodsToRetry = httpMethodsToRetry
        }

        /** Retries after the first attempt; 0 sends each request once. */
        fun maxRetries(maxRetries: Int): Builder = apply { this.maxRetries = maxRetries }

        /** The wait before the first retry, and the base of the exponential backoff. */
        fun delay(delay: Duration): Builder = apply { this.delay = delay }

        /** The time one attempt may take until its response headers arrive. */
        fun timeout(timeout: Duration): Builder = apply { this.timeout = timeout }

        fun backoffFactor(backoffFactor: Double): Builder = apply {
            this.backoffFactor = backoffFactor
        }

        fun useExponentialBackoff(useExponentialBackoff: Boolean): Builder = apply {
            this.useExponentialBackoff = useExponentialBackoff
        }

        /**
         * The upper bound of the random time added to each computed wait; never added to a
         * Retry-After wait.
         */
        fun maxJitter(maxJitter: Duration): Builder = apply { this.maxJitter = maxJitter }

        fun build(): RetryConfiguration {
            require(maxRetries >= 0) { "maxRetries must not be negative: $maxRetries" }
            require(!delay.isNegative) { "delay must not be negative: $delay" }
            require(!timeout.isNegative && !timeout.isZero) { "timeout must be positive: $timeout" }
            require(backoffFactor >= 1.0) { "backoffFactor must be at least 1: $backoffFactor" }
            require(!maxJitter.isNegative) { "maxJitter must not be negative: $maxJitter" }
            return RetryConfiguration(
                Collections.unmodifiableSet(LinkedHashSet(statusCodesToRetry)),
                Collections.unmodifiableSet(LinkedHashSet(httpMethodsToRetry)),
                maxRetries,
                delay,
                timeout,
                backoffFactor,
                useExponentialBackoff,
                maxJitter,
            )
        }
    }

    companion object {
        @JvmStatic fun builder(): Builder = Builder()

        /** No retries; the per-attempt timeout and the one re-send after a 401 still apply. */
        @JvmStatic fun disabled(): RetryConfiguration = builder().maxRetries(0).build()

        internal fun default(): RetryConfiguration = builder().build()
    }
}
