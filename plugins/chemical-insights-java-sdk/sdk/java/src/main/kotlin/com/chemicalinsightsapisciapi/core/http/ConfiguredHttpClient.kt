package com.chemicalinsightsapisciapi.core.http

import java.time.Duration

internal class ConfiguredHttpClient(
    client: HttpClient,
    private val release: AutoCloseable = AutoCloseable {},
) : HttpClient by client, AutoCloseable {

    override fun close() = release.close()

    companion object {
        fun create(
            httpClient: HttpClient?,
            okHttpClient: okhttp3.OkHttpClient?,
            idleTimeout: Duration,
            timeout: Duration,
        ): ConfiguredHttpClient =
            when {
                httpClient != null -> ConfiguredHttpClient(httpClient)
                okHttpClient != null -> ConfiguredHttpClient(OkHttpClient(okHttpClient, timeout))
                else -> {
                    val built = okhttp3.OkHttpClient.Builder().readTimeout(idleTimeout).build()
                    ConfiguredHttpClient(OkHttpClient(built, timeout)) {
                        built.dispatcher.executorService.shutdown()
                        built.connectionPool.evictAll()
                    }
                }
            }
    }
}
