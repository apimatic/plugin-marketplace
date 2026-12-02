package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.CustomerType
import com.paypalserversdk.models.enums.UsagePatternPaymentMethodTokens
import com.paypalserversdk.models.enums.UsageType
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** A resource representing a request to vault PayPal Wallet. */
@Serializable(with = VaultPayPalWalletRequest.Serializer::class)
@KeepGeneratedSerializer
class VaultPayPalWalletRequest
private constructor(
    /**
     * The description displayed to the consumer on the approval flow for a digital wallet, as well
     * as on the merchant view of the payment token management experience. exp: PayPal.com.
     */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /** Expected business/charge model for the billing agreement. */
    @SerialName("usage_pattern")
    @get:JvmName("usagePattern")
    val usagePattern: UsagePatternPaymentMethodTokens? = null,
    /** The shipping details. */
    @SerialName("shipping")
    @get:JvmName("shipping")
    val shipping: VaultedDigitalWalletShippingDetails? = null,
    /**
     * Create multiple payment tokens for the same payer, merchant/platform combination. Use this
     * when the customer has not logged in at merchant/platform. The payment token thus generated,
     * can then also be used to create the customer account at merchant/platform. Use this also when
     * multiple payment tokens are required for the same payer, different customer at
     * merchant/platform. This helps to identify customers distinctly even though they may share the
     * same PayPal account. This only applies to PayPal payment source.
     */
    @SerialName("permit_multiple_payment_tokens")
    @EncodeDefault
    @get:JvmName("permitMultiplePaymentTokens")
    val permitMultiplePaymentTokens: Boolean = false,
    /** The usage type associated with a digital wallet payment token. */
    @SerialName("usage_type") @get:JvmName("usageType") val usageType: UsageType? = null,
    /**
     * The customer type associated with a digital wallet payment token. This is to indicate whether
     * the customer acting on the merchant / platform is either a business or a consumer.
     */
    @SerialName("customer_type")
    @get:JvmName("customerType")
    val customerType: CustomerType? = null,
    /** The merchant level Recurring Billing plan metadata for the Billing Agreement. */
    @SerialName("billing_plan") @get:JvmName("billingPlan") val billingPlan: Plan? = null,
    /** A resource representing an experience context of vault PayPal Wallet. */
    @SerialName("experience_context")
    @get:JvmName("experienceContext")
    val experienceContext: VaultExperienceContext? = null,
) : JsonSerializable {

    interface FinalStage {
        fun description(description: String?): FinalStage

        fun usagePattern(usagePattern: UsagePatternPaymentMethodTokens?): FinalStage

        fun shipping(shipping: VaultedDigitalWalletShippingDetails?): FinalStage

        fun permitMultiplePaymentTokens(permitMultiplePaymentTokens: Boolean): FinalStage

        fun usageType(usageType: UsageType?): FinalStage

        fun customerType(customerType: CustomerType?): FinalStage

        fun billingPlan(billingPlan: Plan?): FinalStage

        fun experienceContext(experienceContext: VaultExperienceContext?): FinalStage

        fun build(): VaultPayPalWalletRequest
    }

    private class Builder : FinalStage {
        private var description: String? = null
        private var usagePattern: UsagePatternPaymentMethodTokens? = null
        private var shipping: VaultedDigitalWalletShippingDetails? = null
        private var permitMultiplePaymentTokens: Boolean = false
        private var usageType: UsageType? = null
        private var customerType: CustomerType? = null
        private var billingPlan: Plan? = null
        private var experienceContext: VaultExperienceContext? = null

        constructor()

        constructor(from: VaultPayPalWalletRequest) {
            description = from.description
            usagePattern = from.usagePattern
            shipping = from.shipping
            permitMultiplePaymentTokens = from.permitMultiplePaymentTokens
            usageType = from.usageType
            customerType = from.customerType
            billingPlan = from.billingPlan
            experienceContext = from.experienceContext
        }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun usagePattern(usagePattern: UsagePatternPaymentMethodTokens?): Builder = apply {
            this.usagePattern = usagePattern
        }

        override fun shipping(shipping: VaultedDigitalWalletShippingDetails?): Builder = apply {
            this.shipping = shipping
        }

        override fun permitMultiplePaymentTokens(permitMultiplePaymentTokens: Boolean): Builder =
            apply {
                this.permitMultiplePaymentTokens = permitMultiplePaymentTokens
            }

        override fun usageType(usageType: UsageType?): Builder = apply {
            this.usageType = usageType
        }

        override fun customerType(customerType: CustomerType?): Builder = apply {
            this.customerType = customerType
        }

        override fun billingPlan(billingPlan: Plan?): Builder = apply {
            this.billingPlan = billingPlan
        }

        override fun experienceContext(experienceContext: VaultExperienceContext?): Builder =
            apply {
                this.experienceContext = experienceContext
            }

        override fun build(): VaultPayPalWalletRequest =
            VaultPayPalWalletRequest(
                description = description,
                usagePattern = usagePattern,
                shipping = shipping,
                permitMultiplePaymentTokens = permitMultiplePaymentTokens,
                usageType = usageType,
                customerType = customerType,
                billingPlan = billingPlan,
                experienceContext = experienceContext,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is VaultPayPalWalletRequest &&
                description == other.description &&
                usagePattern == other.usagePattern &&
                shipping == other.shipping &&
                permitMultiplePaymentTokens == other.permitMultiplePaymentTokens &&
                usageType == other.usageType &&
                customerType == other.customerType &&
                billingPlan == other.billingPlan &&
                experienceContext == other.experienceContext)

    override fun hashCode(): Int =
        Objects.hash(
            description,
            usagePattern,
            shipping,
            permitMultiplePaymentTokens,
            usageType,
            customerType,
            billingPlan,
            experienceContext,
        )

    override fun toString(): String =
        "VaultPayPalWalletRequest{description=$description, usagePattern=$usagePattern, shipping=$shipping, permitMultiplePaymentTokens=$permitMultiplePaymentTokens, usageType=$usageType, customerType=$customerType, billingPlan=$billingPlan, experienceContext=$experienceContext}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<VaultPayPalWalletRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
