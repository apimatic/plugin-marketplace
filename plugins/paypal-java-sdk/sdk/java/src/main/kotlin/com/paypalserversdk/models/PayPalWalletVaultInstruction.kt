package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.PayPalPaymentTokenCustomerType
import com.paypalserversdk.models.enums.PayPalPaymentTokenUsageType
import com.paypalserversdk.models.enums.UsagePattern
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Resource consolidating common request and response attributes for vaulting PayPal Wallet. */
@Serializable(with = PayPalWalletVaultInstruction.Serializer::class)
@KeepGeneratedSerializer
class PayPalWalletVaultInstruction
private constructor(
    /**
     * The description displayed to PayPal consumer on the approval flow for PayPal, as well as on
     * the PayPal payment token management experience on PayPal.com.
     */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /** Expected business/pricing model for the billing agreement. */
    @SerialName("usage_pattern")
    @get:JvmName("usagePattern")
    val usagePattern: UsagePattern? = null,
    /** The usage type associated with the PayPal payment token. */
    @SerialName("usage_type") @get:JvmName("usageType") val usageType: PayPalPaymentTokenUsageType,
    /**
     * The customer type associated with the PayPal payment token. This is to indicate whether the
     * customer acting on the merchant / platform is either a business or a consumer.
     */
    @SerialName("customer_type")
    @EncodeDefault
    @get:JvmName("customerType")
    val customerType: PayPalPaymentTokenCustomerType = PayPalPaymentTokenCustomerType.CONSUMER,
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
) : JsonSerializable {

    interface UsageTypeStage {
        fun usageType(usageType: PayPalPaymentTokenUsageType): FinalStage
    }

    interface FinalStage {
        fun description(description: String?): FinalStage

        fun usagePattern(usagePattern: UsagePattern?): FinalStage

        fun usageType(usageType: PayPalPaymentTokenUsageType): FinalStage

        fun customerType(customerType: PayPalPaymentTokenCustomerType): FinalStage

        fun permitMultiplePaymentTokens(permitMultiplePaymentTokens: Boolean): FinalStage

        fun build(): PayPalWalletVaultInstruction
    }

    private class Builder : UsageTypeStage, FinalStage {
        private var description: String? = null
        private var usagePattern: UsagePattern? = null
        private var usageType: PayPalPaymentTokenUsageType? = null
        private var customerType: PayPalPaymentTokenCustomerType =
            PayPalPaymentTokenCustomerType.CONSUMER
        private var permitMultiplePaymentTokens: Boolean = false

        constructor()

        constructor(from: PayPalWalletVaultInstruction) {
            description = from.description
            usagePattern = from.usagePattern
            usageType = from.usageType
            customerType = from.customerType
            permitMultiplePaymentTokens = from.permitMultiplePaymentTokens
        }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun usagePattern(usagePattern: UsagePattern?): Builder = apply {
            this.usagePattern = usagePattern
        }

        override fun usageType(usageType: PayPalPaymentTokenUsageType): Builder = apply {
            this.usageType = usageType
        }

        override fun customerType(customerType: PayPalPaymentTokenCustomerType): Builder = apply {
            this.customerType = customerType
        }

        override fun permitMultiplePaymentTokens(permitMultiplePaymentTokens: Boolean): Builder =
            apply {
                this.permitMultiplePaymentTokens = permitMultiplePaymentTokens
            }

        override fun build(): PayPalWalletVaultInstruction =
            PayPalWalletVaultInstruction(
                description = description,
                usagePattern = usagePattern,
                usageType = checkNotNull(usageType) { "usageType is required" },
                customerType = customerType,
                permitMultiplePaymentTokens = permitMultiplePaymentTokens,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PayPalWalletVaultInstruction &&
                description == other.description &&
                usagePattern == other.usagePattern &&
                usageType == other.usageType &&
                customerType == other.customerType &&
                permitMultiplePaymentTokens == other.permitMultiplePaymentTokens)

    override fun hashCode(): Int =
        Objects.hash(
            description,
            usagePattern,
            usageType,
            customerType,
            permitMultiplePaymentTokens,
        )

    override fun toString(): String =
        "PayPalWalletVaultInstruction{description=$description, usagePattern=$usagePattern, usageType=$usageType, customerType=$customerType, permitMultiplePaymentTokens=$permitMultiplePaymentTokens}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PayPalWalletVaultInstruction>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): UsageTypeStage = Builder()
    }
}
