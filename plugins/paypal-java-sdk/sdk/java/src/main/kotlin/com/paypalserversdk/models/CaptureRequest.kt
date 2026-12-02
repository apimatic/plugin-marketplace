package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Captures either a portion or the full authorized amount of an authorized payment. */
@Serializable(with = CaptureRequest.Serializer::class)
@KeepGeneratedSerializer
class CaptureRequest
private constructor(
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("amount") @get:JvmName("amount") val amount: Money? = null,
    /**
     * The API caller-provided external invoice number for this order. Appears in both the payer's
     * transaction history and the emails that the payer receives.
     */
    @SerialName("invoice_id") @get:JvmName("invoiceId") val invoiceId: String? = null,
    /**
     * Indicates whether you can make additional captures against the authorized payment. Set to
     * `true` if you do not intend to capture additional payments against the authorization. Set to
     * `false` if you intend to capture additional payments against the authorization.
     */
    @SerialName("final_capture")
    @EncodeDefault
    @get:JvmName("finalCapture")
    val finalCapture: Boolean = false,
    /**
     * Any additional payment instructions to be consider during payment processing. This processing
     * instruction is applicable for Capturing an order or Authorizing an Order.
     */
    @SerialName("payment_instruction")
    @get:JvmName("paymentInstruction")
    val paymentInstruction: CapturePaymentInstruction? = null,
    /**
     * An informational note about this settlement. Appears in both the payer's transaction history
     * and the emails that the payer receives.
     */
    @SerialName("note_to_payer") @get:JvmName("noteToPayer") val noteToPayer: String? = null,
    /** The payment descriptor on the payer's account statement. */
    @SerialName("soft_descriptor")
    @get:JvmName("softDescriptor")
    val softDescriptor: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun amount(amount: Money?): FinalStage

        fun invoiceId(invoiceId: String?): FinalStage

        fun finalCapture(finalCapture: Boolean): FinalStage

        fun paymentInstruction(paymentInstruction: CapturePaymentInstruction?): FinalStage

        fun noteToPayer(noteToPayer: String?): FinalStage

        fun softDescriptor(softDescriptor: String?): FinalStage

        fun build(): CaptureRequest
    }

    private class Builder : FinalStage {
        private var amount: Money? = null
        private var invoiceId: String? = null
        private var finalCapture: Boolean = false
        private var paymentInstruction: CapturePaymentInstruction? = null
        private var noteToPayer: String? = null
        private var softDescriptor: String? = null

        constructor()

        constructor(from: CaptureRequest) {
            amount = from.amount
            invoiceId = from.invoiceId
            finalCapture = from.finalCapture
            paymentInstruction = from.paymentInstruction
            noteToPayer = from.noteToPayer
            softDescriptor = from.softDescriptor
        }

        override fun amount(amount: Money?): Builder = apply { this.amount = amount }

        override fun invoiceId(invoiceId: String?): Builder = apply { this.invoiceId = invoiceId }

        override fun finalCapture(finalCapture: Boolean): Builder = apply {
            this.finalCapture = finalCapture
        }

        override fun paymentInstruction(paymentInstruction: CapturePaymentInstruction?): Builder =
            apply {
                this.paymentInstruction = paymentInstruction
            }

        override fun noteToPayer(noteToPayer: String?): Builder = apply {
            this.noteToPayer = noteToPayer
        }

        override fun softDescriptor(softDescriptor: String?): Builder = apply {
            this.softDescriptor = softDescriptor
        }

        override fun build(): CaptureRequest =
            CaptureRequest(
                amount = amount,
                invoiceId = invoiceId,
                finalCapture = finalCapture,
                paymentInstruction = paymentInstruction,
                noteToPayer = noteToPayer,
                softDescriptor = softDescriptor,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CaptureRequest &&
                amount == other.amount &&
                invoiceId == other.invoiceId &&
                finalCapture == other.finalCapture &&
                paymentInstruction == other.paymentInstruction &&
                noteToPayer == other.noteToPayer &&
                softDescriptor == other.softDescriptor)

    override fun hashCode(): Int =
        Objects.hash(
            amount,
            invoiceId,
            finalCapture,
            paymentInstruction,
            noteToPayer,
            softDescriptor,
        )

    override fun toString(): String =
        "CaptureRequest{amount=$amount, invoiceId=$invoiceId, finalCapture=$finalCapture, paymentInstruction=$paymentInstruction, noteToPayer=$noteToPayer, softDescriptor=$softDescriptor}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CaptureRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
