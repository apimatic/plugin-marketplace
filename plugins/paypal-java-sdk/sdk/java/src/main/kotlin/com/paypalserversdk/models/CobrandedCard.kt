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

/** Details about the merchant cobranded card used for order purchase. */
@Serializable(with = CobrandedCard.Serializer::class)
@KeepGeneratedSerializer
class CobrandedCard
private constructor(
    /** Array of labels for the cobranded card. */
    @SerialName("labels") @get:JvmName("labels") val labels: List<String>? = null,
    /**
     * The details for the merchant who receives the funds and fulfills the order. The merchant is
     * also known as the payee.
     */
    @SerialName("payee") @get:JvmName("payee") val payee: PayeeBase? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("amount") @get:JvmName("amount") val amount: Money? = null,
) : JsonSerializable {

    interface FinalStage {
        fun labels(labels: List<String>?): FinalStage

        fun payee(payee: PayeeBase?): FinalStage

        fun amount(amount: Money?): FinalStage

        fun build(): CobrandedCard
    }

    private class Builder : FinalStage {
        private var labels: List<String>? = null
        private var payee: PayeeBase? = null
        private var amount: Money? = null

        constructor()

        constructor(from: CobrandedCard) {
            labels = from.labels
            payee = from.payee
            amount = from.amount
        }

        override fun labels(labels: List<String>?): Builder = apply { this.labels = labels }

        override fun payee(payee: PayeeBase?): Builder = apply { this.payee = payee }

        override fun amount(amount: Money?): Builder = apply { this.amount = amount }

        override fun build(): CobrandedCard =
            CobrandedCard(
                labels = labels?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                payee = payee,
                amount = amount,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CobrandedCard &&
                labels == other.labels &&
                payee == other.payee &&
                amount == other.amount)

    override fun hashCode(): Int = Objects.hash(labels, payee, amount)

    override fun toString(): String = "CobrandedCard{labels=$labels, payee=$payee, amount=$amount}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<CobrandedCard>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
