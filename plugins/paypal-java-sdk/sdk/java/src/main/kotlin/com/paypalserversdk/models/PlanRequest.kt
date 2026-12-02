package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.PlanRequestStatus
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The create plan request details. */
@Serializable(with = PlanRequest.Serializer::class)
@KeepGeneratedSerializer
class PlanRequest
private constructor(
    /** The ID of the product created through Catalog Products API. */
    @SerialName("product_id") @get:JvmName("productId") val productId: String,
    /** The plan name. */
    @SerialName("name") @get:JvmName("name") val name: String,
    /** The initial state of the plan. Allowed input values are CREATED and ACTIVE. */
    @SerialName("status")
    @EncodeDefault
    @get:JvmName("status")
    val status: PlanRequestStatus = PlanRequestStatus.ACTIVE,
    /** The detailed description of the plan. */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /**
     * An array of billing cycles for trial billing and regular billing. A plan can have at most two
     * trial cycles and only one regular cycle.
     */
    @SerialName("billing_cycles")
    @get:JvmName("billingCycles")
    val billingCycles: List<SubscriptionBillingCycle>,
    /** The payment preferences for a subscription. */
    @SerialName("payment_preferences")
    @get:JvmName("paymentPreferences")
    val paymentPreferences: PaymentPreferences,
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

    interface ProductIdStage {
        fun productId(productId: String): NameStage
    }

    interface NameStage {
        fun name(name: String): BillingCyclesStage
    }

    interface BillingCyclesStage {
        fun billingCycles(billingCycles: List<SubscriptionBillingCycle>): PaymentPreferencesStage
    }

    interface PaymentPreferencesStage {
        fun paymentPreferences(paymentPreferences: PaymentPreferences): FinalStage
    }

    interface FinalStage {
        fun productId(productId: String): FinalStage

        fun name(name: String): FinalStage

        fun status(status: PlanRequestStatus): FinalStage

        fun description(description: String?): FinalStage

        fun billingCycles(billingCycles: List<SubscriptionBillingCycle>): FinalStage

        fun paymentPreferences(paymentPreferences: PaymentPreferences): FinalStage

        fun merchantPreferences(merchantPreferences: MerchantPreferences?): FinalStage

        fun taxes(taxes: Taxes?): FinalStage

        fun quantitySupported(quantitySupported: Boolean): FinalStage

        fun build(): PlanRequest
    }

    private class Builder :
        ProductIdStage, NameStage, BillingCyclesStage, PaymentPreferencesStage, FinalStage {
        private var productId: String? = null
        private var name: String? = null
        private var status: PlanRequestStatus = PlanRequestStatus.ACTIVE
        private var description: String? = null
        private var billingCycles: List<SubscriptionBillingCycle>? = null
        private var paymentPreferences: PaymentPreferences? = null
        private var merchantPreferences: MerchantPreferences? = null
        private var taxes: Taxes? = null
        private var quantitySupported: Boolean = false

        constructor()

        constructor(from: PlanRequest) {
            productId = from.productId
            name = from.name
            status = from.status
            description = from.description
            billingCycles = from.billingCycles
            paymentPreferences = from.paymentPreferences
            merchantPreferences = from.merchantPreferences
            taxes = from.taxes
            quantitySupported = from.quantitySupported
        }

        override fun productId(productId: String): Builder = apply { this.productId = productId }

        override fun name(name: String): Builder = apply { this.name = name }

        override fun status(status: PlanRequestStatus): Builder = apply { this.status = status }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun billingCycles(billingCycles: List<SubscriptionBillingCycle>): Builder = apply {
            this.billingCycles = billingCycles
        }

        override fun paymentPreferences(paymentPreferences: PaymentPreferences): Builder = apply {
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

        override fun build(): PlanRequest =
            PlanRequest(
                productId = checkNotNull(productId) { "productId is required" },
                name = checkNotNull(name) { "name is required" },
                status = status,
                description = description,
                billingCycles =
                    Collections.unmodifiableList(
                        ArrayList(checkNotNull(billingCycles) { "billingCycles is required" })
                    ),
                paymentPreferences =
                    checkNotNull(paymentPreferences) { "paymentPreferences is required" },
                merchantPreferences = merchantPreferences,
                taxes = taxes,
                quantitySupported = quantitySupported,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PlanRequest &&
                productId == other.productId &&
                name == other.name &&
                status == other.status &&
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
            status,
            description,
            billingCycles,
            paymentPreferences,
            merchantPreferences,
            taxes,
            quantitySupported,
        )

    override fun toString(): String =
        "PlanRequest{productId=$productId, name=$name, status=$status, description=$description, billingCycles=$billingCycles, paymentPreferences=$paymentPreferences, merchantPreferences=$merchantPreferences, taxes=$taxes, quantitySupported=$quantitySupported}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<PlanRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): ProductIdStage = Builder()
    }
}
