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

/** The subscription details. */
@Serializable(with = Subscription.Serializer::class)
@KeepGeneratedSerializer
class Subscription
private constructor(
    /** The PayPal-generated ID for the subscription. */
    @SerialName("id") @get:JvmName("id") val id: String? = null,
    /** The ID of the plan. */
    @SerialName("plan_id") @get:JvmName("planId") val planId: String? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("start_time") @get:JvmName("startTime") val startTime: String? = null,
    /** The quantity of the product in the subscription. */
    @SerialName("quantity") @get:JvmName("quantity") val quantity: String? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("shipping_amount") @get:JvmName("shippingAmount") val shippingAmount: Money? = null,
    /** The subscriber response information. */
    @SerialName("subscriber") @get:JvmName("subscriber") val subscriber: Subscriber? = null,
    /**
     * The billing details for the subscription. If the subscription was or is active, these fields
     * are populated.
     */
    @SerialName("billing_info")
    @get:JvmName("billingInfo")
    val billingInfo: SubscriptionBillingInformation? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("create_time") @get:JvmName("createTime") val createTime: String? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("update_time") @get:JvmName("updateTime") val updateTime: String? = null,
    /** The custom id for the subscription. Can be invoice id. */
    @SerialName("custom_id") @get:JvmName("customId") val customId: String? = null,
    /** Indicates whether the subscription has overridden any plan attributes. */
    @SerialName("plan_overridden")
    @get:JvmName("planOverridden")
    val planOverridden: Boolean? = null,
    /** The plan details. */
    @SerialName("plan") @get:JvmName("plan") val plan: PlanDetails? = null,
    /**
     * An array of request-related
     * [HATEOAS links](/docs/api/reference/api-responses/#hateoas-links).
     */
    @SerialName("links") @get:JvmName("links") val links: List<LinkDescription>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: String?): FinalStage

        fun planId(planId: String?): FinalStage

        fun startTime(startTime: String?): FinalStage

        fun quantity(quantity: String?): FinalStage

        fun shippingAmount(shippingAmount: Money?): FinalStage

        fun subscriber(subscriber: Subscriber?): FinalStage

        fun billingInfo(billingInfo: SubscriptionBillingInformation?): FinalStage

        fun createTime(createTime: String?): FinalStage

        fun updateTime(updateTime: String?): FinalStage

        fun customId(customId: String?): FinalStage

        fun planOverridden(planOverridden: Boolean?): FinalStage

        fun plan(plan: PlanDetails?): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun build(): Subscription
    }

    private class Builder : FinalStage {
        private var id: String? = null
        private var planId: String? = null
        private var startTime: String? = null
        private var quantity: String? = null
        private var shippingAmount: Money? = null
        private var subscriber: Subscriber? = null
        private var billingInfo: SubscriptionBillingInformation? = null
        private var createTime: String? = null
        private var updateTime: String? = null
        private var customId: String? = null
        private var planOverridden: Boolean? = null
        private var plan: PlanDetails? = null
        private var links: List<LinkDescription>? = null

        constructor()

        constructor(from: Subscription) {
            id = from.id
            planId = from.planId
            startTime = from.startTime
            quantity = from.quantity
            shippingAmount = from.shippingAmount
            subscriber = from.subscriber
            billingInfo = from.billingInfo
            createTime = from.createTime
            updateTime = from.updateTime
            customId = from.customId
            planOverridden = from.planOverridden
            plan = from.plan
            links = from.links
        }

        override fun id(id: String?): Builder = apply { this.id = id }

        override fun planId(planId: String?): Builder = apply { this.planId = planId }

        override fun startTime(startTime: String?): Builder = apply { this.startTime = startTime }

        override fun quantity(quantity: String?): Builder = apply { this.quantity = quantity }

        override fun shippingAmount(shippingAmount: Money?): Builder = apply {
            this.shippingAmount = shippingAmount
        }

        override fun subscriber(subscriber: Subscriber?): Builder = apply {
            this.subscriber = subscriber
        }

        override fun billingInfo(billingInfo: SubscriptionBillingInformation?): Builder = apply {
            this.billingInfo = billingInfo
        }

        override fun createTime(createTime: String?): Builder = apply {
            this.createTime = createTime
        }

        override fun updateTime(updateTime: String?): Builder = apply {
            this.updateTime = updateTime
        }

        override fun customId(customId: String?): Builder = apply { this.customId = customId }

        override fun planOverridden(planOverridden: Boolean?): Builder = apply {
            this.planOverridden = planOverridden
        }

        override fun plan(plan: PlanDetails?): Builder = apply { this.plan = plan }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

        override fun build(): Subscription =
            Subscription(
                id = id,
                planId = planId,
                startTime = startTime,
                quantity = quantity,
                shippingAmount = shippingAmount,
                subscriber = subscriber,
                billingInfo = billingInfo,
                createTime = createTime,
                updateTime = updateTime,
                customId = customId,
                planOverridden = planOverridden,
                plan = plan,
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is Subscription &&
                id == other.id &&
                planId == other.planId &&
                startTime == other.startTime &&
                quantity == other.quantity &&
                shippingAmount == other.shippingAmount &&
                subscriber == other.subscriber &&
                billingInfo == other.billingInfo &&
                createTime == other.createTime &&
                updateTime == other.updateTime &&
                customId == other.customId &&
                planOverridden == other.planOverridden &&
                plan == other.plan &&
                links == other.links)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            planId,
            startTime,
            quantity,
            shippingAmount,
            subscriber,
            billingInfo,
            createTime,
            updateTime,
            customId,
            planOverridden,
            plan,
            links,
        )

    override fun toString(): String =
        "Subscription{id=$id, planId=$planId, startTime=$startTime, quantity=$quantity, shippingAmount=$shippingAmount, subscriber=$subscriber, billingInfo=$billingInfo, createTime=$createTime, updateTime=$updateTime, customId=$customId, planOverridden=$planOverridden, plan=$plan, links=$links}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<Subscription>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
