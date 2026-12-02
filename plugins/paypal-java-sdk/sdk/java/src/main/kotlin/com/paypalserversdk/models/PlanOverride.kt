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
 * An inline plan object to customise the subscription. You can override plan level default
 * attributes by providing customised values for the subscription in this object.
 */
@Serializable(with = PlanOverride.Serializer::class)
@KeepGeneratedSerializer
class PlanOverride
private constructor(
    /**
     * An array of billing cycles for trial billing and regular billing. The subscription billing
     * cycle definition has to adhere to the plan billing cycle definition.
     */
    @SerialName("billing_cycles")
    @get:JvmName("billingCycles")
    val billingCycles: List<BillingCycleOverride>? = null,
    /** The payment preferences to override at subscription level. */
    @SerialName("payment_preferences")
    @get:JvmName("paymentPreferences")
    val paymentPreferences: PaymentPreferencesOverride? = null,
    /** The tax details. */
    @SerialName("taxes") @get:JvmName("taxes") val taxes: TaxesOverride? = null,
) : JsonSerializable {

    interface FinalStage {
        fun billingCycles(billingCycles: List<BillingCycleOverride>?): FinalStage

        fun paymentPreferences(paymentPreferences: PaymentPreferencesOverride?): FinalStage

        fun taxes(taxes: TaxesOverride?): FinalStage

        fun build(): PlanOverride
    }

    private class Builder : FinalStage {
        private var billingCycles: List<BillingCycleOverride>? = null
        private var paymentPreferences: PaymentPreferencesOverride? = null
        private var taxes: TaxesOverride? = null

        constructor()

        constructor(from: PlanOverride) {
            billingCycles = from.billingCycles
            paymentPreferences = from.paymentPreferences
            taxes = from.taxes
        }

        override fun billingCycles(billingCycles: List<BillingCycleOverride>?): Builder = apply {
            this.billingCycles = billingCycles
        }

        override fun paymentPreferences(paymentPreferences: PaymentPreferencesOverride?): Builder =
            apply {
                this.paymentPreferences = paymentPreferences
            }

        override fun taxes(taxes: TaxesOverride?): Builder = apply { this.taxes = taxes }

        override fun build(): PlanOverride =
            PlanOverride(
                billingCycles =
                    billingCycles?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                paymentPreferences = paymentPreferences,
                taxes = taxes,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PlanOverride &&
                billingCycles == other.billingCycles &&
                paymentPreferences == other.paymentPreferences &&
                taxes == other.taxes)

    override fun hashCode(): Int = Objects.hash(billingCycles, paymentPreferences, taxes)

    override fun toString(): String =
        "PlanOverride{billingCycles=$billingCycles, paymentPreferences=$paymentPreferences, taxes=$taxes}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<PlanOverride>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
