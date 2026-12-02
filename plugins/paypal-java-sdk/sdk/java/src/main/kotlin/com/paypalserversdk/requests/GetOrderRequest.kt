package com.paypalserversdk.requests

import java.util.Objects

class GetOrderRequest
private constructor(
    /** The ID of the order for which to show details. */
    @get:JvmName("id") val id: String,
    /**
     * A comma-separated list of fields that should be returned for the order. Valid filter field is
     * `payment_source`.
     */
    @get:JvmName("fields") val fields: String?,
    /**
     * PayPal's REST API uses a request header to invoke negative testing in the sandbox. This
     * header configures the sandbox into a negative testing state for transactions that include the
     * merchant.
     */
    @get:JvmName("payPalMockResponse") val payPalMockResponse: String?,
    /**
     * An API-caller-provided JSON Web Token (JWT) assertion that identifies the merchant. For
     * details, see PayPal-Auth-Assertion.
     */
    @get:JvmName("payPalAuthAssertion") val payPalAuthAssertion: String?,
) {

    interface IdStage {
        fun id(id: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun fields(fields: String?): FinalStage

        fun payPalMockResponse(payPalMockResponse: String?): FinalStage

        fun payPalAuthAssertion(payPalAuthAssertion: String?): FinalStage

        fun build(): GetOrderRequest
    }

    private class Builder : IdStage, FinalStage {
        private var id: String? = null
        private var fields: String? = null
        private var payPalMockResponse: String? = null
        private var payPalAuthAssertion: String? = null

        constructor()

        constructor(from: GetOrderRequest) {
            id = from.id
            fields = from.fields
            payPalMockResponse = from.payPalMockResponse
            payPalAuthAssertion = from.payPalAuthAssertion
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun fields(fields: String?): Builder = apply { this.fields = fields }

        override fun payPalMockResponse(payPalMockResponse: String?): Builder = apply {
            this.payPalMockResponse = payPalMockResponse
        }

        override fun payPalAuthAssertion(payPalAuthAssertion: String?): Builder = apply {
            this.payPalAuthAssertion = payPalAuthAssertion
        }

        override fun build(): GetOrderRequest =
            GetOrderRequest(
                id = checkNotNull(id) { "id is required" },
                fields = fields,
                payPalMockResponse = payPalMockResponse,
                payPalAuthAssertion = payPalAuthAssertion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GetOrderRequest &&
                id == other.id &&
                fields == other.fields &&
                payPalMockResponse == other.payPalMockResponse &&
                payPalAuthAssertion == other.payPalAuthAssertion)

    override fun hashCode(): Int = Objects.hash(id, fields, payPalMockResponse, payPalAuthAssertion)

    override fun toString(): String =
        "GetOrderRequest{id=$id, fields=$fields, payPalMockResponse=$payPalMockResponse, payPalAuthAssertion=$payPalAuthAssertion}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
