package com.chemicalinsightsapisciapi.core.auth.oauth2

import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.UriFactory
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.errorresponse.RawErrorType
import com.chemicalinsightsapisciapi.core.http.CancellationToken
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.HeaderParam
import com.chemicalinsightsapisciapi.core.models.Param
import com.chemicalinsightsapisciapi.core.models.UrlTemplate
import com.chemicalinsightsapisciapi.core.request.FormUrlEncodedRequest
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import java.security.MessageDigest
import java.security.SecureRandom
import java.util.Base64
import java.util.UUID
import java.util.concurrent.CompletableFuture

internal class OAuth2AuthorizationCodeStrategy
private constructor(
    private val authorizationUrl: UrlTemplate,
    private val tokenUrl: UrlTemplate,
    private val rawClient: RawClient,
    private val uriFactory: UriFactory,
    private val headerParams: (clientId: String, clientSecret: String?) -> List<HeaderParam>,
    private val bodyParams: (clientId: String, clientSecret: String?) -> List<Param>,
) : OAuth2RefreshableTokenStrategy<OAuth2AuthorizationCodeCredentials> {

    override fun getToken(
        credentials: OAuth2AuthorizationCodeCredentials,
        scope: String?,
    ): OAuthToken {
        val pkce = pkceFor(credentials)
        val code = credentials.prompt.prompt(authorizationUrl(credentials, scope, pkce))
        return rawClient.execute(
            urlTemplate = tokenUrl,
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams =
                headerParams(credentials.clientId, credentials.clientSecret) +
                    HeaderParam("Idempotency-Key", UUID.randomUUID()),
            method = HttpMethod.POST,
            requestType =
                FormUrlEncodedRequest.of(
                    listOf(
                        Param("grant_type", "authorization_code"),
                        Param("code", code),
                        Param("redirect_uri", credentials.redirectUri),
                        Param("code_verifier", pkce?.verifier),
                    ) + bodyParams(credentials.clientId, credentials.clientSecret)
                ),
            responseType = JsonResponse.of<OAuthToken>(),
            errorType = RawErrorType,
            auth = AuthScheme.none(),
        )
    }

    override fun getTokenAsync(
        credentials: OAuth2AuthorizationCodeCredentials,
        scope: String?,
        cancellation: CancellationToken,
    ): CompletableFuture<OAuthToken> {
        val pkce = pkceFor(credentials)
        val prompting = credentials.prompt.promptAsync(authorizationUrl(credentials, scope, pkce))
        // The prompt is the consumer's own future and knows no token, so the fetch's cancel is
        // passed on to it here.
        val registration = cancellation.onCancel { prompting.cancel(true) }
        return prompting.thenCompose { code ->
            registration.unregister()
            rawClient.executeAsync(
                urlTemplate = tokenUrl,
                templateParams = emptyList(),
                queryParams = emptyList(),
                headerParams =
                    headerParams(credentials.clientId, credentials.clientSecret) +
                        HeaderParam("Idempotency-Key", UUID.randomUUID()),
                method = HttpMethod.POST,
                requestType =
                    FormUrlEncodedRequest.of(
                        listOf(
                            Param("grant_type", "authorization_code"),
                            Param("code", code),
                            Param("redirect_uri", credentials.redirectUri),
                            Param("code_verifier", pkce?.verifier),
                        ) + bodyParams(credentials.clientId, credentials.clientSecret)
                    ),
                responseType = JsonResponse.of<OAuthToken>(),
                errorType = RawErrorType,
                auth = AuthScheme.none(),
                cancellation = cancellation,
            )
        }
    }

    override fun tryRefreshToken(
        credentials: OAuth2AuthorizationCodeCredentials,
        refreshToken: String,
    ): OAuthToken? =
        rawClient
            .executeResult(
                urlTemplate = tokenUrl,
                templateParams = emptyList(),
                queryParams = emptyList(),
                headerParams =
                    headerParams(credentials.clientId, credentials.clientSecret) +
                        HeaderParam("Idempotency-Key", UUID.randomUUID()),
                method = HttpMethod.POST,
                requestType =
                    FormUrlEncodedRequest.of(
                        listOf(
                            Param("grant_type", "refresh_token"),
                            Param("refresh_token", refreshToken),
                        ) + bodyParams(credentials.clientId, credentials.clientSecret)
                    ),
                responseType = JsonResponse.of<OAuthToken>(),
                errorType = RawErrorType,
                auth = AuthScheme.none(),
            )
            .fold<OAuthToken?>({ token -> token }, { null })

    override fun tryRefreshTokenAsync(
        credentials: OAuth2AuthorizationCodeCredentials,
        refreshToken: String,
        cancellation: CancellationToken,
    ): CompletableFuture<OAuthToken?> =
        rawClient
            .executeResultAsync(
                urlTemplate = tokenUrl,
                templateParams = emptyList(),
                queryParams = emptyList(),
                headerParams =
                    headerParams(credentials.clientId, credentials.clientSecret) +
                        HeaderParam("Idempotency-Key", UUID.randomUUID()),
                method = HttpMethod.POST,
                requestType =
                    FormUrlEncodedRequest.of(
                        listOf(
                            Param("grant_type", "refresh_token"),
                            Param("refresh_token", refreshToken),
                        ) + bodyParams(credentials.clientId, credentials.clientSecret)
                    ),
                responseType = JsonResponse.of<OAuthToken>(),
                errorType = RawErrorType,
                auth = AuthScheme.none(),
                cancellation = cancellation,
            )
            .thenApply { result -> result.fold<OAuthToken?>({ token -> token }, { null }) }

    // Refused before the prompt, so a misconfigured client never sends a person to the
    // authorization server.
    private fun pkceFor(credentials: OAuth2AuthorizationCodeCredentials): Pkce? {
        val method = credentials.pkce
        if (method == null) {
            check(credentials.clientSecret != null) {
                "A client secret is required when PKCE is off."
            }
            return null
        }
        return Pkce.generate(method)
    }

    private fun authorizationUrl(
        credentials: OAuth2AuthorizationCodeCredentials,
        scope: String?,
        pkce: Pkce?,
    ): String =
        uriFactory
            .create(
                authorizationUrl,
                emptyList(),
                listOfNotNull(
                    Param("response_type", "code"),
                    Param("client_id", credentials.clientId),
                    Param("redirect_uri", credentials.redirectUri),
                    scope?.let { Param("scope", it) },
                    credentials.state?.takeIf { it.isNotEmpty() }?.let { Param("state", it) },
                    pkce?.let { Param("code_challenge", it.challenge) },
                    pkce?.let { Param("code_challenge_method", it.method.value) },
                ),
            )
            .toString()

    private class Pkce(val verifier: String, val challenge: String, val method: PkceMethod) {
        companion object {
            // RFC 7636 §4.1: a 43-character verifier from 32 random octets; §4.2: S256 hashes its
            // ASCII form.
            fun generate(method: PkceMethod): Pkce {
                val bytes = ByteArray(32).also { SecureRandom().nextBytes(it) }
                val verifier = base64Url(bytes)
                val challenge =
                    when (method) {
                        PkceMethod.S256 ->
                            base64Url(
                                MessageDigest.getInstance("SHA-256")
                                    .digest(verifier.toByteArray(Charsets.US_ASCII))
                            )
                        PkceMethod.PLAIN -> verifier
                    }
                return Pkce(verifier, challenge, method)
            }

            private fun base64Url(bytes: ByteArray): String =
                Base64.getUrlEncoder().withoutPadding().encodeToString(bytes)
        }
    }

    companion object {
        fun forBasicAuthRequest(
            authorizationUrl: UrlTemplate,
            tokenUrl: UrlTemplate,
            rawClient: RawClient,
            uriFactory: UriFactory,
        ): OAuth2AuthorizationCodeStrategy =
            OAuth2AuthorizationCodeStrategy(
                authorizationUrl,
                tokenUrl,
                rawClient,
                uriFactory,
                ::basicAuthHeader,
                ::publicClientParams,
            )

        fun forFormBodyRequest(
            authorizationUrl: UrlTemplate,
            tokenUrl: UrlTemplate,
            rawClient: RawClient,
            uriFactory: UriFactory,
        ): OAuth2AuthorizationCodeStrategy =
            OAuth2AuthorizationCodeStrategy(
                authorizationUrl,
                tokenUrl,
                rawClient,
                uriFactory,
                { _, _ -> emptyList() },
                ::formBodyParams,
            )

        // A public client has no secret to put in a Basic header: it identifies itself with
        // client_id in the form (RFC 6749 §2.3, §3.2.1), under either placement.
        private fun basicAuthHeader(clientId: String, clientSecret: String?): List<HeaderParam> {
            if (clientSecret == null) return emptyList()
            val encoded =
                Base64.getEncoder()
                    .encodeToString("$clientId:$clientSecret".toByteArray(Charsets.UTF_8))
            return listOf(HeaderParam("Authorization", "Basic $encoded"))
        }

        private fun publicClientParams(clientId: String, clientSecret: String?): List<Param> =
            if (clientSecret == null) listOf(Param("client_id", clientId)) else emptyList()

        private fun formBodyParams(clientId: String, clientSecret: String?): List<Param> =
            listOfNotNull(
                Param("client_id", clientId),
                clientSecret?.let { secret -> Param("client_secret", secret) },
            )
    }
}
