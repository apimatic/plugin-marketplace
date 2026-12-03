package com.chemicalinsightsapisciapi.core.auth.apikey

import com.chemicalinsightsapisciapi.core.auth.AuthOutcome
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.auth.UnconfiguredAuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpRequest
import java.util.concurrent.CompletableFuture
import java.util.function.Supplier

internal class ApiKeyHeaderScheme
private constructor(
    private val name: String,
    private val headerName: String,
    private val provider: Supplier<String?>,
) : AuthScheme {

    override fun apply(request: HttpRequest.Builder): AuthOutcome {
        val apiKey = provider.get() ?: return AuthOutcome.Unsatisfied(name)
        request.setHeader(headerName, apiKey)
        return AuthOutcome.Applied
    }

    override fun applyAsync(request: HttpRequest.Builder): CompletableFuture<AuthOutcome> =
        CompletableFuture.completedFuture(request).thenApply { builder -> apply(builder) }

    companion object {
        fun create(
            name: String,
            headerName: String,
            provider: Supplier<String?>?,
            value: String?,
        ): AuthScheme =
            when {
                provider != null -> ApiKeyHeaderScheme(name, headerName, provider)
                value != null -> ApiKeyHeaderScheme(name, headerName) { value }
                else -> UnconfiguredAuthScheme(name)
            }
    }
}
