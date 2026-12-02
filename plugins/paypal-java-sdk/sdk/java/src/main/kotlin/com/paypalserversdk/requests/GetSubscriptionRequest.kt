package com.paypalserversdk.requests

import java.util.Objects

class GetSubscriptionRequest
private constructor(
    /** The ID of the subscription. */
    @get:JvmName("id") val id: String,
    /**
     * List of fields that are to be returned in the response. Possible value for fields are
     * last_failed_payment and plan.
     */
    @get:JvmName("fields") val fields: String?,
) {

    interface IdStage {
        fun id(id: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun fields(fields: String?): FinalStage

        fun build(): GetSubscriptionRequest
    }

    private class Builder : IdStage, FinalStage {
        private var id: String? = null
        private var fields: String? = null

        constructor()

        constructor(from: GetSubscriptionRequest) {
            id = from.id
            fields = from.fields
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun fields(fields: String?): Builder = apply { this.fields = fields }

        override fun build(): GetSubscriptionRequest =
            GetSubscriptionRequest(id = checkNotNull(id) { "id is required" }, fields = fields)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GetSubscriptionRequest && id == other.id && fields == other.fields)

    override fun hashCode(): Int = Objects.hash(id, fields)

    override fun toString(): String = "GetSubscriptionRequest{id=$id, fields=$fields}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
