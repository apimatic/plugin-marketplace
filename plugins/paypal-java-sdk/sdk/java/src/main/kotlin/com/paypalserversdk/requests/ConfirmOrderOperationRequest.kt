package com.paypalserversdk.requests

import com.paypalserversdk.models.ConfirmOrderRequest
import java.util.Objects

class ConfirmOrderOperationRequest
private constructor(
    /** The ID of the order for which the payer confirms their intent to pay. */
    @get:JvmName("id") val id: String,
    @get:JvmName("payPalClientMetadataId") val payPalClientMetadataId: String?,
    /**
     * An API-caller-provided JSON Web Token (JWT) assertion that identifies the merchant. For
     * details, see PayPal-Auth-Assertion.
     */
    @get:JvmName("payPalAuthAssertion") val payPalAuthAssertion: String?,
    /**
     * The preferred server response upon successful completion of the request. Value is:
     * return=minimal. The server returns a minimal response to optimize communication between the
     * API caller and the server. A minimal response includes the id, status and HATEOAS links.
     * return=representation. The server returns a complete resource representation, including the
     * current state of the resource.
     */
    @get:JvmName("prefer") val prefer: String,
    @get:JvmName("body") val body: ConfirmOrderRequest?,
) {

    interface IdStage {
        fun id(id: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun payPalClientMetadataId(payPalClientMetadataId: String?): FinalStage

        fun payPalAuthAssertion(payPalAuthAssertion: String?): FinalStage

        fun prefer(prefer: String): FinalStage

        fun body(body: ConfirmOrderRequest?): FinalStage

        fun build(): ConfirmOrderOperationRequest
    }

    private class Builder : IdStage, FinalStage {
        private var id: String? = null
        private var payPalClientMetadataId: String? = null
        private var payPalAuthAssertion: String? = null
        private var prefer: String = "return=minimal"
        private var body: ConfirmOrderRequest? = null

        constructor()

        constructor(from: ConfirmOrderOperationRequest) {
            id = from.id
            payPalClientMetadataId = from.payPalClientMetadataId
            payPalAuthAssertion = from.payPalAuthAssertion
            prefer = from.prefer
            body = from.body
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun payPalClientMetadataId(payPalClientMetadataId: String?): Builder = apply {
            this.payPalClientMetadataId = payPalClientMetadataId
        }

        override fun payPalAuthAssertion(payPalAuthAssertion: String?): Builder = apply {
            this.payPalAuthAssertion = payPalAuthAssertion
        }

        override fun prefer(prefer: String): Builder = apply { this.prefer = prefer }

        override fun body(body: ConfirmOrderRequest?): Builder = apply { this.body = body }

        override fun build(): ConfirmOrderOperationRequest =
            ConfirmOrderOperationRequest(
                id = checkNotNull(id) { "id is required" },
                payPalClientMetadataId = payPalClientMetadataId,
                payPalAuthAssertion = payPalAuthAssertion,
                prefer = prefer,
                body = body,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ConfirmOrderOperationRequest &&
                id == other.id &&
                payPalClientMetadataId == other.payPalClientMetadataId &&
                payPalAuthAssertion == other.payPalAuthAssertion &&
                prefer == other.prefer &&
                body == other.body)

    override fun hashCode(): Int =
        Objects.hash(id, payPalClientMetadataId, payPalAuthAssertion, prefer, body)

    override fun toString(): String =
        "ConfirmOrderOperationRequest{id=$id, payPalClientMetadataId=$payPalClientMetadataId, payPalAuthAssertion=$payPalAuthAssertion, prefer=$prefer, body=$body}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
