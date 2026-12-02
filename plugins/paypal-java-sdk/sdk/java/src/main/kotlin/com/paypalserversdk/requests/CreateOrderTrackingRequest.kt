package com.paypalserversdk.requests

import com.paypalserversdk.models.OrderTrackerRequest
import java.util.Objects

class CreateOrderTrackingRequest
private constructor(
    /** The ID of the order that the tracking information is associated with. */
    @get:JvmName("id") val id: String,
    /**
     * An API-caller-provided JSON Web Token (JWT) assertion that identifies the merchant. For
     * details, see PayPal-Auth-Assertion.
     */
    @get:JvmName("payPalAuthAssertion") val payPalAuthAssertion: String?,
    @get:JvmName("body") val body: OrderTrackerRequest,
) {

    interface IdStage {
        fun id(id: String): BodyStage
    }

    interface BodyStage {
        fun body(body: OrderTrackerRequest): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun payPalAuthAssertion(payPalAuthAssertion: String?): FinalStage

        fun body(body: OrderTrackerRequest): FinalStage

        fun build(): CreateOrderTrackingRequest
    }

    private class Builder : IdStage, BodyStage, FinalStage {
        private var id: String? = null
        private var payPalAuthAssertion: String? = null
        private var body: OrderTrackerRequest? = null

        constructor()

        constructor(from: CreateOrderTrackingRequest) {
            id = from.id
            payPalAuthAssertion = from.payPalAuthAssertion
            body = from.body
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun payPalAuthAssertion(payPalAuthAssertion: String?): Builder = apply {
            this.payPalAuthAssertion = payPalAuthAssertion
        }

        override fun body(body: OrderTrackerRequest): Builder = apply { this.body = body }

        override fun build(): CreateOrderTrackingRequest =
            CreateOrderTrackingRequest(
                id = checkNotNull(id) { "id is required" },
                payPalAuthAssertion = payPalAuthAssertion,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CreateOrderTrackingRequest &&
                id == other.id &&
                payPalAuthAssertion == other.payPalAuthAssertion &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(id, payPalAuthAssertion, body)

    override fun toString(): String =
        "CreateOrderTrackingRequest{id=$id, payPalAuthAssertion=$payPalAuthAssertion, body=$body}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
