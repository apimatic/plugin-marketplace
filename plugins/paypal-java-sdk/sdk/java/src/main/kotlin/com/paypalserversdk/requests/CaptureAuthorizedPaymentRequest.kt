package com.paypalserversdk.requests

import com.paypalserversdk.models.CaptureRequest
import java.util.Objects

class CaptureAuthorizedPaymentRequest
private constructor(
    /** The PayPal-generated ID for the authorized payment to capture. */
    @get:JvmName("authorizationId") val authorizationId: String,
    /**
     * PayPal's REST API uses a request header to invoke negative testing in the sandbox. This
     * header configures the sandbox into a negative testing state for transactions that include the
     * merchant.
     */
    @get:JvmName("payPalMockResponse") val payPalMockResponse: String?,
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
    @get:JvmName("body") val body: CaptureRequest?,
) {

    interface AuthorizationIdStage {
        fun authorizationId(authorizationId: String): FinalStage
    }

    interface FinalStage {
        fun authorizationId(authorizationId: String): FinalStage

        fun payPalMockResponse(payPalMockResponse: String?): FinalStage

        fun payPalRequestId(payPalRequestId: String?): FinalStage

        fun prefer(prefer: String): FinalStage

        fun payPalAuthAssertion(payPalAuthAssertion: String?): FinalStage

        fun body(body: CaptureRequest?): FinalStage

        fun build(): CaptureAuthorizedPaymentRequest
    }

    private class Builder : AuthorizationIdStage, FinalStage {
        private var authorizationId: String? = null
        private var payPalMockResponse: String? = null
        private var payPalRequestId: String? = null
        private var prefer: String = "return=minimal"
        private var payPalAuthAssertion: String? = null
        private var body: CaptureRequest? = null

        constructor()

        constructor(from: CaptureAuthorizedPaymentRequest) {
            authorizationId = from.authorizationId
            payPalMockResponse = from.payPalMockResponse
            payPalRequestId = from.payPalRequestId
            prefer = from.prefer
            payPalAuthAssertion = from.payPalAuthAssertion
            body = from.body
        }

        override fun authorizationId(authorizationId: String): Builder = apply {
            this.authorizationId = authorizationId
        }

        override fun payPalMockResponse(payPalMockResponse: String?): Builder = apply {
            this.payPalMockResponse = payPalMockResponse
        }

        override fun payPalRequestId(payPalRequestId: String?): Builder = apply {
            this.payPalRequestId = payPalRequestId
        }

        override fun prefer(prefer: String): Builder = apply { this.prefer = prefer }

        override fun payPalAuthAssertion(payPalAuthAssertion: String?): Builder = apply {
            this.payPalAuthAssertion = payPalAuthAssertion
        }

        override fun body(body: CaptureRequest?): Builder = apply { this.body = body }

        override fun build(): CaptureAuthorizedPaymentRequest =
            CaptureAuthorizedPaymentRequest(
                authorizationId = checkNotNull(authorizationId) { "authorizationId is required" },
                payPalMockResponse = payPalMockResponse,
                payPalRequestId = payPalRequestId,
                prefer = prefer,
                payPalAuthAssertion = payPalAuthAssertion,
                body = body,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CaptureAuthorizedPaymentRequest &&
                authorizationId == other.authorizationId &&
                payPalMockResponse == other.payPalMockResponse &&
                payPalRequestId == other.payPalRequestId &&
                prefer == other.prefer &&
                payPalAuthAssertion == other.payPalAuthAssertion &&
                body == other.body)

    override fun hashCode(): Int =
        Objects.hash(
            authorizationId,
            payPalMockResponse,
            payPalRequestId,
            prefer,
            payPalAuthAssertion,
            body,
        )

    override fun toString(): String =
        "CaptureAuthorizedPaymentRequest{authorizationId=$authorizationId, payPalMockResponse=$payPalMockResponse, payPalRequestId=$payPalRequestId, prefer=$prefer, payPalAuthAssertion=$payPalAuthAssertion, body=$body}"

    companion object {
        @JvmStatic fun builder(): AuthorizationIdStage = Builder()
    }
}
