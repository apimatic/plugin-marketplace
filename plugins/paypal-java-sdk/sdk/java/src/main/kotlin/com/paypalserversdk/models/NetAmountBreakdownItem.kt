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
 * The net amount. Returned when the currency of the refund is different from the currency of the
 * PayPal account where the merchant holds their funds.
 */
@Serializable(with = NetAmountBreakdownItem.Serializer::class)
@KeepGeneratedSerializer
class NetAmountBreakdownItem
private constructor(
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("payable_amount") @get:JvmName("payableAmount") val payableAmount: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("converted_amount")
    @get:JvmName("convertedAmount")
    val convertedAmount: Money? = null,
    /**
     * The exchange rate that determines the amount to convert from one currency to another
     * currency.
     */
    @SerialName("exchange_rate")
    @get:JvmName("exchangeRate")
    val exchangeRate: ExchangeRate? = null,
) : JsonSerializable {

    interface FinalStage {
        fun payableAmount(payableAmount: Money?): FinalStage

        fun convertedAmount(convertedAmount: Money?): FinalStage

        fun exchangeRate(exchangeRate: ExchangeRate?): FinalStage

        fun build(): NetAmountBreakdownItem
    }

    private class Builder : FinalStage {
        private var payableAmount: Money? = null
        private var convertedAmount: Money? = null
        private var exchangeRate: ExchangeRate? = null

        constructor()

        constructor(from: NetAmountBreakdownItem) {
            payableAmount = from.payableAmount
            convertedAmount = from.convertedAmount
            exchangeRate = from.exchangeRate
        }

        override fun payableAmount(payableAmount: Money?): Builder = apply {
            this.payableAmount = payableAmount
        }

        override fun convertedAmount(convertedAmount: Money?): Builder = apply {
            this.convertedAmount = convertedAmount
        }

        override fun exchangeRate(exchangeRate: ExchangeRate?): Builder = apply {
            this.exchangeRate = exchangeRate
        }

        override fun build(): NetAmountBreakdownItem =
            NetAmountBreakdownItem(
                payableAmount = payableAmount,
                convertedAmount = convertedAmount,
                exchangeRate = exchangeRate,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is NetAmountBreakdownItem &&
                payableAmount == other.payableAmount &&
                convertedAmount == other.convertedAmount &&
                exchangeRate == other.exchangeRate)

    override fun hashCode(): Int = Objects.hash(payableAmount, convertedAmount, exchangeRate)

    override fun toString(): String =
        "NetAmountBreakdownItem{payableAmount=$payableAmount, convertedAmount=$convertedAmount, exchangeRate=$exchangeRate}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<NetAmountBreakdownItem>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
