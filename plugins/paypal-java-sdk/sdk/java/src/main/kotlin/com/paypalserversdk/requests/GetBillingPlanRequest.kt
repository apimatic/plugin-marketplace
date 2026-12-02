package com.paypalserversdk.requests

import java.util.Objects

class GetBillingPlanRequest
private constructor(
    /** The ID of the plan. */
    @get:JvmName("id") val id: String
) {

    interface IdStage {
        fun id(id: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun build(): GetBillingPlanRequest
    }

    private class Builder : IdStage, FinalStage {
        private var id: String? = null

        constructor()

        constructor(from: GetBillingPlanRequest) {
            id = from.id
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun build(): GetBillingPlanRequest =
            GetBillingPlanRequest(id = checkNotNull(id) { "id is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is GetBillingPlanRequest && id == other.id)

    override fun hashCode(): Int = Objects.hash(id)

    override fun toString(): String = "GetBillingPlanRequest{id=$id}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
