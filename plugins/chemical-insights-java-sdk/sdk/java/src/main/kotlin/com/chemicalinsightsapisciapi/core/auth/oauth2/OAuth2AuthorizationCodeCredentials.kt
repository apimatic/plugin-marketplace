package com.chemicalinsightsapisciapi.core.auth.oauth2

class OAuth2AuthorizationCodeCredentials
private constructor(
    val clientId: String,
    val clientSecret: String?,
    val redirectUri: String,
    val prompt: AuthorizationCodePrompt,
    override val scope: String?,
    val state: String?,
    val pkce: PkceMethod?,
) : OAuth2Credentials {

    class Builder(
        private val clientId: String,
        private val redirectUri: String,
        private val prompt: AuthorizationCodePrompt,
    ) {
        private var clientSecret: String? = null
        private var scope: String? = null
        private var state: String? = null
        private var pkce: PkceMethod? = PkceMethod.S256

        fun clientSecret(clientSecret: String): Builder = apply { this.clientSecret = clientSecret }

        fun scope(scope: String): Builder = apply { this.scope = scope }

        fun state(state: String): Builder = apply { this.state = state }

        /** The PKCE challenge method; `null` turns PKCE off, which then needs a client secret. */
        fun pkce(pkce: PkceMethod?): Builder = apply { this.pkce = pkce }

        fun build(): OAuth2AuthorizationCodeCredentials =
            OAuth2AuthorizationCodeCredentials(
                clientId,
                clientSecret,
                redirectUri,
                prompt,
                scope,
                state,
                pkce,
            )
    }

    companion object {
        @JvmStatic
        fun builder(
            clientId: String,
            redirectUri: String,
            prompt: AuthorizationCodePrompt,
        ): Builder = Builder(clientId, redirectUri, prompt)
    }
}
