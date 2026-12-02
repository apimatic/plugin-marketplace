package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The breakdown of the refund. */
@Serializable(with = SellerPayableBreakdown.Serializer::class)
@KeepGeneratedSerializer
class SellerPayableBreakdown
private constructor(
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("gross_amount") @get:JvmName("grossAmount") val grossAmount: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("paypal_fee") @get:JvmName("paypalFee") val paypalFee: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("paypal_fee_in_receivable_currency")
    @get:JvmName("paypalFeeInReceivableCurrency")
    val paypalFeeInReceivableCurrency: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("net_amount") @get:JvmName("netAmount") val netAmount: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("net_amount_in_receivable_currency")
    @get:JvmName("netAmountInReceivableCurrency")
    val netAmountInReceivableCurrency: Money? = null,
    /** An array of platform or partner fees, commissions, or brokerage fees for the refund. */
    @SerialName("platform_fees")
    @get:JvmName("platformFees")
    val platformFees: List<PlatformFee>? = null,
    /**
     * An array of breakdown values for the net amount. Returned when the currency of the refund is
     * different from the currency of the PayPal account where the payee holds their funds.
     */
    @SerialName("net_amount_breakdown")
    @get:JvmName("netAmountBreakdown")
    val netAmountBreakdown: List<NetAmountBreakdownItem>? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("total_refunded_amount")
    @get:JvmName("totalRefundedAmount")
    val totalRefundedAmount: Money? = null,
) : JsonSerializable {

    interface FinalStage {
        fun grossAmount(grossAmount: Money?): FinalStage

        fun paypalFee(paypalFee: Money?): FinalStage

        fun paypalFeeInReceivableCurrency(paypalFeeInReceivableCurrency: Money?): FinalStage

        fun netAmount(netAmount: Money?): FinalStage

        fun netAmountInReceivableCurrency(netAmountInReceivableCurrency: Money?): FinalStage

        fun platformFees(platformFees: List<PlatformFee>?): FinalStage

        fun netAmountBreakdown(netAmountBreakdown: List<NetAmountBreakdownItem>?): FinalStage

        fun totalRefundedAmount(totalRefundedAmount: Money?): FinalStage

        fun build(): SellerPayableBreakdown
    }

    private class Builder : FinalStage {
        private var grossAmount: Money? = null
        private var paypalFee: Money? = null
        private var paypalFeeInReceivableCurrency: Money? = null
        private var netAmount: Money? = null
        private var netAmountInReceivableCurrency: Money? = null
        private var platformFees: List<PlatformFee>? = null
        private var netAmountBreakdown: List<NetAmountBreakdownItem>? = null
        private var totalRefundedAmount: Money? = null

        constructor()

        constructor(from: SellerPayableBreakdown) {
            grossAmount = from.grossAmount
            paypalFee = from.paypalFee
            paypalFeeInReceivableCurrency = from.paypalFeeInReceivableCurrency
            netAmount = from.netAmount
            netAmountInReceivableCurrency = from.netAmountInReceivableCurrency
            platformFees = from.platformFees
            netAmountBreakdown = from.netAmountBreakdown
            totalRefundedAmount = from.totalRefundedAmount
        }

        override fun grossAmount(grossAmount: Money?): Builder = apply {
            this.grossAmount = grossAmount
        }

        override fun paypalFee(paypalFee: Money?): Builder = apply { this.paypalFee = paypalFee }

        override fun paypalFeeInReceivableCurrency(paypalFeeInReceivableCurrency: Money?): Builder =
            apply {
                this.paypalFeeInReceivableCurrency = paypalFeeInReceivableCurrency
            }

        override fun netAmount(netAmount: Money?): Builder = apply { this.netAmount = netAmount }

        override fun netAmountInReceivableCurrency(netAmountInReceivableCurrency: Money?): Builder =
            apply {
                this.netAmountInReceivableCurrency = netAmountInReceivableCurrency
            }

        override fun platformFees(platformFees: List<PlatformFee>?): Builder = apply {
            this.platformFees = platformFees
        }

        override fun netAmountBreakdown(
            netAmountBreakdown: List<NetAmountBreakdownItem>?
        ): Builder = apply { this.netAmountBreakdown = netAmountBreakdown }

        override fun totalRefundedAmount(totalRefundedAmount: Money?): Builder = apply {
            this.totalRefundedAmount = totalRefundedAmount
        }

        override fun build(): SellerPayableBreakdown =
            SellerPayableBreakdown(
                grossAmount = grossAmount,
                paypalFee = paypalFee,
                paypalFeeInReceivableCurrency = paypalFeeInReceivableCurrency,
                netAmount = netAmount,
                netAmountInReceivableCurrency = netAmountInReceivableCurrency,
                platformFees =
                    platformFees?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                netAmountBreakdown =
                    netAmountBreakdown?.let { items ->
                        Collections.unmodifiableList(ArrayList(items))
                    },
                totalRefundedAmount = totalRefundedAmount,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SellerPayableBreakdown &&
                grossAmount == other.grossAmount &&
                paypalFee == other.paypalFee &&
                paypalFeeInReceivableCurrency == other.paypalFeeInReceivableCurrency &&
                netAmount == other.netAmount &&
                netAmountInReceivableCurrency == other.netAmountInReceivableCurrency &&
                platformFees == other.platformFees &&
                netAmountBreakdown == other.netAmountBreakdown &&
                totalRefundedAmount == other.totalRefundedAmount)

    override fun hashCode(): Int =
        Objects.hash(
            grossAmount,
            paypalFee,
            paypalFeeInReceivableCurrency,
            netAmount,
            netAmountInReceivableCurrency,
            platformFees,
            netAmountBreakdown,
            totalRefundedAmount,
        )

    override fun toString(): String =
        "SellerPayableBreakdown{grossAmount=$grossAmount, paypalFee=$paypalFee, paypalFeeInReceivableCurrency=$paypalFeeInReceivableCurrency, netAmount=$netAmount, netAmountInReceivableCurrency=$netAmountInReceivableCurrency, platformFees=$platformFees, netAmountBreakdown=$netAmountBreakdown, totalRefundedAmount=$totalRefundedAmount}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<SellerPayableBreakdown>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
