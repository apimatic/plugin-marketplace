package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.TenureType
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The billing cycle details. */
@Serializable(with = SubscriptionBillingCycle.Serializer::class)
@KeepGeneratedSerializer
class SubscriptionBillingCycle
private constructor(
    /** The pricing scheme details. */
    @SerialName("pricing_scheme")
    @get:JvmName("pricingScheme")
    val pricingScheme: SubscriptionPricingScheme? = null,
    /** The frequency of the billing cycle. */
    @SerialName("frequency") @get:JvmName("frequency") val frequency: Frequency,
    /**
     * The tenure type of the billing cycle. In case of a plan having trial cycle, only 2 trial
     * cycles are allowed per plan.
     */
    @SerialName("tenure_type") @get:JvmName("tenureType") val tenureType: TenureType,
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
    @SerialName("total_cycles") @EncodeDefault @get:JvmName("totalCycles") val totalCycles: Int = 1,
) : JsonSerializable {

    interface FrequencyStage {
        fun frequency(frequency: Frequency): TenureTypeStage
    }

    interface TenureTypeStage {
        fun tenureType(tenureType: TenureType): SequenceStage
    }

    interface SequenceStage {
        fun sequence(sequence: Int): FinalStage
    }

    interface FinalStage {
        fun pricingScheme(pricingScheme: SubscriptionPricingScheme?): FinalStage

        fun frequency(frequency: Frequency): FinalStage

        fun tenureType(tenureType: TenureType): FinalStage

        fun sequence(sequence: Int): FinalStage

        fun totalCycles(totalCycles: Int): FinalStage

        fun build(): SubscriptionBillingCycle
    }

    private class Builder : FrequencyStage, TenureTypeStage, SequenceStage, FinalStage {
        private var pricingScheme: SubscriptionPricingScheme? = null
        private var frequency: Frequency? = null
        private var tenureType: TenureType? = null
        private var sequence: Int? = null
        private var totalCycles: Int = 1

        constructor()

        constructor(from: SubscriptionBillingCycle) {
            pricingScheme = from.pricingScheme
            frequency = from.frequency
            tenureType = from.tenureType
            sequence = from.sequence
            totalCycles = from.totalCycles
        }

        override fun pricingScheme(pricingScheme: SubscriptionPricingScheme?): Builder = apply {
            this.pricingScheme = pricingScheme
        }

        override fun frequency(frequency: Frequency): Builder = apply { this.frequency = frequency }

        override fun tenureType(tenureType: TenureType): Builder = apply {
            this.tenureType = tenureType
        }

        override fun sequence(sequence: Int): Builder = apply { this.sequence = sequence }

        override fun totalCycles(totalCycles: Int): Builder = apply {
            this.totalCycles = totalCycles
        }

        override fun build(): SubscriptionBillingCycle =
            SubscriptionBillingCycle(
                pricingScheme = pricingScheme,
                frequency = checkNotNull(frequency) { "frequency is required" },
                tenureType = checkNotNull(tenureType) { "tenureType is required" },
                sequence = checkNotNull(sequence) { "sequence is required" },
                totalCycles = totalCycles,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SubscriptionBillingCycle &&
                pricingScheme == other.pricingScheme &&
                frequency == other.frequency &&
                tenureType == other.tenureType &&
                sequence == other.sequence &&
                totalCycles == other.totalCycles)

    override fun hashCode(): Int =
        Objects.hash(pricingScheme, frequency, tenureType, sequence, totalCycles)

    override fun toString(): String =
        "SubscriptionBillingCycle{pricingScheme=$pricingScheme, frequency=$frequency, tenureType=$tenureType, sequence=$sequence, totalCycles=$totalCycles}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SubscriptionBillingCycle>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FrequencyStage = Builder()
    }
}
