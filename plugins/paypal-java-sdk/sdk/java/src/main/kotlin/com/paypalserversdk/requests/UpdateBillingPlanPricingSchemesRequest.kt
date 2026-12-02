package com.paypalserversdk.requests

import com.paypalserversdk.models.UpdatePricingSchemesRequest
import java.util.Objects

class UpdateBillingPlanPricingSchemesRequest
private constructor(
    /** The ID for the plan. */
    @get:JvmName("id") val id: String,
    @get:JvmName("body") val body: UpdatePricingSchemesRequest?,
) {

    interface IdStage {
        fun id(id: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun body(body: UpdatePricingSchemesRequest?): FinalStage

        fun build(): UpdateBillingPlanPricingSchemesRequest
    }

    private class Builder : IdStage, FinalStage {
        private var id: String? = null
        private var body: UpdatePricingSchemesRequest? = null

        constructor()

        constructor(from: UpdateBillingPlanPricingSchemesRequest) {
            id = from.id
            body = from.body
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun body(body: UpdatePricingSchemesRequest?): Builder = apply { this.body = body }

        override fun build(): UpdateBillingPlanPricingSchemesRequest =
            UpdateBillingPlanPricingSchemesRequest(
                id = checkNotNull(id) { "id is required" },
                body = body,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is UpdateBillingPlanPricingSchemesRequest &&
                id == other.id &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(id, body)

    override fun toString(): String = "UpdateBillingPlanPricingSchemesRequest{id=$id, body=$body}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
