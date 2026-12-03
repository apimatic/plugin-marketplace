package com.chemicalinsightsapisciapi.core.auth.apikey

import com.chemicalinsightsapisciapi.core.auth.AuthOutcome
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.auth.UnconfiguredAuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpRequest
import com.chemicalinsightsapisciapi.core.percentEncode
import java.util.concurrent.CompletableFuture
import java.util.function.Supplier

internal class ApiKeyCookieScheme
private constructor(
    private val name: String,
    private val cookieName: String,
    private val provider: Supplier<String?>,
) : AuthScheme {

    override fun apply(request: HttpRequest.Builder): AuthOutcome {
        val apiKey = provider.get() ?: return AuthOutcome.Unsatisfied(name)
        val otherCookies =
            request
                .header("Cookie")
                .flatMap { header -> header.split(";") }
                .map { cookie -> cookie.trim() }
                .filter { cookie ->
                    cookie.isNotEmpty() &&
                        !cookie.startsWith(
                            "$cookieName=",
                            ignoreCase = true,
                        )
                }
        request.setHeader(
            "Cookie",
            (otherCookies + "$cookieName=${percentEncode(apiKey)}").joinToString("; "),
        )
        return AuthOutcome.Applied
    }

    override fun applyAsync(request: HttpRequest.Builder): CompletableFuture<AuthOutcome> =
        CompletableFuture.completedFuture(request).thenApply { builder -> apply(builder) }

    companion object {
        fun create(
            name: String,
            cookieName: String,
            provider: Supplier<String?>?,
            value: String?,
        ): AuthScheme =
            when {
                provider != null -> ApiKeyCookieScheme(name, cookieName, provider)
                value != null -> ApiKeyCookieScheme(name, cookieName) { value }
                else -> UnconfiguredAuthScheme(name)
            }
    }
}
