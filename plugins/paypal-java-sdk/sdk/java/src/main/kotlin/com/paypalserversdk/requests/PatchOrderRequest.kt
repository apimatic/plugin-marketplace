package com.paypalserversdk.requests

import com.paypalserversdk.models.Patch
import java.util.Collections
import java.util.Objects

class PatchOrderRequest
private constructor(
    /** The ID of the order to update. */
    @get:JvmName("id") val id: String,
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
    @get:JvmName("body") val body: List<Patch>?,
) {

    interface IdStage {
        fun id(id: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun payPalMockResponse(payPalMockResponse: String?): FinalStage

        fun payPalAuthAssertion(payPalAuthAssertion: String?): FinalStage

        fun body(body: List<Patch>?): FinalStage

        fun build(): PatchOrderRequest
    }

    private class Builder : IdStage, FinalStage {
        private var id: String? = null
        private var payPalMockResponse: String? = null
        private var payPalAuthAssertion: String? = null
        private var body: List<Patch>? = null

        constructor()

        constructor(from: PatchOrderRequest) {
            id = from.id
            payPalMockResponse = from.payPalMockResponse
            payPalAuthAssertion = from.payPalAuthAssertion
            body = from.body
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun payPalMockResponse(payPalMockResponse: String?): Builder = apply {
            this.payPalMockResponse = payPalMockResponse
        }

        override fun payPalAuthAssertion(payPalAuthAssertion: String?): Builder = apply {
            this.payPalAuthAssertion = payPalAuthAssertion
        }

        override fun body(body: List<Patch>?): Builder = apply { this.body = body }

        override fun build(): PatchOrderRequest =
            PatchOrderRequest(
                id = checkNotNull(id) { "id is required" },
                payPalMockResponse = payPalMockResponse,
                payPalAuthAssertion = payPalAuthAssertion,
                body = body?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PatchOrderRequest &&
                id == other.id &&
                payPalMockResponse == other.payPalMockResponse &&
                payPalAuthAssertion == other.payPalAuthAssertion &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(id, payPalMockResponse, payPalAuthAssertion, body)

    override fun toString(): String =
        "PatchOrderRequest{id=$id, payPalMockResponse=$payPalMockResponse, payPalAuthAssertion=$payPalAuthAssertion, body=$body}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
