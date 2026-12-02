package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The tax levied by a government on the purchase of goods or services. */
@Serializable(with = TaxAmount.Serializer::class)
@KeepGeneratedSerializer
class TaxAmount
private constructor(
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("tax_amount")
    @get:JvmName("taxAmount")
    val taxAmount: MoneyTransactionSearch? = null
) : JsonSerializable {

    interface FinalStage {
        fun taxAmount(taxAmount: MoneyTransactionSearch?): FinalStage

        fun build(): TaxAmount
    }

    private class Builder : FinalStage {
        private var taxAmount: MoneyTransactionSearch? = null

        constructor()

        constructor(from: TaxAmount) {
            taxAmount = from.taxAmount
        }

        override fun taxAmount(taxAmount: MoneyTransactionSearch?): Builder = apply {
            this.taxAmount = taxAmount
        }

        override fun build(): TaxAmount = TaxAmount(taxAmount = taxAmount)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is TaxAmount && taxAmount == other.taxAmount)

    override fun hashCode(): Int = Objects.hash(taxAmount)

    override fun toString(): String = "TaxAmount{taxAmount=$taxAmount}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<TaxAmount>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
