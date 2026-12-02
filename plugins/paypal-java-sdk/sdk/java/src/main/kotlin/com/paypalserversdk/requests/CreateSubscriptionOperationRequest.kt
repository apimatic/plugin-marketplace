package com.paypalserversdk.requests

import com.paypalserversdk.models.CreateSubscriptionRequest
import java.util.Objects

class CreateSubscriptionOperationRequest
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
    /**
     * The PayPal Client Metadata Id(CMID) is used to provide device-specific information to
     * PayPal's risk engine. This is crucial for transactions that require device-specific risk
     * assessments. Merchants typically use the Paypal SDK that automatically submits the CMID or
     * they use tools like Fraudnet JS for web or Magnes JS for mobile to generate the CMID on the
     * frontend and then pass it to the API as part of the request headers.
     */
    @get:JvmName("payPalClientMetadataId") val payPalClientMetadataId: String?,
    @get:JvmName("body") val body: CreateSubscriptionRequest?,
) {

    interface FinalStage {
        fun prefer(prefer: String): FinalStage

        fun payPalRequestId(payPalRequestId: String?): FinalStage

        fun payPalClientMetadataId(payPalClientMetadataId: String?): FinalStage

        fun body(body: CreateSubscriptionRequest?): FinalStage

        fun build(): CreateSubscriptionOperationRequest
    }

    private class Builder : FinalStage {
        private var prefer: String = "return=minimal"
        private var payPalRequestId: String? = null
        private var payPalClientMetadataId: String? = null
        private var body: CreateSubscriptionRequest? = null

        constructor()

        constructor(from: CreateSubscriptionOperationRequest) {
            prefer = from.prefer
            payPalRequestId = from.payPalRequestId
            payPalClientMetadataId = from.payPalClientMetadataId
            body = from.body
        }

        override fun prefer(prefer: String): Builder = apply { this.prefer = prefer }

        override fun payPalRequestId(payPalRequestId: String?): Builder = apply {
            this.payPalRequestId = payPalRequestId
        }

        override fun payPalClientMetadataId(payPalClientMetadataId: String?): Builder = apply {
            this.payPalClientMetadataId = payPalClientMetadataId
        }

        override fun body(body: CreateSubscriptionRequest?): Builder = apply { this.body = body }

        override fun build(): CreateSubscriptionOperationRequest =
            CreateSubscriptionOperationRequest(
                prefer = prefer,
                payPalRequestId = payPalRequestId,
                payPalClientMetadataId = payPalClientMetadataId,
                body = body,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CreateSubscriptionOperationRequest &&
                prefer == other.prefer &&
                payPalRequestId == other.payPalRequestId &&
                payPalClientMetadataId == other.payPalClientMetadataId &&
                body == other.body)

    override fun hashCode(): Int =
        Objects.hash(prefer, payPalRequestId, payPalClientMetadataId, body)

    override fun toString(): String =
        "CreateSubscriptionOperationRequest{prefer=$prefer, payPalRequestId=$payPalRequestId, payPalClientMetadataId=$payPalClientMetadataId, body=$body}"

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
