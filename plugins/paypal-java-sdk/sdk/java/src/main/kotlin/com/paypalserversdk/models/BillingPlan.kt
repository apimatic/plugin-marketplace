package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.SubscriptionPlanStatus
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The plan details. */
@Serializable(with = BillingPlan.Serializer::class)
@KeepGeneratedSerializer
class BillingPlan
private constructor(
    /** The unique PayPal-generated ID for the plan. */
    @SerialName("id") @get:JvmName("id") val id: String? = null,
    /** The ID for the product. */
    @SerialName("product_id") @get:JvmName("productId") val productId: String? = null,
    /** The plan name. */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    /** The plan status. */
    @SerialName("status") @get:JvmName("status") val status: SubscriptionPlanStatus? = null,
    /** The detailed description of the plan. */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /**
     * An array of billing cycles for trial billing and regular billing. A plan can have at most two
     * trial cycles and only one regular cycle.
     */
    @SerialName("billing_cycles")
    @get:JvmName("billingCycles")
    val billingCycles: List<SubscriptionBillingCycle>? = null,
    /** The payment preferences for a subscription. */
    @SerialName("payment_preferences")
    @get:JvmName("paymentPreferences")
    val paymentPreferences: PaymentPreferences? = null,
    /** The merchant preferences for a subscription. */
    @SerialName("merchant_preferences")
    @get:JvmName("merchantPreferences")
    val merchantPreferences: MerchantPreferences? = null,
    /** The tax details. */
    @SerialName("taxes") @get:JvmName("taxes") val taxes: Taxes? = null,
    /**
     * Indicates whether you can subscribe to this plan by providing a quantity for the goods or
     * service.
     */
    @SerialName("quantity_supported")
    @EncodeDefault
    @get:JvmName("quantitySupported")
    val quantitySupported: Boolean = false,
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
    /**
     * An array of request-related
     * [HATEOAS links](/docs/api/reference/api-responses/#hateoas-links).
     */
    @SerialName("links") @get:JvmName("links") val links: List<LinkDescription>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: String?): FinalStage

        fun productId(productId: String?): FinalStage

        fun name(name: String?): FinalStage

        fun status(status: SubscriptionPlanStatus?): FinalStage

        fun description(description: String?): FinalStage

        fun billingCycles(billingCycles: List<SubscriptionBillingCycle>?): FinalStage

        fun paymentPreferences(paymentPreferences: PaymentPreferences?): FinalStage

        fun merchantPreferences(merchantPreferences: MerchantPreferences?): FinalStage

        fun taxes(taxes: Taxes?): FinalStage

        fun quantitySupported(quantitySupported: Boolean): FinalStage

        fun createTime(createTime: String?): FinalStage

        fun updateTime(updateTime: String?): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun build(): BillingPlan
    }

    private class Builder : FinalStage {
        private var id: String? = null
        private var productId: String? = null
        private var name: String? = null
        private var status: SubscriptionPlanStatus? = null
        private var description: String? = null
        private var billingCycles: List<SubscriptionBillingCycle>? = null
        private var paymentPreferences: PaymentPreferences? = null
        private var merchantPreferences: MerchantPreferences? = null
        private var taxes: Taxes? = null
        private var quantitySupported: Boolean = false
        private var createTime: String? = null
        private var updateTime: String? = null
        private var links: List<LinkDescription>? = null

        constructor()

        constructor(from: BillingPlan) {
            id = from.id
            productId = from.productId
            name = from.name
            status = from.status
            description = from.description
            billingCycles = from.billingCycles
            paymentPreferences = from.paymentPreferences
            merchantPreferences = from.merchantPreferences
            taxes = from.taxes
            quantitySupported = from.quantitySupported
            createTime = from.createTime
            updateTime = from.updateTime
            links = from.links
        }

        override fun id(id: String?): Builder = apply { this.id = id }

        override fun productId(productId: String?): Builder = apply { this.productId = productId }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun status(status: SubscriptionPlanStatus?): Builder = apply {
            this.status = status
        }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun billingCycles(billingCycles: List<SubscriptionBillingCycle>?): Builder =
            apply {
                this.billingCycles = billingCycles
            }

        override fun paymentPreferences(paymentPreferences: PaymentPreferences?): Builder = apply {
            this.paymentPreferences = paymentPreferences
        }

        override fun merchantPreferences(merchantPreferences: MerchantPreferences?): Builder =
            apply {
                this.merchantPreferences = merchantPreferences
            }

        override fun taxes(taxes: Taxes?): Builder = apply { this.taxes = taxes }

        override fun quantitySupported(quantitySupported: Boolean): Builder = apply {
            this.quantitySupported = quantitySupported
        }

        override fun createTime(createTime: String?): Builder = apply {
            this.createTime = createTime
        }

        override fun updateTime(updateTime: String?): Builder = apply {
            this.updateTime = updateTime
        }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

        override fun build(): BillingPlan =
            BillingPlan(
                id = id,
                productId = productId,
                name = name,
                status = status,
                description = description,
                billingCycles =
                    billingCycles?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                paymentPreferences = paymentPreferences,
                merchantPreferences = merchantPreferences,
                taxes = taxes,
                quantitySupported = quantitySupported,
                createTime = createTime,
                updateTime = updateTime,
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BillingPlan &&
                id == other.id &&
                productId == other.productId &&
                name == other.name &&
                status == other.status &&
                description == other.description &&
                billingCycles == other.billingCycles &&
                paymentPreferences == other.paymentPreferences &&
                merchantPreferences == other.merchantPreferences &&
                taxes == other.taxes &&
                quantitySupported == other.quantitySupported &&
                createTime == other.createTime &&
                updateTime == other.updateTime &&
                links == other.links)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            productId,
            name,
            status,
            description,
            billingCycles,
            paymentPreferences,
            merchantPreferences,
            taxes,
            quantitySupported,
            createTime,
            updateTime,
            links,
        )

    override fun toString(): String =
        "BillingPlan{id=$id, productId=$productId, name=$name, status=$status, description=$description, billingCycles=$billingCycles, paymentPreferences=$paymentPreferences, merchantPreferences=$merchantPreferences, taxes=$taxes, quantitySupported=$quantitySupported, createTime=$createTime, updateTime=$updateTime, links=$links}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<BillingPlan>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
