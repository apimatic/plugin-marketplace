package com.paypalserversdk.requests

import com.paypalserversdk.models.CaptureSubscriptionRequest
import java.util.Objects

class CaptureSubscriptionOperationRequest
private constructor(
    /** The ID of the subscription. */
    @get:JvmName("id") val id: String,
    /** The server stores keys for 72 hours. */
    @get:JvmName("payPalRequestId") val payPalRequestId: String?,
    @get:JvmName("body") val body: CaptureSubscriptionRequest?,
) {

    interface IdStage {
        fun id(id: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun payPalRequestId(payPalRequestId: String?): FinalStage

        fun body(body: CaptureSubscriptionRequest?): FinalStage

        fun build(): CaptureSubscriptionOperationRequest
    }

    private class Builder : IdStage, FinalStage {
        private var id: String? = null
        private var payPalRequestId: String? = null
        private var body: CaptureSubscriptionRequest? = null

        constructor()

        constructor(from: CaptureSubscriptionOperationRequest) {
            id = from.id
            payPalRequestId = from.payPalRequestId
            body = from.body
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun payPalRequestId(payPalRequestId: String?): Builder = apply {
            this.payPalRequestId = payPalRequestId
        }

        override fun body(body: CaptureSubscriptionRequest?): Builder = apply { this.body = body }

        override fun build(): CaptureSubscriptionOperationRequest =
            CaptureSubscriptionOperationRequest(
                id = checkNotNull(id) { "id is required" },
                payPalRequestId = payPalRequestId,
                body = body,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CaptureSubscriptionOperationRequest &&
                id == other.id &&
                payPalRequestId == other.payPalRequestId &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(id, payPalRequestId, body)

    override fun toString(): String =
        "CaptureSubscriptionOperationRequest{id=$id, payPalRequestId=$payPalRequestId, body=$body}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
