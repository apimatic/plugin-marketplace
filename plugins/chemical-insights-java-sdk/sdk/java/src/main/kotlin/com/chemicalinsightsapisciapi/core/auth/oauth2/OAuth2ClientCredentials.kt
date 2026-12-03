package com.chemicalinsightsapisciapi.core.auth.oauth2

import com.chemicalinsightsapisciapi.core.environmentVariable

class OAuth2ClientCredentials
private constructor(
    val clientId: String,
    val clientSecret: String,
    override val scope: String?,
) : OAuth2Credentials {

    class Builder(private val clientId: String, private val clientSecret: String) {
        private var scope: String? = null

        fun scope(scope: String): Builder = apply { this.scope = scope }

        fun build(): OAuth2ClientCredentials =
            OAuth2ClientCredentials(clientId, clientSecret, scope)
    }

    companion object {
        @JvmStatic
        fun builder(clientId: String, clientSecret: String): Builder =
            Builder(clientId, clientSecret)
    }
}

@JvmSynthetic
internal fun OAuth2ClientCredentials?.withEnvironmentDefaults(
    clientIdVariable: String,
    clientSecretVariable: String,
    scopeVariable: String,
): OAuth2ClientCredentials? {
    if (this != null) return this
    val clientId = environmentVariable(clientIdVariable)
    val clientSecret = environmentVariable(clientSecretVariable)
    return if (clientId != null && clientSecret != null) {
        val builder = OAuth2ClientCredentials.builder(clientId, clientSecret)
        val scope = environmentVariable(scopeVariable)
        if (scope != null) builder.scope(scope)
        builder.build()
    } else {
        null
    }
}
