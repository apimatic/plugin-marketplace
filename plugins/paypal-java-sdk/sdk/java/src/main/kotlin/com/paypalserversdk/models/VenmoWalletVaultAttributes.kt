package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.VenmoPaymentTokenCustomerType
import com.paypalserversdk.models.enums.VenmoPaymentTokenUsagePattern
import com.paypalserversdk.models.enums.VenmoPaymentTokenUsageType
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Resource consolidating common request and response attirbutes for vaulting Venmo Wallet. */
@Serializable(with = VenmoWalletVaultAttributes.Serializer::class)
@KeepGeneratedSerializer
class VenmoWalletVaultAttributes
private constructor(
    /**
     * The description displayed to Venmo consumer on the approval flow for Venmo, as well as on the
     * Venmo payment token management experience on Venmo.com.
     */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /** Expected business/pricing model for the billing agreement. */
    @SerialName("usage_pattern")
    @get:JvmName("usagePattern")
    val usagePattern: VenmoPaymentTokenUsagePattern? = null,
    /** The usage type associated with the Venmo payment token. */
    @SerialName("usage_type") @get:JvmName("usageType") val usageType: VenmoPaymentTokenUsageType,
    /**
     * The customer type associated with the Venmo payment token. This is to indicate whether the
     * customer acting on the merchant / platform is either a business or a consumer.
     */
    @SerialName("customer_type")
    @EncodeDefault
    @get:JvmName("customerType")
    val customerType: VenmoPaymentTokenCustomerType = VenmoPaymentTokenCustomerType.CONSUMER,
    /**
     * Create multiple payment tokens for the same payer, merchant/platform combination. Use this
     * when the customer has not logged in at merchant/platform. The payment token thus generated,
     * can then also be used to create the customer account at merchant/platform. Use this also when
     * multiple payment tokens are required for the same payer, different customer at
     * merchant/platform. This helps to identify customers distinctly even though they may share the
     * same Venmo account.
     */
    @SerialName("permit_multiple_payment_tokens")
    @EncodeDefault
    @get:JvmName("permitMultiplePaymentTokens")
    val permitMultiplePaymentTokens: Boolean = false,
) : JsonSerializable {

    /** Defines how and when the payment source gets vaulted. */
    @SerialName("store_in_vault")
    @EncodeDefault
    @get:JvmName("storeInVault")
    val storeInVault: String = "ON_SUCCESS"

    interface UsageTypeStage {
        fun usageType(usageType: VenmoPaymentTokenUsageType): FinalStage
    }

    interface FinalStage {
        fun description(description: String?): FinalStage

        fun usagePattern(usagePattern: VenmoPaymentTokenUsagePattern?): FinalStage

        fun usageType(usageType: VenmoPaymentTokenUsageType): FinalStage

        fun customerType(customerType: VenmoPaymentTokenCustomerType): FinalStage

        fun permitMultiplePaymentTokens(permitMultiplePaymentTokens: Boolean): FinalStage

        fun build(): VenmoWalletVaultAttributes
    }

    private class Builder : UsageTypeStage, FinalStage {
        private var description: String? = null
        private var usagePattern: VenmoPaymentTokenUsagePattern? = null
        private var usageType: VenmoPaymentTokenUsageType? = null
        private var customerType: VenmoPaymentTokenCustomerType =
            VenmoPaymentTokenCustomerType.CONSUMER
        private var permitMultiplePaymentTokens: Boolean = false

        constructor()

        constructor(from: VenmoWalletVaultAttributes) {
            description = from.description
            usagePattern = from.usagePattern
            usageType = from.usageType
            customerType = from.customerType
            permitMultiplePaymentTokens = from.permitMultiplePaymentTokens
        }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun usagePattern(usagePattern: VenmoPaymentTokenUsagePattern?): Builder = apply {
            this.usagePattern = usagePattern
        }

        override fun usageType(usageType: VenmoPaymentTokenUsageType): Builder = apply {
            this.usageType = usageType
        }

        override fun customerType(customerType: VenmoPaymentTokenCustomerType): Builder = apply {
            this.customerType = customerType
        }

        override fun permitMultiplePaymentTokens(permitMultiplePaymentTokens: Boolean): Builder =
            apply {
                this.permitMultiplePaymentTokens = permitMultiplePaymentTokens
            }

        override fun build(): VenmoWalletVaultAttributes =
            VenmoWalletVaultAttributes(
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
            (other is VenmoWalletVaultAttributes &&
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
        "VenmoWalletVaultAttributes{storeInVault=$storeInVault, description=$description, usagePattern=$usagePattern, usageType=$usageType, customerType=$customerType, permitMultiplePaymentTokens=$permitMultiplePaymentTokens}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<VenmoWalletVaultAttributes>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): UsageTypeStage = Builder()
    }
}
