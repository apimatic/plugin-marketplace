package com.paypalserversdk.requests

import java.util.Objects

class GetRefundRequest
private constructor(
    /** The PayPal-generated ID for the refund for which to show details. */
    @get:JvmName("refundId") val refundId: String,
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

    interface RefundIdStage {
        fun refundId(refundId: String): FinalStage
    }

    interface FinalStage {
        fun refundId(refundId: String): FinalStage

        fun payPalMockResponse(payPalMockResponse: String?): FinalStage

        fun payPalAuthAssertion(payPalAuthAssertion: String?): FinalStage

        fun build(): GetRefundRequest
    }

    private class Builder : RefundIdStage, FinalStage {
        private var refundId: String? = null
        private var payPalMockResponse: String? = null
        private var payPalAuthAssertion: String? = null

        constructor()

        constructor(from: GetRefundRequest) {
            refundId = from.refundId
            payPalMockResponse = from.payPalMockResponse
            payPalAuthAssertion = from.payPalAuthAssertion
        }

        override fun refundId(refundId: String): Builder = apply { this.refundId = refundId }

        override fun payPalMockResponse(payPalMockResponse: String?): Builder = apply {
            this.payPalMockResponse = payPalMockResponse
        }

        override fun payPalAuthAssertion(payPalAuthAssertion: String?): Builder = apply {
            this.payPalAuthAssertion = payPalAuthAssertion
        }

        override fun build(): GetRefundRequest =
            GetRefundRequest(
                refundId = checkNotNull(refundId) { "refundId is required" },
                payPalMockResponse = payPalMockResponse,
                payPalAuthAssertion = payPalAuthAssertion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GetRefundRequest &&
                refundId == other.refundId &&
                payPalMockResponse == other.payPalMockResponse &&
                payPalAuthAssertion == other.payPalAuthAssertion)

    override fun hashCode(): Int = Objects.hash(refundId, payPalMockResponse, payPalAuthAssertion)

    override fun toString(): String =
        "GetRefundRequest{refundId=$refundId, payPalMockResponse=$payPalMockResponse, payPalAuthAssertion=$payPalAuthAssertion}"

    companion object {
        @JvmStatic fun builder(): RefundIdStage = Builder()
    }
}
