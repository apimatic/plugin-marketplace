package com.paypalserversdk.requests

import java.util.Objects

class VoidPaymentRequest
private constructor(
    /** The PayPal-generated ID for the authorized payment to void. */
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
    /** The server stores keys for 45 days. */
    @get:JvmName("payPalRequestId") val payPalRequestId: String?,
    /**
     * The preferred server response upon successful completion of the request. Value is:
     * return=minimal. The server returns a minimal response to optimize communication between the
     * API caller and the server. A minimal response includes the id, status and HATEOAS links.
     * return=representation. The server returns a complete resource representation, including the
     * current state of the resource.
     */
    @get:JvmName("prefer") val prefer: String,
) {

    interface AuthorizationIdStage {
        fun authorizationId(authorizationId: String): FinalStage
    }

    interface FinalStage {
        fun authorizationId(authorizationId: String): FinalStage

        fun payPalMockResponse(payPalMockResponse: String?): FinalStage

        fun payPalAuthAssertion(payPalAuthAssertion: String?): FinalStage

        fun payPalRequestId(payPalRequestId: String?): FinalStage

        fun prefer(prefer: String): FinalStage

        fun build(): VoidPaymentRequest
    }

    private class Builder : AuthorizationIdStage, FinalStage {
        private var authorizationId: String? = null
        private var payPalMockResponse: String? = null
        private var payPalAuthAssertion: String? = null
        private var payPalRequestId: String? = null
        private var prefer: String = "return=minimal"

        constructor()

        constructor(from: VoidPaymentRequest) {
            authorizationId = from.authorizationId
            payPalMockResponse = from.payPalMockResponse
            payPalAuthAssertion = from.payPalAuthAssertion
            payPalRequestId = from.payPalRequestId
            prefer = from.prefer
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

        override fun payPalRequestId(payPalRequestId: String?): Builder = apply {
            this.payPalRequestId = payPalRequestId
        }

        override fun prefer(prefer: String): Builder = apply { this.prefer = prefer }

        override fun build(): VoidPaymentRequest =
            VoidPaymentRequest(
                authorizationId = checkNotNull(authorizationId) { "authorizationId is required" },
                payPalMockResponse = payPalMockResponse,
                payPalAuthAssertion = payPalAuthAssertion,
                payPalRequestId = payPalRequestId,
                prefer = prefer,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is VoidPaymentRequest &&
                authorizationId == other.authorizationId &&
                payPalMockResponse == other.payPalMockResponse &&
                payPalAuthAssertion == other.payPalAuthAssertion &&
                payPalRequestId == other.payPalRequestId &&
                prefer == other.prefer)

    override fun hashCode(): Int =
        Objects.hash(
            authorizationId,
            payPalMockResponse,
            payPalAuthAssertion,
            payPalRequestId,
            prefer,
        )

    override fun toString(): String =
        "VoidPaymentRequest{authorizationId=$authorizationId, payPalMockResponse=$payPalMockResponse, payPalAuthAssertion=$payPalAuthAssertion, payPalRequestId=$payPalRequestId, prefer=$prefer}"

    companion object {
        @JvmStatic fun builder(): AuthorizationIdStage = Builder()
    }
}
