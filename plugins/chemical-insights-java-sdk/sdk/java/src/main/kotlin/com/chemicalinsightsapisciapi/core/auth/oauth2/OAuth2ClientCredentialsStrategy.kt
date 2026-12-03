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

internal class OAuth2ClientCredentialsStrategy
private constructor(
    private val tokenUrl: UrlTemplate,
    private val rawClient: RawClient,
    private val headerParams: (clientId: String, clientSecret: String) -> List<HeaderParam>,
    private val bodyParams: (clientId: String, clientSecret: String) -> List<Param>,
) : OAuth2TokenStrategy<OAuth2ClientCredentials> {

    override fun getToken(credentials: OAuth2ClientCredentials, scope: String?): OAuthToken =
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
                    listOf(Param("grant_type", "client_credentials"), Param("scope", scope)) +
                        bodyParams(credentials.clientId, credentials.clientSecret)
                ),
            responseType = JsonResponse.of<OAuthToken>(),
            errorType = RawErrorType,
            auth = AuthScheme.none(),
        )

    override fun getTokenAsync(
        credentials: OAuth2ClientCredentials,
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
                    listOf(Param("grant_type", "client_credentials"), Param("scope", scope)) +
                        bodyParams(credentials.clientId, credentials.clientSecret)
                ),
            responseType = JsonResponse.of<OAuthToken>(),
            errorType = RawErrorType,
            auth = AuthScheme.none(),
            cancellation = cancellation,
        )

    companion object {
        fun forBasicAuthRequest(
            tokenUrl: UrlTemplate,
            rawClient: RawClient,
        ): OAuth2ClientCredentialsStrategy =
            OAuth2ClientCredentialsStrategy(tokenUrl, rawClient, ::basicAuthHeader) { _, _ ->
                emptyList()
            }

        fun forFormBodyRequest(
            tokenUrl: UrlTemplate,
            rawClient: RawClient,
        ): OAuth2ClientCredentialsStrategy =
            OAuth2ClientCredentialsStrategy(
                tokenUrl,
                rawClient,
                { _, _ -> emptyList() },
                ::formBodyParams,
            )

        private fun basicAuthHeader(clientId: String, clientSecret: String): List<HeaderParam> {
            val encoded =
                Base64.getEncoder()
                    .encodeToString("$clientId:$clientSecret".toByteArray(Charsets.UTF_8))
            return listOf(HeaderParam("Authorization", "Basic $encoded"))
        }

        private fun formBodyParams(clientId: String, clientSecret: String): List<Param> =
            listOf(Param("client_id", clientId), Param("client_secret", clientSecret))
    }
}
