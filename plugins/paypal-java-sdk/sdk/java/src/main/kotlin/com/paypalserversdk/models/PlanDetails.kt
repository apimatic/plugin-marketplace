package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The plan details. */
@Serializable(with = PlanDetails.Serializer::class)
@KeepGeneratedSerializer
class PlanDetails
private constructor(
    /** The ID for the product. */
    @SerialName("product_id") @get:JvmName("productId") val productId: String? = null,
    /** The plan name. */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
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
) : JsonSerializable {

    interface FinalStage {
        fun productId(productId: String?): FinalStage

        fun name(name: String?): FinalStage

        fun description(description: String?): FinalStage

        fun billingCycles(billingCycles: List<SubscriptionBillingCycle>?): FinalStage

        fun paymentPreferences(paymentPreferences: PaymentPreferences?): FinalStage

        fun merchantPreferences(merchantPreferences: MerchantPreferences?): FinalStage

        fun taxes(taxes: Taxes?): FinalStage

        fun quantitySupported(quantitySupported: Boolean): FinalStage

        fun build(): PlanDetails
    }

    private class Builder : FinalStage {
        private var productId: String? = null
        private var name: String? = null
        private var description: String? = null
        private var billingCycles: List<SubscriptionBillingCycle>? = null
        private var paymentPreferences: PaymentPreferences? = null
        private var merchantPreferences: MerchantPreferences? = null
        private var taxes: Taxes? = null
        private var quantitySupported: Boolean = false

        constructor()

        constructor(from: PlanDetails) {
            productId = from.productId
            name = from.name
            description = from.description
            billingCycles = from.billingCycles
            paymentPreferences = from.paymentPreferences
            merchantPreferences = from.merchantPreferences
            taxes = from.taxes
            quantitySupported = from.quantitySupported
        }

        override fun productId(productId: String?): Builder = apply { this.productId = productId }

        override fun name(name: String?): Builder = apply { this.name = name }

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

        override fun build(): PlanDetails =
            PlanDetails(
                productId = productId,
                name = name,
                description = description,
                billingCycles =
                    billingCycles?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                paymentPreferences = paymentPreferences,
                merchantPreferences = merchantPreferences,
                taxes = taxes,
                quantitySupported = quantitySupported,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PlanDetails &&
                productId == other.productId &&
                name == other.name &&
                description == other.description &&
                billingCycles == other.billingCycles &&
                paymentPreferences == other.paymentPreferences &&
                merchantPreferences == other.merchantPreferences &&
                taxes == other.taxes &&
                quantitySupported == other.quantitySupported)

    override fun hashCode(): Int =
        Objects.hash(
            productId,
            name,
            description,
            billingCycles,
            paymentPreferences,
            merchantPreferences,
            taxes,
            quantitySupported,
        )

    override fun toString(): String =
        "PlanDetails{productId=$productId, name=$name, description=$description, billingCycles=$billingCycles, paymentPreferences=$paymentPreferences, merchantPreferences=$merchantPreferences, taxes=$taxes, quantitySupported=$quantitySupported}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<PlanDetails>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
