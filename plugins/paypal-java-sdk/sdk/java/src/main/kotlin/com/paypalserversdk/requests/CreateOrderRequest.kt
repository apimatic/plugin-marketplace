package com.paypalserversdk.requests

import com.paypalserversdk.models.OrderRequest
import java.util.Objects

class CreateOrderRequest
private constructor(
    /**
     * PayPal's REST API uses a request header to invoke negative testing in the sandbox. This
     * header configures the sandbox into a negative testing state for transactions that include the
     * merchant.
     */
    @get:JvmName("payPalMockResponse") val payPalMockResponse: String?,
    /**
     * The server stores keys for 6 hours. The API callers can request the times to up to 72 hours
     * by speaking to their Account Manager. It is mandatory for all single-step create order calls
     * (E.g. Create Order Request with payment source information like Card, PayPal.vault_id,
     * PayPal.billing_agreement_id, etc).
     */
    @get:JvmName("payPalRequestId") val payPalRequestId: String?,
    @get:JvmName("payPalPartnerAttributionId") val payPalPartnerAttributionId: String?,
    @get:JvmName("payPalClientMetadataId") val payPalClientMetadataId: String?,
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
     * details, see PayPal-Auth-Assertion.
     */
    @get:JvmName("payPalAuthAssertion") val payPalAuthAssertion: String?,
    @get:JvmName("body") val body: OrderRequest,
) {

    interface BodyStage {
        fun body(body: OrderRequest): FinalStage
    }

    interface FinalStage {
        fun payPalMockResponse(payPalMockResponse: String?): FinalStage

        fun payPalRequestId(payPalRequestId: String?): FinalStage

        fun payPalPartnerAttributionId(payPalPartnerAttributionId: String?): FinalStage

        fun payPalClientMetadataId(payPalClientMetadataId: String?): FinalStage

        fun prefer(prefer: String): FinalStage

        fun payPalAuthAssertion(payPalAuthAssertion: String?): FinalStage

        fun body(body: OrderRequest): FinalStage

        fun build(): CreateOrderRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var payPalMockResponse: String? = null
        private var payPalRequestId: String? = null
        private var payPalPartnerAttributionId: String? = null
        private var payPalClientMetadataId: String? = null
        private var prefer: String = "return=minimal"
        private var payPalAuthAssertion: String? = null
        private var body: OrderRequest? = null

        constructor()

        constructor(from: CreateOrderRequest) {
            payPalMockResponse = from.payPalMockResponse
            payPalRequestId = from.payPalRequestId
            payPalPartnerAttributionId = from.payPalPartnerAttributionId
            payPalClientMetadataId = from.payPalClientMetadataId
            prefer = from.prefer
            payPalAuthAssertion = from.payPalAuthAssertion
            body = from.body
        }

        override fun payPalMockResponse(payPalMockResponse: String?): Builder = apply {
            this.payPalMockResponse = payPalMockResponse
        }

        override fun payPalRequestId(payPalRequestId: String?): Builder = apply {
            this.payPalRequestId = payPalRequestId
        }

        override fun payPalPartnerAttributionId(payPalPartnerAttributionId: String?): Builder =
            apply {
                this.payPalPartnerAttributionId = payPalPartnerAttributionId
            }

        override fun payPalClientMetadataId(payPalClientMetadataId: String?): Builder = apply {
            this.payPalClientMetadataId = payPalClientMetadataId
        }

        override fun prefer(prefer: String): Builder = apply { this.prefer = prefer }

        override fun payPalAuthAssertion(payPalAuthAssertion: String?): Builder = apply {
            this.payPalAuthAssertion = payPalAuthAssertion
        }

        override fun body(body: OrderRequest): Builder = apply { this.body = body }

        override fun build(): CreateOrderRequest =
            CreateOrderRequest(
                payPalMockResponse = payPalMockResponse,
                payPalRequestId = payPalRequestId,
                payPalPartnerAttributionId = payPalPartnerAttributionId,
                payPalClientMetadataId = payPalClientMetadataId,
                prefer = prefer,
                payPalAuthAssertion = payPalAuthAssertion,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CreateOrderRequest &&
                payPalMockResponse == other.payPalMockResponse &&
                payPalRequestId == other.payPalRequestId &&
                payPalPartnerAttributionId == other.payPalPartnerAttributionId &&
                payPalClientMetadataId == other.payPalClientMetadataId &&
                prefer == other.prefer &&
                payPalAuthAssertion == other.payPalAuthAssertion &&
                body == other.body)

    override fun hashCode(): Int =
        Objects.hash(
            payPalMockResponse,
            payPalRequestId,
            payPalPartnerAttributionId,
            payPalClientMetadataId,
            prefer,
            payPalAuthAssertion,
            body,
        )

    override fun toString(): String =
        "CreateOrderRequest{payPalMockResponse=$payPalMockResponse, payPalRequestId=$payPalRequestId, payPalPartnerAttributionId=$payPalPartnerAttributionId, payPalClientMetadataId=$payPalClientMetadataId, prefer=$prefer, payPalAuthAssertion=$payPalAuthAssertion, body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
