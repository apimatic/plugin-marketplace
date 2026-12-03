package com.chemicalinsightsapisciapi.core.auth.oauth2

import com.chemicalinsightsapisciapi.core.environmentVariable

class OAuth2PasswordCredentials
private constructor(
    val clientId: String,
    val clientSecret: String?,
    val username: String,
    val password: String,
    override val scope: String?,
) : OAuth2Credentials {

    class Builder(
        private val clientId: String,
        private val username: String,
        private val password: String,
    ) {
        private var clientSecret: String? = null
        private var scope: String? = null

        fun clientSecret(clientSecret: String): Builder = apply { this.clientSecret = clientSecret }

        fun scope(scope: String): Builder = apply { this.scope = scope }

        fun build(): OAuth2PasswordCredentials =
            OAuth2PasswordCredentials(clientId, clientSecret, username, password, scope)
    }

    companion object {
        @JvmStatic
        fun builder(clientId: String, username: String, password: String): Builder =
            Builder(clientId, username, password)
    }
}

@JvmSynthetic
internal fun OAuth2PasswordCredentials?.withEnvironmentDefaults(
    clientIdVariable: String,
    clientSecretVariable: String,
    usernameVariable: String,
    passwordVariable: String,
    scopeVariable: String,
): OAuth2PasswordCredentials? {
    if (this != null) return this
    val clientId = environmentVariable(clientIdVariable)
    val username = environmentVariable(usernameVariable)
    val password = environmentVariable(passwordVariable)
    return if (clientId != null && username != null && password != null) {
        val builder = OAuth2PasswordCredentials.builder(clientId, username, password)
        val clientSecret = environmentVariable(clientSecretVariable)
        if (clientSecret != null) builder.clientSecret(clientSecret)
        val scope = environmentVariable(scopeVariable)
        if (scope != null) builder.scope(scope)
        builder.build()
    } else {
        null
    }
}
