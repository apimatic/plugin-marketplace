package com.paypalserversdk.requests

import com.paypalserversdk.models.OrderAuthorizeRequest
import java.util.Objects

class AuthorizeOrderRequest
private constructor(
    /** The ID of the order for which to authorize. */
    @get:JvmName("id") val id: String,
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
    /**
     * The preferred server response upon successful completion of the request. Value is:
     * return=minimal. The server returns a minimal response to optimize communication between the
     * API caller and the server. A minimal response includes the id, status and HATEOAS links.
     * return=representation. The server returns a complete resource representation, including the
     * current state of the resource.
     */
    @get:JvmName("prefer") val prefer: String,
    @get:JvmName("payPalClientMetadataId") val payPalClientMetadataId: String?,
    /**
     * An API-caller-provided JSON Web Token (JWT) assertion that identifies the merchant. For
     * details, see PayPal-Auth-Assertion.
     */
    @get:JvmName("payPalAuthAssertion") val payPalAuthAssertion: String?,
    @get:JvmName("body") val body: OrderAuthorizeRequest?,
) {

    interface IdStage {
        fun id(id: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun payPalMockResponse(payPalMockResponse: String?): FinalStage

        fun payPalRequestId(payPalRequestId: String?): FinalStage

        fun prefer(prefer: String): FinalStage

        fun payPalClientMetadataId(payPalClientMetadataId: String?): FinalStage

        fun payPalAuthAssertion(payPalAuthAssertion: String?): FinalStage

        fun body(body: OrderAuthorizeRequest?): FinalStage

        fun build(): AuthorizeOrderRequest
    }

    private class Builder : IdStage, FinalStage {
        private var id: String? = null
        private var payPalMockResponse: String? = null
        private var payPalRequestId: String? = null
        private var prefer: String = "return=minimal"
        private var payPalClientMetadataId: String? = null
        private var payPalAuthAssertion: String? = null
        private var body: OrderAuthorizeRequest? = null

        constructor()

        constructor(from: AuthorizeOrderRequest) {
            id = from.id
            payPalMockResponse = from.payPalMockResponse
            payPalRequestId = from.payPalRequestId
            prefer = from.prefer
            payPalClientMetadataId = from.payPalClientMetadataId
            payPalAuthAssertion = from.payPalAuthAssertion
            body = from.body
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun payPalMockResponse(payPalMockResponse: String?): Builder = apply {
            this.payPalMockResponse = payPalMockResponse
        }

        override fun payPalRequestId(payPalRequestId: String?): Builder = apply {
            this.payPalRequestId = payPalRequestId
        }

        override fun prefer(prefer: String): Builder = apply { this.prefer = prefer }

        override fun payPalClientMetadataId(payPalClientMetadataId: String?): Builder = apply {
            this.payPalClientMetadataId = payPalClientMetadataId
        }

        override fun payPalAuthAssertion(payPalAuthAssertion: String?): Builder = apply {
            this.payPalAuthAssertion = payPalAuthAssertion
        }

        override fun body(body: OrderAuthorizeRequest?): Builder = apply { this.body = body }

        override fun build(): AuthorizeOrderRequest =
            AuthorizeOrderRequest(
                id = checkNotNull(id) { "id is required" },
                payPalMockResponse = payPalMockResponse,
                payPalRequestId = payPalRequestId,
                prefer = prefer,
                payPalClientMetadataId = payPalClientMetadataId,
                payPalAuthAssertion = payPalAuthAssertion,
                body = body,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is AuthorizeOrderRequest &&
                id == other.id &&
                payPalMockResponse == other.payPalMockResponse &&
                payPalRequestId == other.payPalRequestId &&
                prefer == other.prefer &&
                payPalClientMetadataId == other.payPalClientMetadataId &&
                payPalAuthAssertion == other.payPalAuthAssertion &&
                body == other.body)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            payPalMockResponse,
            payPalRequestId,
            prefer,
            payPalClientMetadataId,
            payPalAuthAssertion,
            body,
        )

    override fun toString(): String =
        "AuthorizeOrderRequest{id=$id, payPalMockResponse=$payPalMockResponse, payPalRequestId=$payPalRequestId, prefer=$prefer, payPalClientMetadataId=$payPalClientMetadataId, payPalAuthAssertion=$payPalAuthAssertion, body=$body}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
