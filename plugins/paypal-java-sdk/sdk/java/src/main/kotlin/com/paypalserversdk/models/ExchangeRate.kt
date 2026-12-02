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
 * The exchange rate that determines the amount to convert from one currency to another currency.
 */
@Serializable(with = ExchangeRate.Serializer::class)
@KeepGeneratedSerializer
class ExchangeRate
private constructor(
    /**
     * The [three-character ISO-4217 currency code](/api/rest/reference/currency-codes/) that
     * identifies the currency.
     */
    @SerialName("source_currency")
    @get:JvmName("sourceCurrency")
    val sourceCurrency: String? = null,
    /**
     * The [three-character ISO-4217 currency code](/api/rest/reference/currency-codes/) that
     * identifies the currency.
     */
    @SerialName("target_currency")
    @get:JvmName("targetCurrency")
    val targetCurrency: String? = null,
    /**
     * The target currency amount. Equivalent to one unit of the source currency. Formatted as
     * integer or decimal value with one to 15 digits to the right of the decimal point.
     */
    @SerialName("value") @get:JvmName("value") val value: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun sourceCurrency(sourceCurrency: String?): FinalStage

        fun targetCurrency(targetCurrency: String?): FinalStage

        fun value(value: String?): FinalStage

        fun build(): ExchangeRate
    }

    private class Builder : FinalStage {
        private var sourceCurrency: String? = null
        private var targetCurrency: String? = null
        private var value: String? = null

        constructor()

        constructor(from: ExchangeRate) {
            sourceCurrency = from.sourceCurrency
            targetCurrency = from.targetCurrency
            value = from.value
        }

        override fun sourceCurrency(sourceCurrency: String?): Builder = apply {
            this.sourceCurrency = sourceCurrency
        }

        override fun targetCurrency(targetCurrency: String?): Builder = apply {
            this.targetCurrency = targetCurrency
        }

        override fun value(value: String?): Builder = apply { this.value = value }

        override fun build(): ExchangeRate =
            ExchangeRate(
                sourceCurrency = sourceCurrency,
                targetCurrency = targetCurrency,
                value = value,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExchangeRate &&
                sourceCurrency == other.sourceCurrency &&
                targetCurrency == other.targetCurrency &&
                value == other.value)

    override fun hashCode(): Int = Objects.hash(sourceCurrency, targetCurrency, value)

    override fun toString(): String =
        "ExchangeRate{sourceCurrency=$sourceCurrency, targetCurrency=$targetCurrency, value=$value}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ExchangeRate>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
