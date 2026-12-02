package com.paypalserversdk.requests

import com.paypalserversdk.models.ReauthorizeRequest
import java.util.Objects

class ReauthorizePaymentRequest
private constructor(
    /** The PayPal-generated ID for the authorized payment to reauthorize. */
    @get:JvmName("authorizationId") val authorizationId: String,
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
    /**
     * An API-caller-provided JSON Web Token (JWT) assertion that identifies the merchant. For
     * details, see
     * [PayPal-Auth-Assertion](/docs/api/reference/api-requests/#paypal-auth-assertion). Note:For
     * three party transactions in which a partner is managing the API calls on behalf of a
     * merchant, the partner must identify the merchant using either a PayPal-Auth-Assertion header
     * or an access token with target_subject.
     */
    @get:JvmName("payPalAuthAssertion") val payPalAuthAssertion: String?,
    @get:JvmName("body") val body: ReauthorizeRequest?,
) {

    interface AuthorizationIdStage {
        fun authorizationId(authorizationId: String): FinalStage
    }

    interface FinalStage {
        fun authorizationId(authorizationId: String): FinalStage

        fun payPalRequestId(payPalRequestId: String?): FinalStage

        fun prefer(prefer: String): FinalStage

        fun payPalAuthAssertion(payPalAuthAssertion: String?): FinalStage

        fun body(body: ReauthorizeRequest?): FinalStage

        fun build(): ReauthorizePaymentRequest
    }

    private class Builder : AuthorizationIdStage, FinalStage {
        private var authorizationId: String? = null
        private var payPalRequestId: String? = null
        private var prefer: String = "return=minimal"
        private var payPalAuthAssertion: String? = null
        private var body: ReauthorizeRequest? = null

        constructor()

        constructor(from: ReauthorizePaymentRequest) {
            authorizationId = from.authorizationId
            payPalRequestId = from.payPalRequestId
            prefer = from.prefer
            payPalAuthAssertion = from.payPalAuthAssertion
            body = from.body
        }

        override fun authorizationId(authorizationId: String): Builder = apply {
            this.authorizationId = authorizationId
        }

        override fun payPalRequestId(payPalRequestId: String?): Builder = apply {
            this.payPalRequestId = payPalRequestId
        }

        override fun prefer(prefer: String): Builder = apply { this.prefer = prefer }

        override fun payPalAuthAssertion(payPalAuthAssertion: String?): Builder = apply {
            this.payPalAuthAssertion = payPalAuthAssertion
        }

        override fun body(body: ReauthorizeRequest?): Builder = apply { this.body = body }

        override fun build(): ReauthorizePaymentRequest =
            ReauthorizePaymentRequest(
                authorizationId = checkNotNull(authorizationId) { "authorizationId is required" },
                payPalRequestId = payPalRequestId,
                prefer = prefer,
                payPalAuthAssertion = payPalAuthAssertion,
                body = body,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ReauthorizePaymentRequest &&
                authorizationId == other.authorizationId &&
                payPalRequestId == other.payPalRequestId &&
                prefer == other.prefer &&
                payPalAuthAssertion == other.payPalAuthAssertion &&
                body == other.body)

    override fun hashCode(): Int =
        Objects.hash(authorizationId, payPalRequestId, prefer, payPalAuthAssertion, body)

    override fun toString(): String =
        "ReauthorizePaymentRequest{authorizationId=$authorizationId, payPalRequestId=$payPalRequestId, prefer=$prefer, payPalAuthAssertion=$payPalAuthAssertion, body=$body}"

    companion object {
        @JvmStatic fun builder(): AuthorizationIdStage = Builder()
    }
}
