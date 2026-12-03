package com.chemicalinsightsapisciapi.core.auth.oauth2

import com.chemicalinsightsapisciapi.core.auth.AuthOutcome
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.auth.RevocableAuthScheme
import com.chemicalinsightsapisciapi.core.auth.UnconfiguredAuthScheme
import com.chemicalinsightsapisciapi.core.http.CancellationToken
import com.chemicalinsightsapisciapi.core.http.HttpRequest
import java.time.Clock
import java.util.concurrent.CompletableFuture
import java.util.concurrent.atomic.AtomicReference

internal class OAuth2RefreshableScheme<TCredentials : OAuth2Credentials>
private constructor(
    private val credentials: TCredentials,
    private val strategy: OAuth2RefreshableTokenStrategy<TCredentials>,
    private val scope: String?,
    clock: Clock,
) : RevocableAuthScheme {

    // The refresh token outlives the access token: a 401 drops only the access token, and the next
    // fetch refreshes instead of replaying the grant. Only the one fetch in flight reads or writes
    // it.
    private val refreshToken = AtomicReference<String?>()
    private val cache = OAuth2TokenCache(clock, ::fetch, ::fetchAsync)

    override fun apply(request: HttpRequest.Builder): AuthOutcome = cache.apply(request)

    override fun applyAsync(request: HttpRequest.Builder): CompletableFuture<AuthOutcome> =
        cache.applyAsync(request)

    override fun invalidate(rejected: HttpRequest) = cache.invalidate(rejected)

    private fun fetch(): OAuthToken {
        val refreshing = refreshToken.get()
        if (refreshing != null) {
            val refreshed = strategy.tryRefreshToken(credentials, refreshing)
            if (refreshed != null) return renewed(refreshed, refreshing)
            refreshToken.set(null)
        }
        return granted(strategy.getToken(credentials, credentials.scope ?: scope))
    }

    private fun fetchAsync(cancellation: CancellationToken): CompletableFuture<OAuthToken> {
        val refreshing =
            refreshToken.get()
                ?: return strategy
                    .getTokenAsync(credentials, credentials.scope ?: scope, cancellation)
                    .thenApply(::granted)
        return strategy.tryRefreshTokenAsync(credentials, refreshing, cancellation).thenCompose {
            refreshed ->
            if (refreshed != null) {
                CompletableFuture.completedFuture(renewed(refreshed, refreshing))
            } else {
                refreshToken.set(null)
                strategy
                    .getTokenAsync(credentials, credentials.scope ?: scope, cancellation)
                    .thenApply(::granted)
            }
        }
    }

    // RFC 6749 §6: the server may leave refresh_token out of a refresh response, and the previous
    // one stays valid.
    private fun renewed(refreshed: OAuthToken, previous: String): OAuthToken {
        refreshToken.set(refreshed.refreshToken ?: previous)
        return refreshed
    }

    private fun granted(fetched: OAuthToken): OAuthToken {
        refreshToken.set(fetched.refreshToken)
        return fetched
    }

    companion object {
        fun <TCredentials : OAuth2Credentials> create(
            name: String,
            credentials: TCredentials?,
            strategy: OAuth2RefreshableTokenStrategy<TCredentials>,
            clock: Clock,
            scope: String?,
        ): AuthScheme =
            if (credentials != null) {
                OAuth2RefreshableScheme(credentials, strategy, scope, clock)
            } else {
                UnconfiguredAuthScheme(name)
            }
    }
}
