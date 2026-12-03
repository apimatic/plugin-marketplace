package com.chemicalinsightsapisciapi

import com.chemicalinsightsapisciapi.core.http.HttpClient
import com.chemicalinsightsapisciapi.core.retry.RetryConfiguration
import java.time.Clock
import java.time.Duration

class ClientConfiguration
private constructor(
    val serverConfiguration: ServerConfiguration,
    internal val httpClient: HttpClient?,
    internal val okHttpClient: okhttp3.OkHttpClient?,
    val clock: Clock,
    val retry: RetryConfiguration,
    val idleTimeout: Duration,
) {

    class Builder {
        private var serverConfiguration: ServerConfiguration = ServerConfiguration.default()
        private var httpClient: HttpClient? = null
        private var okHttpClient: okhttp3.OkHttpClient? = null
        private var clock: Clock = Clock.systemUTC()
        private var retry: RetryConfiguration = RetryConfiguration.default()
        private var idleTimeout: Duration = Duration.ofMinutes(10)

        fun serverConfiguration(serverConfiguration: ServerConfiguration): Builder = apply {
            this.serverConfiguration = serverConfiguration
        }

        fun httpClient(httpClient: HttpClient): Builder = apply {
            this.httpClient = httpClient
            this.okHttpClient = null
        }

        fun httpClient(httpClient: okhttp3.OkHttpClient): Builder = apply {
            this.httpClient = null
            this.okHttpClient = httpClient
        }

        fun clock(clock: Clock): Builder = apply { this.clock = clock }

        fun retry(retry: RetryConfiguration): Builder = apply { this.retry = retry }

        fun idleTimeout(idleTimeout: Duration): Builder = apply { this.idleTimeout = idleTimeout }

        fun build(): ClientConfiguration {
            require(!idleTimeout.isNegative) {
                "idleTimeout must not be negative; zero is no limit: $idleTimeout"
            }
            return ClientConfiguration(
                serverConfiguration,
                httpClient,
                okHttpClient,
                clock,
                retry,
                idleTimeout,
            )
        }
    }

    companion object {
        @JvmStatic fun builder(): Builder = Builder()
    }
}
