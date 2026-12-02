package com.paypalserversdk.requests

import com.paypalserversdk.models.Patch
import java.util.Collections
import java.util.Objects

class PatchSubscriptionRequest
private constructor(
    /** The ID for the subscription. */
    @get:JvmName("id") val id: String,
    @get:JvmName("body") val body: List<Patch>?,
) {

    interface IdStage {
        fun id(id: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun body(body: List<Patch>?): FinalStage

        fun build(): PatchSubscriptionRequest
    }

    private class Builder : IdStage, FinalStage {
        private var id: String? = null
        private var body: List<Patch>? = null

        constructor()

        constructor(from: PatchSubscriptionRequest) {
            id = from.id
            body = from.body
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun body(body: List<Patch>?): Builder = apply { this.body = body }

        override fun build(): PatchSubscriptionRequest =
            PatchSubscriptionRequest(
                id = checkNotNull(id) { "id is required" },
                body = body?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PatchSubscriptionRequest && id == other.id && body == other.body)

    override fun hashCode(): Int = Objects.hash(id, body)

    override fun toString(): String = "PatchSubscriptionRequest{id=$id, body=$body}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
