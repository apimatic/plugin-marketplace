package com.paypalserversdk

import com.paypalserversdk.core.RawClient
import com.paypalserversdk.core.auth.AuthScheme
import com.paypalserversdk.core.auth.oauth2.OAuth2ClientCredentialsStrategy
import com.paypalserversdk.core.auth.oauth2.OAuth2Scheme
import com.paypalserversdk.core.auth.oauth2.withEnvironmentDefaults

internal class AuthSchemes(
    configuration: ClientConfiguration,
    server: Server,
    rawClient: RawClient,
) {

    val oauth2: AuthScheme =
        OAuth2Scheme.create(
            "Oauth2",
            configuration.oauth2.withEnvironmentDefaults(
                "PAY_PAL_SERVER_SDK_OAUTH2_CLIENT_ID",
                "PAY_PAL_SERVER_SDK_OAUTH2_CLIENT_SECRET",
                "PAY_PAL_SERVER_SDK_OAUTH2_SCOPE",
            ),
            OAuth2ClientCredentialsStrategy.forBasicAuthRequest(
                server.default_("/v1/oauth2/token"),
                rawClient,
            ),
            configuration.clock,
        )
}
