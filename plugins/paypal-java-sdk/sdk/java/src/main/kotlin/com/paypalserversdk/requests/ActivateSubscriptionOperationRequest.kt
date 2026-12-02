package com.paypalserversdk.requests

import com.paypalserversdk.models.ActivateSubscriptionRequest
import java.util.Objects

class ActivateSubscriptionOperationRequest
private constructor(
    /** The ID of the subscription. */
    @get:JvmName("id") val id: String,
    @get:JvmName("body") val body: ActivateSubscriptionRequest?,
) {

    interface IdStage {
        fun id(id: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun body(body: ActivateSubscriptionRequest?): FinalStage

        fun build(): ActivateSubscriptionOperationRequest
    }

    private class Builder : IdStage, FinalStage {
        private var id: String? = null
        private var body: ActivateSubscriptionRequest? = null

        constructor()

        constructor(from: ActivateSubscriptionOperationRequest) {
            id = from.id
            body = from.body
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun body(body: ActivateSubscriptionRequest?): Builder = apply { this.body = body }

        override fun build(): ActivateSubscriptionOperationRequest =
            ActivateSubscriptionOperationRequest(
                id = checkNotNull(id) { "id is required" },
                body = body,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ActivateSubscriptionOperationRequest && id == other.id && body == other.body)

    override fun hashCode(): Int = Objects.hash(id, body)

    override fun toString(): String = "ActivateSubscriptionOperationRequest{id=$id, body=$body}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
