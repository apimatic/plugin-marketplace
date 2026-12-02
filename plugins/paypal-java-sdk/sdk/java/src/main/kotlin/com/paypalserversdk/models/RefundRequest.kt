package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Refunds a captured payment, by ID. For a full refund, include an empty request body. For a
 * partial refund, include an amount object in the request body.
 */
@Serializable(with = RefundRequest.Serializer::class)
@KeepGeneratedSerializer
class RefundRequest
private constructor(
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("amount") @get:JvmName("amount") val amount: Money? = null,
    /**
     * The API caller-provided external ID. Used to reconcile API caller-initiated transactions with
     * PayPal transactions. Appears in transaction and settlement reports. The pattern is defined by
     * an external party and supports Unicode.
     */
    @SerialName("custom_id") @get:JvmName("customId") val customId: String? = null,
    /**
     * The API caller-provided external invoice ID for this order. The pattern is defined by an
     * external party and supports Unicode.
     */
    @SerialName("invoice_id") @get:JvmName("invoiceId") val invoiceId: String? = null,
    /**
     * The reason for the refund. Appears in both the payer's transaction history and the emails
     * that the payer receives. The pattern is defined by an external party and supports Unicode.
     */
    @SerialName("note_to_payer") @get:JvmName("noteToPayer") val noteToPayer: String? = null,
    /**
     * Any additional payments instructions during refund payment processing. This object is only
     * applicable to merchants that have been enabled for PayPal Commerce Platform for Marketplaces
     * and Platforms capability. Please speak to your account manager if you want to use this
     * capability.
     */
    @SerialName("payment_instruction")
    @get:JvmName("paymentInstruction")
    val paymentInstruction: RefundPaymentInstruction? = null,
) : JsonSerializable {

    interface FinalStage {
        fun amount(amount: Money?): FinalStage

        fun customId(customId: String?): FinalStage

        fun invoiceId(invoiceId: String?): FinalStage

        fun noteToPayer(noteToPayer: String?): FinalStage

        fun paymentInstruction(paymentInstruction: RefundPaymentInstruction?): FinalStage

        fun build(): RefundRequest
    }

    private class Builder : FinalStage {
        private var amount: Money? = null
        private var customId: String? = null
        private var invoiceId: String? = null
        private var noteToPayer: String? = null
        private var paymentInstruction: RefundPaymentInstruction? = null

        constructor()

        constructor(from: RefundRequest) {
            amount = from.amount
            customId = from.customId
            invoiceId = from.invoiceId
            noteToPayer = from.noteToPayer
            paymentInstruction = from.paymentInstruction
        }

        override fun amount(amount: Money?): Builder = apply { this.amount = amount }

        override fun customId(customId: String?): Builder = apply { this.customId = customId }

        override fun invoiceId(invoiceId: String?): Builder = apply { this.invoiceId = invoiceId }

        override fun noteToPayer(noteToPayer: String?): Builder = apply {
            this.noteToPayer = noteToPayer
        }

        override fun paymentInstruction(paymentInstruction: RefundPaymentInstruction?): Builder =
            apply {
                this.paymentInstruction = paymentInstruction
            }

        override fun build(): RefundRequest =
            RefundRequest(
                amount = amount,
                customId = customId,
                invoiceId = invoiceId,
                noteToPayer = noteToPayer,
                paymentInstruction = paymentInstruction,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is RefundRequest &&
                amount == other.amount &&
                customId == other.customId &&
                invoiceId == other.invoiceId &&
                noteToPayer == other.noteToPayer &&
                paymentInstruction == other.paymentInstruction)

    override fun hashCode(): Int =
        Objects.hash(amount, customId, invoiceId, noteToPayer, paymentInstruction)

    override fun toString(): String =
        "RefundRequest{amount=$amount, customId=$customId, invoiceId=$invoiceId, noteToPayer=$noteToPayer, paymentInstruction=$paymentInstruction}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<RefundRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
