package com.chemicalinsightsapisciapi.core.auth.apikey

import com.chemicalinsightsapisciapi.core.auth.AuthOutcome
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.auth.UnconfiguredAuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpRequest
import com.chemicalinsightsapisciapi.core.percentEncode
import java.net.URI
import java.util.concurrent.CompletableFuture
import java.util.function.Supplier

internal class ApiKeyQueryScheme
private constructor(
    private val name: String,
    private val parameterName: String,
    private val provider: Supplier<String?>,
) : AuthScheme {

    override fun apply(request: HttpRequest.Builder): AuthOutcome {
        val apiKey = provider.get() ?: return AuthOutcome.Unsatisfied(name)
        val pair = "${percentEncode(parameterName)}=${percentEncode(apiKey)}"
        val query: String? = request.uri.rawQuery
        val separator =
            when {
                query == null -> "?"
                query.isEmpty() -> ""
                else -> "&"
            }
        request.uri(URI.create("${request.uri}$separator$pair"))
        return AuthOutcome.Applied
    }

    override fun applyAsync(request: HttpRequest.Builder): CompletableFuture<AuthOutcome> =
        CompletableFuture.completedFuture(request).thenApply { builder -> apply(builder) }

    companion object {
        fun create(
            name: String,
            parameterName: String,
            provider: Supplier<String?>?,
            value: String?,
        ): AuthScheme =
            when {
                provider != null -> ApiKeyQueryScheme(name, parameterName, provider)
                value != null -> ApiKeyQueryScheme(name, parameterName) { value }
                else -> UnconfiguredAuthScheme(name)
            }
    }
}
