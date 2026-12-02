package com.paypalserversdk.requests

import java.util.Objects

class GetCapturedPaymentRequest
private constructor(
    /** The PayPal-generated ID for the captured payment for which to show details. */
    @get:JvmName("captureId") val captureId: String,
    /**
     * PayPal's REST API uses a request header to invoke negative testing in the sandbox. This
     * header configures the sandbox into a negative testing state for transactions that include the
     * merchant.
     */
    @get:JvmName("payPalMockResponse") val payPalMockResponse: String?,
) {

    interface CaptureIdStage {
        fun captureId(captureId: String): FinalStage
    }

    interface FinalStage {
        fun captureId(captureId: String): FinalStage

        fun payPalMockResponse(payPalMockResponse: String?): FinalStage

        fun build(): GetCapturedPaymentRequest
    }

    private class Builder : CaptureIdStage, FinalStage {
        private var captureId: String? = null
        private var payPalMockResponse: String? = null

        constructor()

        constructor(from: GetCapturedPaymentRequest) {
            captureId = from.captureId
            payPalMockResponse = from.payPalMockResponse
        }

        override fun captureId(captureId: String): Builder = apply { this.captureId = captureId }

        override fun payPalMockResponse(payPalMockResponse: String?): Builder = apply {
            this.payPalMockResponse = payPalMockResponse
        }

        override fun build(): GetCapturedPaymentRequest =
            GetCapturedPaymentRequest(
                captureId = checkNotNull(captureId) { "captureId is required" },
                payPalMockResponse = payPalMockResponse,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GetCapturedPaymentRequest &&
                captureId == other.captureId &&
                payPalMockResponse == other.payPalMockResponse)

    override fun hashCode(): Int = Objects.hash(captureId, payPalMockResponse)

    override fun toString(): String =
        "GetCapturedPaymentRequest{captureId=$captureId, payPalMockResponse=$payPalMockResponse}"

    companion object {
        @JvmStatic fun builder(): CaptureIdStage = Builder()
    }
}
