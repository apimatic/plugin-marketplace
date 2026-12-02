package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.TenureTypeCycleExecution
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The regular and trial execution details for a billing cycle. */
@Serializable(with = CycleExecution.Serializer::class)
@KeepGeneratedSerializer
class CycleExecution
private constructor(
    /** The type of the billing cycle. */
    @SerialName("tenure_type") @get:JvmName("tenureType") val tenureType: TenureTypeCycleExecution,
    /** The order in which to run this cycle among other billing cycles. */
    @SerialName("sequence") @get:JvmName("sequence") val sequence: Int,
    /** The number of billing cycles that have completed. */
    @SerialName("cycles_completed") @get:JvmName("cyclesCompleted") val cyclesCompleted: Int,
    /**
     * For a finite billing cycle, cycles_remaining is the number of remaining cycles. For an
     * infinite billing cycle, cycles_remaining is set as 0.
     */
    @SerialName("cycles_remaining")
    @get:JvmName("cyclesRemaining")
    val cyclesRemaining: Int? = null,
    /** The active pricing scheme version for the billing cycle. */
    @SerialName("current_pricing_scheme_version")
    @get:JvmName("currentPricingSchemeVersion")
    val currentPricingSchemeVersion: Int? = null,
    /**
     * The number of times this billing cycle gets executed. Trial billing cycles can only be
     * executed a finite number of times (value between 1 and 999 for total_cycles). Regular billing
     * cycles can be executed infinite times (value of 0 for total_cycles) or a finite number of
     * times (value between 1 and 999 for total_cycles).
     */
    @SerialName("total_cycles") @get:JvmName("totalCycles") val totalCycles: Int? = null,
) : JsonSerializable {

    interface TenureTypeStage {
        fun tenureType(tenureType: TenureTypeCycleExecution): SequenceStage
    }

    interface SequenceStage {
        fun sequence(sequence: Int): CyclesCompletedStage
    }

    interface CyclesCompletedStage {
        fun cyclesCompleted(cyclesCompleted: Int): FinalStage
    }

    interface FinalStage {
        fun tenureType(tenureType: TenureTypeCycleExecution): FinalStage

        fun sequence(sequence: Int): FinalStage

        fun cyclesCompleted(cyclesCompleted: Int): FinalStage

        fun cyclesRemaining(cyclesRemaining: Int?): FinalStage

        fun currentPricingSchemeVersion(currentPricingSchemeVersion: Int?): FinalStage

        fun totalCycles(totalCycles: Int?): FinalStage

        fun build(): CycleExecution
    }

    private class Builder : TenureTypeStage, SequenceStage, CyclesCompletedStage, FinalStage {
        private var tenureType: TenureTypeCycleExecution? = null
        private var sequence: Int? = null
        private var cyclesCompleted: Int? = null
        private var cyclesRemaining: Int? = null
        private var currentPricingSchemeVersion: Int? = null
        private var totalCycles: Int? = null

        constructor()

        constructor(from: CycleExecution) {
            tenureType = from.tenureType
            sequence = from.sequence
            cyclesCompleted = from.cyclesCompleted
            cyclesRemaining = from.cyclesRemaining
            currentPricingSchemeVersion = from.currentPricingSchemeVersion
            totalCycles = from.totalCycles
        }

        override fun tenureType(tenureType: TenureTypeCycleExecution): Builder = apply {
            this.tenureType = tenureType
        }

        override fun sequence(sequence: Int): Builder = apply { this.sequence = sequence }

        override fun cyclesCompleted(cyclesCompleted: Int): Builder = apply {
            this.cyclesCompleted = cyclesCompleted
        }

        override fun cyclesRemaining(cyclesRemaining: Int?): Builder = apply {
            this.cyclesRemaining = cyclesRemaining
        }

        override fun currentPricingSchemeVersion(currentPricingSchemeVersion: Int?): Builder =
            apply {
                this.currentPricingSchemeVersion = currentPricingSchemeVersion
            }

        override fun totalCycles(totalCycles: Int?): Builder = apply {
            this.totalCycles = totalCycles
        }

        override fun build(): CycleExecution =
            CycleExecution(
                tenureType = checkNotNull(tenureType) { "tenureType is required" },
                sequence = checkNotNull(sequence) { "sequence is required" },
                cyclesCompleted = checkNotNull(cyclesCompleted) { "cyclesCompleted is required" },
                cyclesRemaining = cyclesRemaining,
                currentPricingSchemeVersion = currentPricingSchemeVersion,
                totalCycles = totalCycles,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CycleExecution &&
                tenureType == other.tenureType &&
                sequence == other.sequence &&
                cyclesCompleted == other.cyclesCompleted &&
                cyclesRemaining == other.cyclesRemaining &&
                currentPricingSchemeVersion == other.currentPricingSchemeVersion &&
                totalCycles == other.totalCycles)

    override fun hashCode(): Int =
        Objects.hash(
            tenureType,
            sequence,
            cyclesCompleted,
            cyclesRemaining,
            currentPricingSchemeVersion,
            totalCycles,
        )

    override fun toString(): String =
        "CycleExecution{tenureType=$tenureType, sequence=$sequence, cyclesCompleted=$cyclesCompleted, cyclesRemaining=$cyclesRemaining, currentPricingSchemeVersion=$currentPricingSchemeVersion, totalCycles=$totalCycles}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CycleExecution>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): TenureTypeStage = Builder()
    }
}
