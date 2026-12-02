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

/** The merchant level Recurring Billing plan metadata for the Billing Agreement. */
@Serializable(with = Plan.Serializer::class)
@KeepGeneratedSerializer
class Plan
private constructor(
    /**
     * An array of billing cycles for trial billing and regular billing. A plan can have at most two
     * trial cycles and only one regular cycle.
     */
    @SerialName("billing_cycles")
    @get:JvmName("billingCycles")
    val billingCycles: List<BillingCycle>,
    /** The one-time charge info at the time of checkout. */
    @SerialName("one_time_charges")
    @get:JvmName("oneTimeCharges")
    val oneTimeCharges: OneTimeCharge,
    /** Name of the recurring plan. */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
) : JsonSerializable {

    interface BillingCyclesStage {
        fun billingCycles(billingCycles: List<BillingCycle>): OneTimeChargesStage
    }

    interface OneTimeChargesStage {
        fun oneTimeCharges(oneTimeCharges: OneTimeCharge): FinalStage
    }

    interface FinalStage {
        fun billingCycles(billingCycles: List<BillingCycle>): FinalStage

        fun oneTimeCharges(oneTimeCharges: OneTimeCharge): FinalStage

        fun name(name: String?): FinalStage

        fun build(): Plan
    }

    private class Builder : BillingCyclesStage, OneTimeChargesStage, FinalStage {
        private var billingCycles: List<BillingCycle>? = null
        private var oneTimeCharges: OneTimeCharge? = null
        private var name: String? = null

        constructor()

        constructor(from: Plan) {
            billingCycles = from.billingCycles
            oneTimeCharges = from.oneTimeCharges
            name = from.name
        }

        override fun billingCycles(billingCycles: List<BillingCycle>): Builder = apply {
            this.billingCycles = billingCycles
        }

        override fun oneTimeCharges(oneTimeCharges: OneTimeCharge): Builder = apply {
            this.oneTimeCharges = oneTimeCharges
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun build(): Plan =
            Plan(
                billingCycles =
                    Collections.unmodifiableList(
                        ArrayList(checkNotNull(billingCycles) { "billingCycles is required" })
                    ),
                oneTimeCharges = checkNotNull(oneTimeCharges) { "oneTimeCharges is required" },
                name = name,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is Plan &&
                billingCycles == other.billingCycles &&
                oneTimeCharges == other.oneTimeCharges &&
                name == other.name)

    override fun hashCode(): Int = Objects.hash(billingCycles, oneTimeCharges, name)

    override fun toString(): String =
        "Plan{billingCycles=$billingCycles, oneTimeCharges=$oneTimeCharges, name=$name}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<Plan>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): BillingCyclesStage = Builder()
    }
}
