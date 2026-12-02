package com.paypalserversdk.requests

import com.paypalserversdk.models.PaymentTokenRequest
import java.util.Objects

class CreatePaymentTokenRequest
private constructor(
    /** The server stores keys for 3 hours. */
    @get:JvmName("payPalRequestId") val payPalRequestId: String?,
    /** Payment Token creation with a financial instrument and an optional customer_id. */
    @get:JvmName("body") val body: PaymentTokenRequest,
) {

    interface BodyStage {
        fun body(body: PaymentTokenRequest): FinalStage
    }

    interface FinalStage {
        fun payPalRequestId(payPalRequestId: String?): FinalStage

        fun body(body: PaymentTokenRequest): FinalStage

        fun build(): CreatePaymentTokenRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var payPalRequestId: String? = null
        private var body: PaymentTokenRequest? = null

        constructor()

        constructor(from: CreatePaymentTokenRequest) {
            payPalRequestId = from.payPalRequestId
            body = from.body
        }

        override fun payPalRequestId(payPalRequestId: String?): Builder = apply {
            this.payPalRequestId = payPalRequestId
        }

        override fun body(body: PaymentTokenRequest): Builder = apply { this.body = body }

        override fun build(): CreatePaymentTokenRequest =
            CreatePaymentTokenRequest(
                payPalRequestId = payPalRequestId,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CreatePaymentTokenRequest &&
                payPalRequestId == other.payPalRequestId &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(payPalRequestId, body)

    override fun toString(): String =
        "CreatePaymentTokenRequest{payPalRequestId=$payPalRequestId, body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
