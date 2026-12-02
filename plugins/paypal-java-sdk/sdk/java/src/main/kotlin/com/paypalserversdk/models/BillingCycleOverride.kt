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
 * The billing cycle details to override at subscription level. The subscription billing cycle
 * definition has to adhere to the plan billing cycle definition.
 */
@Serializable(with = BillingCycleOverride.Serializer::class)
@KeepGeneratedSerializer
class BillingCycleOverride
private constructor(
    /** The pricing scheme details. */
    @SerialName("pricing_scheme")
    @get:JvmName("pricingScheme")
    val pricingScheme: SubscriptionPricingScheme? = null,
    /**
     * The order in which this cycle is to run among other billing cycles. For example, a trial
     * billing cycle has a `sequence` of `1` while a regular billing cycle has a `sequence` of `2`,
     * so that trial cycle runs before the regular cycle.
     */
    @SerialName("sequence") @get:JvmName("sequence") val sequence: Int,
    /**
     * The number of times this billing cycle gets executed. Trial billing cycles can only be
     * executed a finite number of times (value between 1 and 999 for total_cycles). Regular billing
     * cycles can be executed infinite times (value of 0 for total_cycles) or a finite number of
     * times (value between 1 and 999 for total_cycles).
     */
    @SerialName("total_cycles") @get:JvmName("totalCycles") val totalCycles: Int? = null,
) : JsonSerializable {

    interface SequenceStage {
        fun sequence(sequence: Int): FinalStage
    }

    interface FinalStage {
        fun pricingScheme(pricingScheme: SubscriptionPricingScheme?): FinalStage

        fun sequence(sequence: Int): FinalStage

        fun totalCycles(totalCycles: Int?): FinalStage

        fun build(): BillingCycleOverride
    }

    private class Builder : SequenceStage, FinalStage {
        private var pricingScheme: SubscriptionPricingScheme? = null
        private var sequence: Int? = null
        private var totalCycles: Int? = null

        constructor()

        constructor(from: BillingCycleOverride) {
            pricingScheme = from.pricingScheme
            sequence = from.sequence
            totalCycles = from.totalCycles
        }

        override fun pricingScheme(pricingScheme: SubscriptionPricingScheme?): Builder = apply {
            this.pricingScheme = pricingScheme
        }

        override fun sequence(sequence: Int): Builder = apply { this.sequence = sequence }

        override fun totalCycles(totalCycles: Int?): Builder = apply {
            this.totalCycles = totalCycles
        }

        override fun build(): BillingCycleOverride =
            BillingCycleOverride(
                pricingScheme = pricingScheme,
                sequence = checkNotNull(sequence) { "sequence is required" },
                totalCycles = totalCycles,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BillingCycleOverride &&
                pricingScheme == other.pricingScheme &&
                sequence == other.sequence &&
                totalCycles == other.totalCycles)

    override fun hashCode(): Int = Objects.hash(pricingScheme, sequence, totalCycles)

    override fun toString(): String =
        "BillingCycleOverride{pricingScheme=$pricingScheme, sequence=$sequence, totalCycles=$totalCycles}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<BillingCycleOverride>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): SequenceStage = Builder()
    }
}
