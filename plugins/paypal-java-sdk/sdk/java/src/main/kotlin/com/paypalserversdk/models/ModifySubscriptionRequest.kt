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
 * The request to update the quantity of the product or service in a subscription. You can also use
 * this method to switch the plan and update the `shipping_amount` and `shipping_address` values for
 * the subscription. This type of update requires the buyer's consent.
 */
@Serializable(with = ModifySubscriptionRequest.Serializer::class)
@KeepGeneratedSerializer
class ModifySubscriptionRequest
private constructor(
    /** The unique PayPal-generated ID for the plan. */
    @SerialName("plan_id") @get:JvmName("planId") val planId: String? = null,
    /** The quantity of the product or service in the subscription. */
    @SerialName("quantity") @get:JvmName("quantity") val quantity: String? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("shipping_amount") @get:JvmName("shippingAmount") val shippingAmount: Money? = null,
    /** The shipping details. */
    @SerialName("shipping_address")
    @get:JvmName("shippingAddress")
    val shippingAddress: ShippingDetails? = null,
    /**
     * The application context, which customizes the payer experience during the subscription
     * approval process with PayPal.
     */
    @SerialName("application_context")
    @get:JvmName("applicationContext")
    val applicationContext: SubscriptionPatchApplicationContext? = null,
    /**
     * An inline plan object to customise the subscription. You can override plan level default
     * attributes by providing customised values for the subscription in this object.
     */
    @SerialName("plan") @get:JvmName("plan") val plan: PlanOverride? = null,
) : JsonSerializable {

    interface FinalStage {
        fun planId(planId: String?): FinalStage

        fun quantity(quantity: String?): FinalStage

        fun shippingAmount(shippingAmount: Money?): FinalStage

        fun shippingAddress(shippingAddress: ShippingDetails?): FinalStage

        fun applicationContext(applicationContext: SubscriptionPatchApplicationContext?): FinalStage

        fun plan(plan: PlanOverride?): FinalStage

        fun build(): ModifySubscriptionRequest
    }

    private class Builder : FinalStage {
        private var planId: String? = null
        private var quantity: String? = null
        private var shippingAmount: Money? = null
        private var shippingAddress: ShippingDetails? = null
        private var applicationContext: SubscriptionPatchApplicationContext? = null
        private var plan: PlanOverride? = null

        constructor()

        constructor(from: ModifySubscriptionRequest) {
            planId = from.planId
            quantity = from.quantity
            shippingAmount = from.shippingAmount
            shippingAddress = from.shippingAddress
            applicationContext = from.applicationContext
            plan = from.plan
        }

        override fun planId(planId: String?): Builder = apply { this.planId = planId }

        override fun quantity(quantity: String?): Builder = apply { this.quantity = quantity }

        override fun shippingAmount(shippingAmount: Money?): Builder = apply {
            this.shippingAmount = shippingAmount
        }

        override fun shippingAddress(shippingAddress: ShippingDetails?): Builder = apply {
            this.shippingAddress = shippingAddress
        }

        override fun applicationContext(
            applicationContext: SubscriptionPatchApplicationContext?
        ): Builder = apply { this.applicationContext = applicationContext }

        override fun plan(plan: PlanOverride?): Builder = apply { this.plan = plan }

        override fun build(): ModifySubscriptionRequest =
            ModifySubscriptionRequest(
                planId = planId,
                quantity = quantity,
                shippingAmount = shippingAmount,
                shippingAddress = shippingAddress,
                applicationContext = applicationContext,
                plan = plan,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ModifySubscriptionRequest &&
                planId == other.planId &&
                quantity == other.quantity &&
                shippingAmount == other.shippingAmount &&
                shippingAddress == other.shippingAddress &&
                applicationContext == other.applicationContext &&
                plan == other.plan)

    override fun hashCode(): Int =
        Objects.hash(planId, quantity, shippingAmount, shippingAddress, applicationContext, plan)

    override fun toString(): String =
        "ModifySubscriptionRequest{planId=$planId, quantity=$quantity, shippingAmount=$shippingAmount, shippingAddress=$shippingAddress, applicationContext=$applicationContext, plan=$plan}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ModifySubscriptionRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
