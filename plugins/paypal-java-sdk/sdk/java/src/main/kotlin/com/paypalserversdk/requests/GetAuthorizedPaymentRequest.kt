package com.paypalserversdk.requests

import java.util.Objects

class GetAuthorizedPaymentRequest
private constructor(
    /** The ID of the authorized payment for which to show details. */
    @get:JvmName("authorizationId") val authorizationId: String,
    /**
     * PayPal's REST API uses a request header to invoke negative testing in the sandbox. This
     * header configures the sandbox into a negative testing state for transactions that include the
     * merchant.
     */
    @get:JvmName("payPalMockResponse") val payPalMockResponse: String?,
    /**
     * An API-caller-provided JSON Web Token (JWT) assertion that identifies the merchant. For
     * details, see
     * [PayPal-Auth-Assertion](/docs/api/reference/api-requests/#paypal-auth-assertion). Note:For
     * three party transactions in which a partner is managing the API calls on behalf of a
     * merchant, the partner must identify the merchant using either a PayPal-Auth-Assertion header
     * or an access token with target_subject.
     */
    @get:JvmName("payPalAuthAssertion") val payPalAuthAssertion: String?,
) {

    interface AuthorizationIdStage {
        fun authorizationId(authorizationId: String): FinalStage
    }

    interface FinalStage {
        fun authorizationId(authorizationId: String): FinalStage

        fun payPalMockResponse(payPalMockResponse: String?): FinalStage

        fun payPalAuthAssertion(payPalAuthAssertion: String?): FinalStage

        fun build(): GetAuthorizedPaymentRequest
    }

    private class Builder : AuthorizationIdStage, FinalStage {
        private var authorizationId: String? = null
        private var payPalMockResponse: String? = null
        private var payPalAuthAssertion: String? = null

        constructor()

        constructor(from: GetAuthorizedPaymentRequest) {
            authorizationId = from.authorizationId
            payPalMockResponse = from.payPalMockResponse
            payPalAuthAssertion = from.payPalAuthAssertion
        }

        override fun authorizationId(authorizationId: String): Builder = apply {
            this.authorizationId = authorizationId
        }

        override fun payPalMockResponse(payPalMockResponse: String?): Builder = apply {
            this.payPalMockResponse = payPalMockResponse
        }

        override fun payPalAuthAssertion(payPalAuthAssertion: String?): Builder = apply {
            this.payPalAuthAssertion = payPalAuthAssertion
        }

        override fun build(): GetAuthorizedPaymentRequest =
            GetAuthorizedPaymentRequest(
                authorizationId = checkNotNull(authorizationId) { "authorizationId is required" },
                payPalMockResponse = payPalMockResponse,
                payPalAuthAssertion = payPalAuthAssertion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GetAuthorizedPaymentRequest &&
                authorizationId == other.authorizationId &&
                payPalMockResponse == other.payPalMockResponse &&
                payPalAuthAssertion == other.payPalAuthAssertion)

    override fun hashCode(): Int =
        Objects.hash(authorizationId, payPalMockResponse, payPalAuthAssertion)

    override fun toString(): String =
        "GetAuthorizedPaymentRequest{authorizationId=$authorizationId, payPalMockResponse=$payPalMockResponse, payPalAuthAssertion=$payPalAuthAssertion}"

    companion object {
        @JvmStatic fun builder(): AuthorizationIdStage = Builder()
    }
}
