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

/**
 * The detailed breakdown of the capture activity. This is not available for transactions that are
 * in pending state.
 */
@Serializable(with = SellerReceivableBreakdown.Serializer::class)
@KeepGeneratedSerializer
class SellerReceivableBreakdown
private constructor(
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("gross_amount") @get:JvmName("grossAmount") val grossAmount: Money,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("paypal_fee") @get:JvmName("paypalFee") val paypalFee: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("paypal_fee_in_receivable_currency")
    @get:JvmName("paypalFeeInReceivableCurrency")
    val paypalFeeInReceivableCurrency: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("net_amount") @get:JvmName("netAmount") val netAmount: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("receivable_amount")
    @get:JvmName("receivableAmount")
    val receivableAmount: Money? = null,
    /**
     * The exchange rate that determines the amount to convert from one currency to another
     * currency.
     */
    @SerialName("exchange_rate")
    @get:JvmName("exchangeRate")
    val exchangeRate: ExchangeRate? = null,
    /**
     * An array of platform or partner fees, commissions, or brokerage fees that associated with the
     * captured payment.
     */
    @SerialName("platform_fees")
    @get:JvmName("platformFees")
    val platformFees: List<PlatformFee>? = null,
) : JsonSerializable {

    interface GrossAmountStage {
        fun grossAmount(grossAmount: Money): FinalStage
    }

    interface FinalStage {
        fun grossAmount(grossAmount: Money): FinalStage

        fun paypalFee(paypalFee: Money?): FinalStage

        fun paypalFeeInReceivableCurrency(paypalFeeInReceivableCurrency: Money?): FinalStage

        fun netAmount(netAmount: Money?): FinalStage

        fun receivableAmount(receivableAmount: Money?): FinalStage

        fun exchangeRate(exchangeRate: ExchangeRate?): FinalStage

        fun platformFees(platformFees: List<PlatformFee>?): FinalStage

        fun build(): SellerReceivableBreakdown
    }

    private class Builder : GrossAmountStage, FinalStage {
        private var grossAmount: Money? = null
        private var paypalFee: Money? = null
        private var paypalFeeInReceivableCurrency: Money? = null
        private var netAmount: Money? = null
        private var receivableAmount: Money? = null
        private var exchangeRate: ExchangeRate? = null
        private var platformFees: List<PlatformFee>? = null

        constructor()

        constructor(from: SellerReceivableBreakdown) {
            grossAmount = from.grossAmount
            paypalFee = from.paypalFee
            paypalFeeInReceivableCurrency = from.paypalFeeInReceivableCurrency
            netAmount = from.netAmount
            receivableAmount = from.receivableAmount
            exchangeRate = from.exchangeRate
            platformFees = from.platformFees
        }

        override fun grossAmount(grossAmount: Money): Builder = apply {
            this.grossAmount = grossAmount
        }

        override fun paypalFee(paypalFee: Money?): Builder = apply { this.paypalFee = paypalFee }

        override fun paypalFeeInReceivableCurrency(paypalFeeInReceivableCurrency: Money?): Builder =
            apply {
                this.paypalFeeInReceivableCurrency = paypalFeeInReceivableCurrency
            }

        override fun netAmount(netAmount: Money?): Builder = apply { this.netAmount = netAmount }

        override fun receivableAmount(receivableAmount: Money?): Builder = apply {
            this.receivableAmount = receivableAmount
        }

        override fun exchangeRate(exchangeRate: ExchangeRate?): Builder = apply {
            this.exchangeRate = exchangeRate
        }

        override fun platformFees(platformFees: List<PlatformFee>?): Builder = apply {
            this.platformFees = platformFees
        }

        override fun build(): SellerReceivableBreakdown =
            SellerReceivableBreakdown(
                grossAmount = checkNotNull(grossAmount) { "grossAmount is required" },
                paypalFee = paypalFee,
                paypalFeeInReceivableCurrency = paypalFeeInReceivableCurrency,
                netAmount = netAmount,
                receivableAmount = receivableAmount,
                exchangeRate = exchangeRate,
                platformFees =
                    platformFees?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SellerReceivableBreakdown &&
                grossAmount == other.grossAmount &&
                paypalFee == other.paypalFee &&
                paypalFeeInReceivableCurrency == other.paypalFeeInReceivableCurrency &&
                netAmount == other.netAmount &&
                receivableAmount == other.receivableAmount &&
                exchangeRate == other.exchangeRate &&
                platformFees == other.platformFees)

    override fun hashCode(): Int =
        Objects.hash(
            grossAmount,
            paypalFee,
            paypalFeeInReceivableCurrency,
            netAmount,
            receivableAmount,
            exchangeRate,
            platformFees,
        )

    override fun toString(): String =
        "SellerReceivableBreakdown{grossAmount=$grossAmount, paypalFee=$paypalFee, paypalFeeInReceivableCurrency=$paypalFeeInReceivableCurrency, netAmount=$netAmount, receivableAmount=$receivableAmount, exchangeRate=$exchangeRate, platformFees=$platformFees}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<SellerReceivableBreakdown>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): GrossAmountStage = Builder()
    }
}
