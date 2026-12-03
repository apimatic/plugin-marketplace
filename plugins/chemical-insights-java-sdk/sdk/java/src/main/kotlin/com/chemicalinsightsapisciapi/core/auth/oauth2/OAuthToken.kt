package com.chemicalinsightsapisciapi.core.auth.oauth2

import java.time.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient

@Serializable
internal class OAuthToken(
    @SerialName("access_token") val accessToken: String,
    @SerialName("token_type") val tokenType: String,
    @SerialName("expires_in") val expiresIn: Long? = null,
    @SerialName("scope") val scope: String? = null,
    @SerialName("refresh_token") val refreshToken: String? = null,
    @Transient val receivedAt: Instant = Instant.EPOCH,
) {
    fun received(at: Instant): OAuthToken =
        OAuthToken(accessToken, tokenType, expiresIn, scope, refreshToken, at)

    // Expires 30 s early, or half its lifetime early when that is shorter, so a short-lived token
    // isn't born expired.
    fun isExpired(now: Instant): Boolean =
        expiresIn != null &&
            expiresIn > 0 &&
            !now.isBefore(receivedAt.plusSeconds(expiresIn - minOf(30L, expiresIn / 2)))
}
