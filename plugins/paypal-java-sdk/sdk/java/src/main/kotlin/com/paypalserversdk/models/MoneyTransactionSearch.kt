package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The currency and amount for a financial transaction, such as a balance or payment due. */
@Serializable(with = MoneyTransactionSearch.Serializer::class)
@KeepGeneratedSerializer
class MoneyTransactionSearch
private constructor(
    /**
     * The [three-character ISO-4217 currency code](/docs/integration/direct/rest/currency-codes/)
     * that identifies the currency.
     */
    @SerialName("currency_code") @get:JvmName("currencyCode") val currencyCode: String,
    /**
     * The value, which might be: An integer for currencies like `JPY` that are not typically
     * fractional. A decimal fraction for currencies like `TND` that are subdivided into
     * thousandths. For the required number of decimal places for a currency code, see
     * [Currency Codes](/docs/integration/direct/rest/currency-codes/).
     */
    @SerialName("value") @get:JvmName("value") val value: String,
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

        fun build(): MoneyTransactionSearch
    }

    private class Builder : CurrencyCodeStage, ValueStage, FinalStage {
        private var currencyCode: String? = null
        private var value: String? = null

        constructor()

        constructor(from: MoneyTransactionSearch) {
            currencyCode = from.currencyCode
            value = from.value
        }

        override fun currencyCode(currencyCode: String): Builder = apply {
            this.currencyCode = currencyCode
        }

        override fun value(value: String): Builder = apply { this.value = value }

        override fun build(): MoneyTransactionSearch =
            MoneyTransactionSearch(
                currencyCode = checkNotNull(currencyCode) { "currencyCode is required" },
                value = checkNotNull(value) { "value is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is MoneyTransactionSearch &&
                currencyCode == other.currencyCode &&
                value == other.value)

    override fun hashCode(): Int = Objects.hash(currencyCode, value)

    override fun toString(): String =
        "MoneyTransactionSearch{currencyCode=$currencyCode, value=$value}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<MoneyTransactionSearch>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CurrencyCodeStage = Builder()
    }
}
