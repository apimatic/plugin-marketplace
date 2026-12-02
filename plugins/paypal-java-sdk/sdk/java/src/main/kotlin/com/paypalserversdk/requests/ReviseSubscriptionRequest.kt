package com.paypalserversdk.requests

import com.paypalserversdk.models.ModifySubscriptionRequest
import java.util.Objects

class ReviseSubscriptionRequest
private constructor(
    /** The ID of the subscription. */
    @get:JvmName("id") val id: String,
    @get:JvmName("body") val body: ModifySubscriptionRequest?,
) {

    interface IdStage {
        fun id(id: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun body(body: ModifySubscriptionRequest?): FinalStage

        fun build(): ReviseSubscriptionRequest
    }

    private class Builder : IdStage, FinalStage {
        private var id: String? = null
        private var body: ModifySubscriptionRequest? = null

        constructor()

        constructor(from: ReviseSubscriptionRequest) {
            id = from.id
            body = from.body
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun body(body: ModifySubscriptionRequest?): Builder = apply { this.body = body }

        override fun build(): ReviseSubscriptionRequest =
            ReviseSubscriptionRequest(id = checkNotNull(id) { "id is required" }, body = body)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ReviseSubscriptionRequest && id == other.id && body == other.body)

    override fun hashCode(): Int = Objects.hash(id, body)

    override fun toString(): String = "ReviseSubscriptionRequest{id=$id, body=$body}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
