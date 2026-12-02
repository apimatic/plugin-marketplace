package com.paypalserversdk.requests

import com.paypalserversdk.models.SuspendSubscription
import java.util.Objects

class SuspendSubscriptionRequest
private constructor(
    /** The ID of the subscription. */
    @get:JvmName("id") val id: String,
    @get:JvmName("body") val body: SuspendSubscription?,
) {

    interface IdStage {
        fun id(id: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun body(body: SuspendSubscription?): FinalStage

        fun build(): SuspendSubscriptionRequest
    }

    private class Builder : IdStage, FinalStage {
        private var id: String? = null
        private var body: SuspendSubscription? = null

        constructor()

        constructor(from: SuspendSubscriptionRequest) {
            id = from.id
            body = from.body
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun body(body: SuspendSubscription?): Builder = apply { this.body = body }

        override fun build(): SuspendSubscriptionRequest =
            SuspendSubscriptionRequest(id = checkNotNull(id) { "id is required" }, body = body)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SuspendSubscriptionRequest && id == other.id && body == other.body)

    override fun hashCode(): Int = Objects.hash(id, body)

    override fun toString(): String = "SuspendSubscriptionRequest{id=$id, body=$body}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
