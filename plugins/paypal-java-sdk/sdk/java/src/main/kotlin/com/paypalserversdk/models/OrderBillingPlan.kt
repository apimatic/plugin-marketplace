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

/**
 * Metadata for merchant-managed recurring billing plans. Valid only during the saved payment method
 * token or billing agreement creation.
 */
@Serializable(with = OrderBillingPlan.Serializer::class)
@KeepGeneratedSerializer
class OrderBillingPlan
private constructor(
    /**
     * An array of billing cycles for trial billing and regular billing. A plan can have at most two
     * trial cycles and only one regular cycle.
     */
    @SerialName("billing_cycles")
    @get:JvmName("billingCycles")
    val billingCycles: List<BillingCycle>,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("setup_fee") @get:JvmName("setupFee") val setupFee: Money? = null,
    /** Name of the recurring plan. */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
) : JsonSerializable {

    interface BillingCyclesStage {
        fun billingCycles(billingCycles: List<BillingCycle>): FinalStage
    }

    interface FinalStage {
        fun billingCycles(billingCycles: List<BillingCycle>): FinalStage

        fun setupFee(setupFee: Money?): FinalStage

        fun name(name: String?): FinalStage

        fun build(): OrderBillingPlan
    }

    private class Builder : BillingCyclesStage, FinalStage {
        private var billingCycles: List<BillingCycle>? = null
        private var setupFee: Money? = null
        private var name: String? = null

        constructor()

        constructor(from: OrderBillingPlan) {
            billingCycles = from.billingCycles
            setupFee = from.setupFee
            name = from.name
        }

        override fun billingCycles(billingCycles: List<BillingCycle>): Builder = apply {
            this.billingCycles = billingCycles
        }

        override fun setupFee(setupFee: Money?): Builder = apply { this.setupFee = setupFee }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun build(): OrderBillingPlan =
            OrderBillingPlan(
                billingCycles =
                    Collections.unmodifiableList(
                        ArrayList(checkNotNull(billingCycles) { "billingCycles is required" })
                    ),
                setupFee = setupFee,
                name = name,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is OrderBillingPlan &&
                billingCycles == other.billingCycles &&
                setupFee == other.setupFee &&
                name == other.name)

    override fun hashCode(): Int = Objects.hash(billingCycles, setupFee, name)

    override fun toString(): String =
        "OrderBillingPlan{billingCycles=$billingCycles, setupFee=$setupFee, name=$name}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<OrderBillingPlan>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): BillingCyclesStage = Builder()
    }
}
