package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The create subscription request details. */
@Serializable(with = CreateSubscriptionRequest.Serializer::class)
@KeepGeneratedSerializer
class CreateSubscriptionRequest
private constructor(
    /** The ID of the plan. */
    @SerialName("plan_id") @get:JvmName("planId") val planId: String,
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
    /** The subscriber request information . */
    @SerialName("subscriber") @get:JvmName("subscriber") val subscriber: SubscriberRequest? = null,
    /**
     * DEPRECATED. Indicates whether the subscription auto-renews after the billing cycles complete.
     */
    @SerialName("auto_renewal")
    @EncodeDefault
    @get:JvmName("autoRenewal")
    val autoRenewal: Boolean = false,
    /**
     * DEPRECATED. The application context, which customizes the payer experience during the
     * subscription approval process with PayPal.
     */
    @SerialName("application_context")
    @get:JvmName("applicationContext")
    val applicationContext: SubscriptionApplicationContext? = null,
    /** The custom id for the subscription. Can be invoice id. */
    @SerialName("custom_id") @get:JvmName("customId") val customId: String? = null,
    /**
     * An inline plan object to customise the subscription. You can override plan level default
     * attributes by providing customised values for the subscription in this object.
     */
    @SerialName("plan") @get:JvmName("plan") val plan: PlanOverride? = null,
) : JsonSerializable {

    interface PlanIdStage {
        fun planId(planId: String): FinalStage
    }

    interface FinalStage {
        fun planId(planId: String): FinalStage

        fun startTime(startTime: String?): FinalStage

        fun quantity(quantity: String?): FinalStage

        fun shippingAmount(shippingAmount: Money?): FinalStage

        fun subscriber(subscriber: SubscriberRequest?): FinalStage

        fun autoRenewal(autoRenewal: Boolean): FinalStage

        fun applicationContext(applicationContext: SubscriptionApplicationContext?): FinalStage

        fun customId(customId: String?): FinalStage

        fun plan(plan: PlanOverride?): FinalStage

        fun build(): CreateSubscriptionRequest
    }

    private class Builder : PlanIdStage, FinalStage {
        private var planId: String? = null
        private var startTime: String? = null
        private var quantity: String? = null
        private var shippingAmount: Money? = null
        private var subscriber: SubscriberRequest? = null
        private var autoRenewal: Boolean = false
        private var applicationContext: SubscriptionApplicationContext? = null
        private var customId: String? = null
        private var plan: PlanOverride? = null

        constructor()

        constructor(from: CreateSubscriptionRequest) {
            planId = from.planId
            startTime = from.startTime
            quantity = from.quantity
            shippingAmount = from.shippingAmount
            subscriber = from.subscriber
            autoRenewal = from.autoRenewal
            applicationContext = from.applicationContext
            customId = from.customId
            plan = from.plan
        }

        override fun planId(planId: String): Builder = apply { this.planId = planId }

        override fun startTime(startTime: String?): Builder = apply { this.startTime = startTime }

        override fun quantity(quantity: String?): Builder = apply { this.quantity = quantity }

        override fun shippingAmount(shippingAmount: Money?): Builder = apply {
            this.shippingAmount = shippingAmount
        }

        override fun subscriber(subscriber: SubscriberRequest?): Builder = apply {
            this.subscriber = subscriber
        }

        override fun autoRenewal(autoRenewal: Boolean): Builder = apply {
            this.autoRenewal = autoRenewal
        }

        override fun applicationContext(
            applicationContext: SubscriptionApplicationContext?
        ): Builder = apply { this.applicationContext = applicationContext }

        override fun customId(customId: String?): Builder = apply { this.customId = customId }

        override fun plan(plan: PlanOverride?): Builder = apply { this.plan = plan }

        override fun build(): CreateSubscriptionRequest =
            CreateSubscriptionRequest(
                planId = checkNotNull(planId) { "planId is required" },
                startTime = startTime,
                quantity = quantity,
                shippingAmount = shippingAmount,
                subscriber = subscriber,
                autoRenewal = autoRenewal,
                applicationContext = applicationContext,
                customId = customId,
                plan = plan,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CreateSubscriptionRequest &&
                planId == other.planId &&
                startTime == other.startTime &&
                quantity == other.quantity &&
                shippingAmount == other.shippingAmount &&
                subscriber == other.subscriber &&
                autoRenewal == other.autoRenewal &&
                applicationContext == other.applicationContext &&
                customId == other.customId &&
                plan == other.plan)

    override fun hashCode(): Int =
        Objects.hash(
            planId,
            startTime,
            quantity,
            shippingAmount,
            subscriber,
            autoRenewal,
            applicationContext,
            customId,
            plan,
        )

    override fun toString(): String =
        "CreateSubscriptionRequest{planId=$planId, startTime=$startTime, quantity=$quantity, shippingAmount=$shippingAmount, subscriber=$subscriber, autoRenewal=$autoRenewal, applicationContext=$applicationContext, customId=$customId, plan=$plan}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CreateSubscriptionRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): PlanIdStage = Builder()
    }
}
