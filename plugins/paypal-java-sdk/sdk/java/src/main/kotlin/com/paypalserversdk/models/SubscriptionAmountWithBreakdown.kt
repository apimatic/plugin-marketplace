package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The breakdown details for the amount. Includes the gross, tax, fee, and shipping amounts. */
@Serializable(with = SubscriptionAmountWithBreakdown.Serializer::class)
@KeepGeneratedSerializer
class SubscriptionAmountWithBreakdown
private constructor(
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("gross_amount") @get:JvmName("grossAmount") val grossAmount: Money,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("total_item_amount")
    @get:JvmName("totalItemAmount")
    val totalItemAmount: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("fee_amount") @get:JvmName("feeAmount") val feeAmount: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("shipping_amount") @get:JvmName("shippingAmount") val shippingAmount: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("tax_amount") @get:JvmName("taxAmount") val taxAmount: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("net_amount") @get:JvmName("netAmount") val netAmount: Money? = null,
) : JsonSerializable {

    interface GrossAmountStage {
        fun grossAmount(grossAmount: Money): FinalStage
    }

    interface FinalStage {
        fun grossAmount(grossAmount: Money): FinalStage

        fun totalItemAmount(totalItemAmount: Money?): FinalStage

        fun feeAmount(feeAmount: Money?): FinalStage

        fun shippingAmount(shippingAmount: Money?): FinalStage

        fun taxAmount(taxAmount: Money?): FinalStage

        fun netAmount(netAmount: Money?): FinalStage

        fun build(): SubscriptionAmountWithBreakdown
    }

    private class Builder : GrossAmountStage, FinalStage {
        private var grossAmount: Money? = null
        private var totalItemAmount: Money? = null
        private var feeAmount: Money? = null
        private var shippingAmount: Money? = null
        private var taxAmount: Money? = null
        private var netAmount: Money? = null

        constructor()

        constructor(from: SubscriptionAmountWithBreakdown) {
            grossAmount = from.grossAmount
            totalItemAmount = from.totalItemAmount
            feeAmount = from.feeAmount
            shippingAmount = from.shippingAmount
            taxAmount = from.taxAmount
            netAmount = from.netAmount
        }

        override fun grossAmount(grossAmount: Money): Builder = apply {
            this.grossAmount = grossAmount
        }

        override fun totalItemAmount(totalItemAmount: Money?): Builder = apply {
            this.totalItemAmount = totalItemAmount
        }

        override fun feeAmount(feeAmount: Money?): Builder = apply { this.feeAmount = feeAmount }

        override fun shippingAmount(shippingAmount: Money?): Builder = apply {
            this.shippingAmount = shippingAmount
        }

        override fun taxAmount(taxAmount: Money?): Builder = apply { this.taxAmount = taxAmount }

        override fun netAmount(netAmount: Money?): Builder = apply { this.netAmount = netAmount }

        override fun build(): SubscriptionAmountWithBreakdown =
            SubscriptionAmountWithBreakdown(
                grossAmount = checkNotNull(grossAmount) { "grossAmount is required" },
                totalItemAmount = totalItemAmount,
                feeAmount = feeAmount,
                shippingAmount = shippingAmount,
                taxAmount = taxAmount,
                netAmount = netAmount,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SubscriptionAmountWithBreakdown &&
                grossAmount == other.grossAmount &&
                totalItemAmount == other.totalItemAmount &&
                feeAmount == other.feeAmount &&
                shippingAmount == other.shippingAmount &&
                taxAmount == other.taxAmount &&
                netAmount == other.netAmount)

    override fun hashCode(): Int =
        Objects.hash(grossAmount, totalItemAmount, feeAmount, shippingAmount, taxAmount, netAmount)

    override fun toString(): String =
        "SubscriptionAmountWithBreakdown{grossAmount=$grossAmount, totalItemAmount=$totalItemAmount, feeAmount=$feeAmount, shippingAmount=$shippingAmount, taxAmount=$taxAmount, netAmount=$netAmount}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SubscriptionAmountWithBreakdown>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): GrossAmountStage = Builder()
    }
}
