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
 * The total order amount with an optional breakdown that provides details, such as the total item
 * amount, total tax amount, shipping, handling, insurance, and discounts, if any. If you specify
 * `amount.breakdown`, the amount equals `item_total` plus `tax_total` plus `shipping` plus
 * `handling` plus `insurance` minus `shipping_discount` minus discount. The amount must be a
 * positive number. For listed of supported currencies and decimal precision, see the PayPal REST
 * APIs Currency Codes.
 */
@Serializable(with = AmountWithBreakdown.Serializer::class)
@KeepGeneratedSerializer
class AmountWithBreakdown
private constructor(
    /**
     * The [three-character ISO-4217 currency code](/api/rest/reference/currency-codes/) that
     * identifies the currency.
     */
    @SerialName("currency_code") @get:JvmName("currencyCode") val currencyCode: String,
    /**
     * The value, which might be: An integer for currencies like `JPY` that are not typically
     * fractional. A decimal fraction for currencies like `TND` that are subdivided into
     * thousandths. For the required number of decimal places for a currency code, see
     * [Currency Codes](/api/rest/reference/currency-codes/).
     */
    @SerialName("value") @get:JvmName("value") val value: String,
    /**
     * The breakdown of the amount. Breakdown provides details such as total item amount, total tax
     * amount, shipping, handling, insurance, and discounts, if any.
     */
    @SerialName("breakdown") @get:JvmName("breakdown") val breakdown: AmountBreakdown? = null,
) : JsonSerializable {

    interface CurrencyCodeStage {
        fun currencyCode(currencyCode: String): ValueStage
    }

    interface ValueStage {
        fun value(value: String): FinalStage
    }

    interface FinalStage {
        fun currencyCode(currencyCode: String): FinalStage

        fun value(value: String): FinalStage

        fun breakdown(breakdown: AmountBreakdown?): FinalStage

        fun build(): AmountWithBreakdown
    }

    private class Builder : CurrencyCodeStage, ValueStage, FinalStage {
        private var currencyCode: String? = null
        private var value: String? = null
        private var breakdown: AmountBreakdown? = null

        constructor()

        constructor(from: AmountWithBreakdown) {
            currencyCode = from.currencyCode
            value = from.value
            breakdown = from.breakdown
        }

        override fun currencyCode(currencyCode: String): Builder = apply {
            this.currencyCode = currencyCode
        }

        override fun value(value: String): Builder = apply { this.value = value }

        override fun breakdown(breakdown: AmountBreakdown?): Builder = apply {
            this.breakdown = breakdown
        }

        override fun build(): AmountWithBreakdown =
            AmountWithBreakdown(
                currencyCode = checkNotNull(currencyCode) { "currencyCode is required" },
                value = checkNotNull(value) { "value is required" },
                breakdown = breakdown,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is AmountWithBreakdown &&
                currencyCode == other.currencyCode &&
                value == other.value &&
                breakdown == other.breakdown)

    override fun hashCode(): Int = Objects.hash(currencyCode, value, breakdown)

    override fun toString(): String =
        "AmountWithBreakdown{currencyCode=$currencyCode, value=$value, breakdown=$breakdown}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<AmountWithBreakdown>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CurrencyCodeStage = Builder()
    }
}
