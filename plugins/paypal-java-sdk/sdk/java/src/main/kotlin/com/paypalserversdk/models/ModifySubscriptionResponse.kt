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
 * The response to a request to update the quantity of the product or service in a subscription. You
 * can also use this method to switch the plan and update the `shipping_amount` and
 * `shipping_address` values for the subscription. This type of update requires the buyer's consent.
 */
@Serializable(with = ModifySubscriptionResponse.Serializer::class)
@KeepGeneratedSerializer
class ModifySubscriptionResponse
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
     * An inline plan object to customise the subscription. You can override plan level default
     * attributes by providing customised values for the subscription in this object.
     */
    @SerialName("plan") @get:JvmName("plan") val plan: PlanOverride? = null,
    /** Indicates whether the subscription has overridden any plan attributes. */
    @SerialName("plan_overridden")
    @get:JvmName("planOverridden")
    val planOverridden: Boolean? = null,
    /**
     * An array of request-related
     * [HATEOAS links](/docs/api/reference/api-responses/#hateoas-links).
     */
    @SerialName("links") @get:JvmName("links") val links: List<LinkDescription>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun planId(planId: String?): FinalStage

        fun quantity(quantity: String?): FinalStage

        fun shippingAmount(shippingAmount: Money?): FinalStage

        fun shippingAddress(shippingAddress: ShippingDetails?): FinalStage

        fun plan(plan: PlanOverride?): FinalStage

        fun planOverridden(planOverridden: Boolean?): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun build(): ModifySubscriptionResponse
    }

    private class Builder : FinalStage {
        private var planId: String? = null
        private var quantity: String? = null
        private var shippingAmount: Money? = null
        private var shippingAddress: ShippingDetails? = null
        private var plan: PlanOverride? = null
        private var planOverridden: Boolean? = null
        private var links: List<LinkDescription>? = null

        constructor()

        constructor(from: ModifySubscriptionResponse) {
            planId = from.planId
            quantity = from.quantity
            shippingAmount = from.shippingAmount
            shippingAddress = from.shippingAddress
            plan = from.plan
            planOverridden = from.planOverridden
            links = from.links
        }

        override fun planId(planId: String?): Builder = apply { this.planId = planId }

        override fun quantity(quantity: String?): Builder = apply { this.quantity = quantity }

        override fun shippingAmount(shippingAmount: Money?): Builder = apply {
            this.shippingAmount = shippingAmount
        }

        override fun shippingAddress(shippingAddress: ShippingDetails?): Builder = apply {
            this.shippingAddress = shippingAddress
        }

        override fun plan(plan: PlanOverride?): Builder = apply { this.plan = plan }

        override fun planOverridden(planOverridden: Boolean?): Builder = apply {
            this.planOverridden = planOverridden
        }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

        override fun build(): ModifySubscriptionResponse =
            ModifySubscriptionResponse(
                planId = planId,
                quantity = quantity,
                shippingAmount = shippingAmount,
                shippingAddress = shippingAddress,
                plan = plan,
                planOverridden = planOverridden,
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ModifySubscriptionResponse &&
                planId == other.planId &&
                quantity == other.quantity &&
                shippingAmount == other.shippingAmount &&
                shippingAddress == other.shippingAddress &&
                plan == other.plan &&
                planOverridden == other.planOverridden &&
                links == other.links)

    override fun hashCode(): Int =
        Objects.hash(planId, quantity, shippingAmount, shippingAddress, plan, planOverridden, links)

    override fun toString(): String =
        "ModifySubscriptionResponse{planId=$planId, quantity=$quantity, shippingAmount=$shippingAmount, shippingAddress=$shippingAddress, plan=$plan, planOverridden=$planOverridden, links=$links}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<ModifySubscriptionResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
