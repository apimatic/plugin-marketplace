package com.chemicalinsightsapisciapi.core.auth.oauth2

import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.errorresponse.RawErrorType
import com.chemicalinsightsapisciapi.core.http.CancellationToken
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.HeaderParam
import com.chemicalinsightsapisciapi.core.models.Param
import com.chemicalinsightsapisciapi.core.models.UrlTemplate
import com.chemicalinsightsapisciapi.core.request.FormUrlEncodedRequest
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import java.util.Base64
import java.util.UUID
import java.util.concurrent.CompletableFuture

internal class OAuth2PasswordCredentialsStrategy
private constructor(
    private val tokenUrl: UrlTemplate,
    private val rawClient: RawClient,
    private val headerParams: (clientId: String, clientSecret: String?) -> List<HeaderParam>,
    private val bodyParams: (clientId: String, clientSecret: String?) -> List<Param>,
) : OAuth2RefreshableTokenStrategy<OAuth2PasswordCredentials> {

    override fun getToken(credentials: OAuth2PasswordCredentials, scope: String?): OAuthToken =
        rawClient.execute(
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
                        Param("grant_type", "password"),
                        Param("username", credentials.username),
                        Param("password", credentials.password),
                        Param("scope", scope),
                    ) + bodyParams(credentials.clientId, credentials.clientSecret)
                ),
            responseType = JsonResponse.of<OAuthToken>(),
            errorType = RawErrorType,
            auth = AuthScheme.none(),
        )

    override fun getTokenAsync(
        credentials: OAuth2PasswordCredentials,
        scope: String?,
        cancellation: CancellationToken,
    ): CompletableFuture<OAuthToken> =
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
                        Param("grant_type", "password"),
                        Param("username", credentials.username),
                        Param("password", credentials.password),
                        Param("scope", scope),
                    ) + bodyParams(credentials.clientId, credentials.clientSecret)
                ),
            responseType = JsonResponse.of<OAuthToken>(),
            errorType = RawErrorType,
            auth = AuthScheme.none(),
            cancellation = cancellation,
        )

    override fun tryRefreshToken(
        credentials: OAuth2PasswordCredentials,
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
        credentials: OAuth2PasswordCredentials,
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

    companion object {
        fun forBasicAuthRequest(
            tokenUrl: UrlTemplate,
            rawClient: RawClient,
        ): OAuth2PasswordCredentialsStrategy =
            OAuth2PasswordCredentialsStrategy(
                tokenUrl,
                rawClient,
                ::basicAuthHeader,
                ::publicClientParams,
            )

        fun forFormBodyRequest(
            tokenUrl: UrlTemplate,
            rawClient: RawClient,
        ): OAuth2PasswordCredentialsStrategy =
            OAuth2PasswordCredentialsStrategy(
                tokenUrl,
                rawClient,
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
