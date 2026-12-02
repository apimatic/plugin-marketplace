package com.paypalserversdk.requests

import com.paypalserversdk.models.PlanRequest
import java.util.Objects

class CreateBillingPlanRequest
private constructor(
    /**
     * The preferred server response upon successful completion of the request. Value is:
     * return=minimal. The server returns a minimal response to optimize communication between the
     * API caller and the server. A minimal response includes the id, status and HATEOAS links.
     * return=representation. The server returns a complete resource representation, including the
     * current state of the resource.
     */
    @get:JvmName("prefer") val prefer: String,
    /** The server stores keys for 72 hours. */
    @get:JvmName("payPalRequestId") val payPalRequestId: String?,
    @get:JvmName("body") val body: PlanRequest?,
) {

    interface FinalStage {
        fun prefer(prefer: String): FinalStage

        fun payPalRequestId(payPalRequestId: String?): FinalStage

        fun body(body: PlanRequest?): FinalStage

        fun build(): CreateBillingPlanRequest
    }

    private class Builder : FinalStage {
        private var prefer: String = "return=minimal"
        private var payPalRequestId: String? = null
        private var body: PlanRequest? = null

        constructor()

        constructor(from: CreateBillingPlanRequest) {
            prefer = from.prefer
            payPalRequestId = from.payPalRequestId
            body = from.body
        }

        override fun prefer(prefer: String): Builder = apply { this.prefer = prefer }

        override fun payPalRequestId(payPalRequestId: String?): Builder = apply {
            this.payPalRequestId = payPalRequestId
        }

        override fun body(body: PlanRequest?): Builder = apply { this.body = body }

        override fun build(): CreateBillingPlanRequest =
            CreateBillingPlanRequest(
                prefer = prefer,
                payPalRequestId = payPalRequestId,
                body = body,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CreateBillingPlanRequest &&
                prefer == other.prefer &&
                payPalRequestId == other.payPalRequestId &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(prefer, payPalRequestId, body)

    override fun toString(): String =
        "CreateBillingPlanRequest{prefer=$prefer, payPalRequestId=$payPalRequestId, body=$body}"

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
