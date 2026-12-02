package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The Balance information. */
@Serializable(with = BalanceInformation.Serializer::class)
@KeepGeneratedSerializer
class BalanceInformation
private constructor(
    /**
     * The [three-character ISO-4217 currency code](/docs/integration/direct/rest/currency-codes/)
     * that identifies the currency.
     */
    @SerialName("currency") @get:JvmName("currency") val currency: String,
    /** Optional field representing if the currency is primary currency or not. */
    @SerialName("primary") @get:JvmName("primary") val primary: Boolean? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("total_balance")
    @get:JvmName("totalBalance")
    val totalBalance: MoneyTransactionSearch,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("available_balance")
    @get:JvmName("availableBalance")
    val availableBalance: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("withheld_balance")
    @get:JvmName("withheldBalance")
    val withheldBalance: MoneyTransactionSearch? = null,
) : JsonSerializable {

    interface CurrencyStage {
        fun currency(currency: String): TotalBalanceStage
    }

    interface TotalBalanceStage {
        fun totalBalance(totalBalance: MoneyTransactionSearch): FinalStage
    }

    interface FinalStage {
        fun currency(currency: String): FinalStage

        fun primary(primary: Boolean?): FinalStage

        fun totalBalance(totalBalance: MoneyTransactionSearch): FinalStage

        fun availableBalance(availableBalance: MoneyTransactionSearch?): FinalStage

        fun withheldBalance(withheldBalance: MoneyTransactionSearch?): FinalStage

        fun build(): BalanceInformation
    }

    private class Builder : CurrencyStage, TotalBalanceStage, FinalStage {
        private var currency: String? = null
        private var primary: Boolean? = null
        private var totalBalance: MoneyTransactionSearch? = null
        private var availableBalance: MoneyTransactionSearch? = null
        private var withheldBalance: MoneyTransactionSearch? = null

        constructor()

        constructor(from: BalanceInformation) {
            currency = from.currency
            primary = from.primary
            totalBalance = from.totalBalance
            availableBalance = from.availableBalance
            withheldBalance = from.withheldBalance
        }

        override fun currency(currency: String): Builder = apply { this.currency = currency }

        override fun primary(primary: Boolean?): Builder = apply { this.primary = primary }

        override fun totalBalance(totalBalance: MoneyTransactionSearch): Builder = apply {
            this.totalBalance = totalBalance
        }

        override fun availableBalance(availableBalance: MoneyTransactionSearch?): Builder = apply {
            this.availableBalance = availableBalance
        }

        override fun withheldBalance(withheldBalance: MoneyTransactionSearch?): Builder = apply {
            this.withheldBalance = withheldBalance
        }

        override fun build(): BalanceInformation =
            BalanceInformation(
                currency = checkNotNull(currency) { "currency is required" },
                primary = primary,
                totalBalance = checkNotNull(totalBalance) { "totalBalance is required" },
                availableBalance = availableBalance,
                withheldBalance = withheldBalance,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BalanceInformation &&
                currency == other.currency &&
                primary == other.primary &&
                totalBalance == other.totalBalance &&
                availableBalance == other.availableBalance &&
                withheldBalance == other.withheldBalance)

    override fun hashCode(): Int =
        Objects.hash(currency, primary, totalBalance, availableBalance, withheldBalance)

    override fun toString(): String =
        "BalanceInformation{currency=$currency, primary=$primary, totalBalance=$totalBalance, availableBalance=$availableBalance, withheldBalance=$withheldBalance}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<BalanceInformation>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CurrencyStage = Builder()
    }
}
