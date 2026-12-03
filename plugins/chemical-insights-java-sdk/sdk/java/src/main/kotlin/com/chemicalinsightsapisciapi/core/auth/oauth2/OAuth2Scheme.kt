package com.chemicalinsightsapisciapi.core.auth.oauth2

import com.chemicalinsightsapisciapi.core.auth.AuthOutcome
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.auth.RevocableAuthScheme
import com.chemicalinsightsapisciapi.core.auth.ScopedAuthScheme
import com.chemicalinsightsapisciapi.core.auth.UnconfiguredAuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpRequest
import java.time.Clock
import java.util.concurrent.CompletableFuture
import java.util.concurrent.ConcurrentHashMap

internal class OAuth2Scheme<TCredentials : OAuth2Credentials>
private constructor(
    private val credentials: TCredentials,
    private val strategy: OAuth2TokenStrategy<TCredentials>,
    private val clock: Clock,
) : ScopedAuthScheme, RevocableAuthScheme {

    private val defaultSlot = slot(scope = null)
    private val slots = ConcurrentHashMap<String, OAuth2TokenCache>()

    override fun apply(request: HttpRequest.Builder): AuthOutcome = defaultSlot.apply(request)

    override fun applyAsync(request: HttpRequest.Builder): CompletableFuture<AuthOutcome> =
        defaultSlot.applyAsync(request)

    override fun invalidate(rejected: HttpRequest) = defaultSlot.invalidate(rejected)

    // One token per scope set, keyed by the sorted scopes; a scope the consumer set on the
    // credentials wins and keeps one token for every call site.
    override fun forScopes(vararg scopes: String): AuthScheme =
        if (scopes.isEmpty() || credentials.scope != null) {
            this
        } else {
            slots.computeIfAbsent(scopes.distinct().sorted().joinToString(" ")) { scope ->
                slot(scope)
            }
        }

    private fun slot(scope: String?): OAuth2TokenCache =
        OAuth2TokenCache(
            clock,
            { strategy.getToken(credentials, scope ?: credentials.scope) },
            { cancellation ->
                strategy.getTokenAsync(credentials, scope ?: credentials.scope, cancellation)
            },
        )

    companion object {
        fun <TCredentials : OAuth2Credentials> create(
            name: String,
            credentials: TCredentials?,
            strategy: OAuth2TokenStrategy<TCredentials>,
            clock: Clock,
        ): AuthScheme =
            if (credentials != null) OAuth2Scheme(credentials, strategy, clock)
            else UnconfiguredAuthScheme(name)
    }
}
