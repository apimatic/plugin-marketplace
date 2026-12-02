package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The pricing tier details. */
@Serializable(with = PricingTier.Serializer::class)
@KeepGeneratedSerializer
class PricingTier
private constructor(
    /** The starting quantity for the tier. */
    @SerialName("starting_quantity") @get:JvmName("startingQuantity") val startingQuantity: String,
    /** The ending quantity for the tier. Optional for the last tier. */
    @SerialName("ending_quantity")
    @get:JvmName("endingQuantity")
    val endingQuantity: String? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("amount") @get:JvmName("amount") val amount: Money,
) : JsonSerializable {

    interface StartingQuantityStage {
        fun startingQuantity(startingQuantity: String): AmountStage
    }

    interface AmountStage {
        fun amount(amount: Money): FinalStage
    }

    interface FinalStage {
        fun startingQuantity(startingQuantity: String): FinalStage

        fun endingQuantity(endingQuantity: String?): FinalStage

        fun amount(amount: Money): FinalStage

        fun build(): PricingTier
    }

    private class Builder : StartingQuantityStage, AmountStage, FinalStage {
        private var startingQuantity: String? = null
        private var endingQuantity: String? = null
        private var amount: Money? = null

        constructor()

        constructor(from: PricingTier) {
            startingQuantity = from.startingQuantity
            endingQuantity = from.endingQuantity
            amount = from.amount
        }

        override fun startingQuantity(startingQuantity: String): Builder = apply {
            this.startingQuantity = startingQuantity
        }

        override fun endingQuantity(endingQuantity: String?): Builder = apply {
            this.endingQuantity = endingQuantity
        }

        override fun amount(amount: Money): Builder = apply { this.amount = amount }

        override fun build(): PricingTier =
            PricingTier(
                startingQuantity =
                    checkNotNull(startingQuantity) { "startingQuantity is required" },
                endingQuantity = endingQuantity,
                amount = checkNotNull(amount) { "amount is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PricingTier &&
                startingQuantity == other.startingQuantity &&
                endingQuantity == other.endingQuantity &&
                amount == other.amount)

    override fun hashCode(): Int = Objects.hash(startingQuantity, endingQuantity, amount)

    override fun toString(): String =
        "PricingTier{startingQuantity=$startingQuantity, endingQuantity=$endingQuantity, amount=$amount}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PricingTier>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): StartingQuantityStage = Builder()
    }
}
