package com.paypalserversdk.requests

import com.paypalserversdk.models.CancelSubscriptionRequest
import java.util.Objects

class CancelSubscriptionOperationRequest
private constructor(
    /** The ID of the subscription. */
    @get:JvmName("id") val id: String,
    @get:JvmName("body") val body: CancelSubscriptionRequest?,
) {

    interface IdStage {
        fun id(id: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun body(body: CancelSubscriptionRequest?): FinalStage

        fun build(): CancelSubscriptionOperationRequest
    }

    private class Builder : IdStage, FinalStage {
        private var id: String? = null
        private var body: CancelSubscriptionRequest? = null

        constructor()

        constructor(from: CancelSubscriptionOperationRequest) {
            id = from.id
            body = from.body
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun body(body: CancelSubscriptionRequest?): Builder = apply { this.body = body }

        override fun build(): CancelSubscriptionOperationRequest =
            CancelSubscriptionOperationRequest(
                id = checkNotNull(id) { "id is required" },
                body = body,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CancelSubscriptionOperationRequest && id == other.id && body == other.body)

    override fun hashCode(): Int = Objects.hash(id, body)

    override fun toString(): String = "CancelSubscriptionOperationRequest{id=$id, body=$body}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
