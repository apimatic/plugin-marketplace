package com.paypalserversdk.requests

import com.paypalserversdk.models.Patch
import java.util.Collections
import java.util.Objects

class UpdateOrderTrackingRequest
private constructor(
    /** The ID of the order that the tracking information is associated with. */
    @get:JvmName("id") val id: String,
    /** The order tracking ID. */
    @get:JvmName("trackerId") val trackerId: String,
    /**
     * An API-caller-provided JSON Web Token (JWT) assertion that identifies the merchant. For
     * details, see PayPal-Auth-Assertion.
     */
    @get:JvmName("payPalAuthAssertion") val payPalAuthAssertion: String?,
    @get:JvmName("body") val body: List<Patch>?,
) {

    interface IdStage {
        fun id(id: String): TrackerIdStage
    }

    interface TrackerIdStage {
        fun trackerId(trackerId: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun trackerId(trackerId: String): FinalStage

        fun payPalAuthAssertion(payPalAuthAssertion: String?): FinalStage

        fun body(body: List<Patch>?): FinalStage

        fun build(): UpdateOrderTrackingRequest
    }

    private class Builder : IdStage, TrackerIdStage, FinalStage {
        private var id: String? = null
        private var trackerId: String? = null
        private var payPalAuthAssertion: String? = null
        private var body: List<Patch>? = null

        constructor()

        constructor(from: UpdateOrderTrackingRequest) {
            id = from.id
            trackerId = from.trackerId
            payPalAuthAssertion = from.payPalAuthAssertion
            body = from.body
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun trackerId(trackerId: String): Builder = apply { this.trackerId = trackerId }

        override fun payPalAuthAssertion(payPalAuthAssertion: String?): Builder = apply {
            this.payPalAuthAssertion = payPalAuthAssertion
        }

        override fun body(body: List<Patch>?): Builder = apply { this.body = body }

        override fun build(): UpdateOrderTrackingRequest =
            UpdateOrderTrackingRequest(
                id = checkNotNull(id) { "id is required" },
                trackerId = checkNotNull(trackerId) { "trackerId is required" },
                payPalAuthAssertion = payPalAuthAssertion,
                body = body?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is UpdateOrderTrackingRequest &&
                id == other.id &&
                trackerId == other.trackerId &&
                payPalAuthAssertion == other.payPalAuthAssertion &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(id, trackerId, payPalAuthAssertion, body)

    override fun toString(): String =
        "UpdateOrderTrackingRequest{id=$id, trackerId=$trackerId, payPalAuthAssertion=$payPalAuthAssertion, body=$body}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
