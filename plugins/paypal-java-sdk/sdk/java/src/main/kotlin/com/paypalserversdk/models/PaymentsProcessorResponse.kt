package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.AvsCode
import com.paypalserversdk.models.enums.CvvCode
import com.paypalserversdk.models.enums.PaymentAdviceCode
import com.paypalserversdk.models.enums.ProcessorResponseCode
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * The processor response information for payment requests, such as direct credit card transactions.
 */
@Serializable(with = PaymentsProcessorResponse.Serializer::class)
@KeepGeneratedSerializer
class PaymentsProcessorResponse
private constructor(
    /**
     * The address verification code for Visa, Discover, Mastercard, or American Express
     * transactions.
     */
    @SerialName("avs_code") @get:JvmName("avsCode") val avsCode: AvsCode? = null,
    /** The card verification value code for for Visa, Discover, Mastercard, or American Express. */
    @SerialName("cvv_code") @get:JvmName("cvvCode") val cvvCode: CvvCode? = null,
    /** Processor response code for the non-PayPal payment processor errors. */
    @SerialName("response_code")
    @get:JvmName("responseCode")
    val responseCode: ProcessorResponseCode? = null,
    /**
     * The declined payment transactions might have payment advice codes. The card networks, like
     * Visa and Mastercard, return payment advice codes.
     */
    @SerialName("payment_advice_code")
    @get:JvmName("paymentAdviceCode")
    val paymentAdviceCode: PaymentAdviceCode? = null,
) : JsonSerializable {

    interface FinalStage {
        fun avsCode(avsCode: AvsCode?): FinalStage

        fun cvvCode(cvvCode: CvvCode?): FinalStage

        fun responseCode(responseCode: ProcessorResponseCode?): FinalStage

        fun paymentAdviceCode(paymentAdviceCode: PaymentAdviceCode?): FinalStage

        fun build(): PaymentsProcessorResponse
    }

    private class Builder : FinalStage {
        private var avsCode: AvsCode? = null
        private var cvvCode: CvvCode? = null
        private var responseCode: ProcessorResponseCode? = null
        private var paymentAdviceCode: PaymentAdviceCode? = null

        constructor()

        constructor(from: PaymentsProcessorResponse) {
            avsCode = from.avsCode
            cvvCode = from.cvvCode
            responseCode = from.responseCode
            paymentAdviceCode = from.paymentAdviceCode
        }

        override fun avsCode(avsCode: AvsCode?): Builder = apply { this.avsCode = avsCode }

        override fun cvvCode(cvvCode: CvvCode?): Builder = apply { this.cvvCode = cvvCode }

        override fun responseCode(responseCode: ProcessorResponseCode?): Builder = apply {
            this.responseCode = responseCode
        }

        override fun paymentAdviceCode(paymentAdviceCode: PaymentAdviceCode?): Builder = apply {
            this.paymentAdviceCode = paymentAdviceCode
        }

        override fun build(): PaymentsProcessorResponse =
            PaymentsProcessorResponse(
                avsCode = avsCode,
                cvvCode = cvvCode,
                responseCode = responseCode,
                paymentAdviceCode = paymentAdviceCode,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PaymentsProcessorResponse &&
                avsCode == other.avsCode &&
                cvvCode == other.cvvCode &&
                responseCode == other.responseCode &&
                paymentAdviceCode == other.paymentAdviceCode)

    override fun hashCode(): Int = Objects.hash(avsCode, cvvCode, responseCode, paymentAdviceCode)

    override fun toString(): String =
        "PaymentsProcessorResponse{avsCode=$avsCode, cvvCode=$cvvCode, responseCode=$responseCode, paymentAdviceCode=$paymentAdviceCode}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PaymentsProcessorResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
