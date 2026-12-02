package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The update pricing scheme request details. */
@Serializable(with = UpdatePricingScheme.Serializer::class)
@KeepGeneratedSerializer
class UpdatePricingScheme
private constructor(
    /** The billing cycle sequence. */
    @SerialName("billing_cycle_sequence")
    @get:JvmName("billingCycleSequence")
    val billingCycleSequence: Int,
    /** The pricing scheme details. */
    @SerialName("pricing_scheme")
    @get:JvmName("pricingScheme")
    val pricingScheme: SubscriptionPricingScheme,
) : JsonSerializable {

    interface BillingCycleSequenceStage {
        fun billingCycleSequence(billingCycleSequence: Int): PricingSchemeStage
    }

    interface PricingSchemeStage {
        fun pricingScheme(pricingScheme: SubscriptionPricingScheme): FinalStage
    }

    interface FinalStage {
        fun billingCycleSequence(billingCycleSequence: Int): FinalStage

        fun pricingScheme(pricingScheme: SubscriptionPricingScheme): FinalStage

        fun build(): UpdatePricingScheme
    }

    private class Builder : BillingCycleSequenceStage, PricingSchemeStage, FinalStage {
        private var billingCycleSequence: Int? = null
        private var pricingScheme: SubscriptionPricingScheme? = null

        constructor()

        constructor(from: UpdatePricingScheme) {
            billingCycleSequence = from.billingCycleSequence
            pricingScheme = from.pricingScheme
        }

        override fun billingCycleSequence(billingCycleSequence: Int): Builder = apply {
            this.billingCycleSequence = billingCycleSequence
        }

        override fun pricingScheme(pricingScheme: SubscriptionPricingScheme): Builder = apply {
            this.pricingScheme = pricingScheme
        }

        override fun build(): UpdatePricingScheme =
            UpdatePricingScheme(
                billingCycleSequence =
                    checkNotNull(billingCycleSequence) { "billingCycleSequence is required" },
                pricingScheme = checkNotNull(pricingScheme) { "pricingScheme is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is UpdatePricingScheme &&
                billingCycleSequence == other.billingCycleSequence &&
                pricingScheme == other.pricingScheme)

    override fun hashCode(): Int = Objects.hash(billingCycleSequence, pricingScheme)

    override fun toString(): String =
        "UpdatePricingScheme{billingCycleSequence=$billingCycleSequence, pricingScheme=$pricingScheme}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<UpdatePricingScheme>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): BillingCycleSequenceStage = Builder()
    }
}
