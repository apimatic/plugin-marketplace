package com.chemicalinsightsapisciapi.core.auth.oauth2

import com.chemicalinsightsapisciapi.core.http.CancellationToken
import java.util.concurrent.CompletableFuture

// The async methods take the token that cancels the fetch they belong to and pass it to every
// request they send.
internal interface OAuth2TokenStrategy<in TCredentials> {

    fun getToken(credentials: TCredentials, scope: String?): OAuthToken

    fun getTokenAsync(
        credentials: TCredentials,
        scope: String?,
        cancellation: CancellationToken,
    ): CompletableFuture<OAuthToken>
}

// A grant that issues refresh tokens (authorization code, password). A refresh answers null when
// the server rejected the refresh token, and the scheme then runs the full grant; a transport
// failure propagates and keeps the token.
internal interface OAuth2RefreshableTokenStrategy<in TCredentials> {

    fun getToken(credentials: TCredentials, scope: String?): OAuthToken

    fun getTokenAsync(
        credentials: TCredentials,
        scope: String?,
        cancellation: CancellationToken,
    ): CompletableFuture<OAuthToken>

    fun tryRefreshToken(credentials: TCredentials, refreshToken: String): OAuthToken?

    fun tryRefreshTokenAsync(
        credentials: TCredentials,
        refreshToken: String,
        cancellation: CancellationToken,
    ): CompletableFuture<OAuthToken?>
}

internal interface OAuth2Credentials {
    val scope: String?
}
