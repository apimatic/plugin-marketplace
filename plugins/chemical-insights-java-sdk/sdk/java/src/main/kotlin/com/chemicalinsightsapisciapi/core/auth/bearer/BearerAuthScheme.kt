package com.chemicalinsightsapisciapi.core.auth.bearer

import com.chemicalinsightsapisciapi.core.auth.AuthOutcome
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.auth.UnconfiguredAuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpRequest
import java.util.concurrent.CompletableFuture
import java.util.function.Supplier

internal class BearerAuthScheme
private constructor(
    private val name: String,
    private val provider: Supplier<String?>,
) : AuthScheme {

    override fun apply(request: HttpRequest.Builder): AuthOutcome {
        val token = provider.get() ?: return AuthOutcome.Unsatisfied(name)
        request.setHeader("Authorization", "Bearer $token")
        return AuthOutcome.Applied
    }

    override fun applyAsync(request: HttpRequest.Builder): CompletableFuture<AuthOutcome> =
        CompletableFuture.completedFuture(request).thenApply { builder -> apply(builder) }

    companion object {
        fun create(name: String, provider: Supplier<String?>?, value: String?): AuthScheme =
            when {
                provider != null -> BearerAuthScheme(name, provider)
                value != null -> BearerAuthScheme(name) { value }
                else -> UnconfiguredAuthScheme(name)
            }
    }
}
