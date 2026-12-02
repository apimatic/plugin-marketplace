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

/** Full representation of a PayPal Payment Token. */
@Serializable(with = PayPalPaymentToken.Serializer::class)
@KeepGeneratedSerializer
class PayPalPaymentToken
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
    /**
     * The internationalized email address.<blockquote><strong>Note:</strong> Up to 64 characters
     * are allowed before and 255 characters are allowed after the <code>@</code> sign. However, the
     * generally accepted maximum length for an email address is 254 characters. The pattern
     * verifies that an unquoted <code>@</code> sign exists.</blockquote>
     */
    @SerialName("email_address") @get:JvmName("emailAddress") val emailAddress: String? = null,
    /** The account identifier for a PayPal account. */
    @SerialName("payer_id") @get:JvmName("payerId") val payerId: String? = null,
    /** The name of the party. */
    @SerialName("name") @get:JvmName("name") val name: Name? = null,
    /** The phone information. */
    @SerialName("phone") @get:JvmName("phone") val phone: PhoneWithTypeOrders? = null,
    /**
     * The portable international postal address. Maps to
     * [AddressValidationMetadata](https://github.com/googlei18n/libaddressinput/wiki/AddressValidationMetadata)
     * and HTML 5.1
     * [Autofilling form controls: the autocomplete attribute](https://www.w3.org/TR/html51/sec-forms.html#autofilling-form-controls-the-autocomplete-attribute).
     */
    @SerialName("address") @get:JvmName("address") val address: AddressVariantLzglth? = null,
    /** The account identifier for a PayPal account. */
    @SerialName("account_id") @get:JvmName("accountId") val accountId: String? = null,
    /**
     * The phone number, in its canonical international
     * [E.164 numbering plan format](https://www.itu.int/rec/T-REC-E.164/en).
     */
    @SerialName("phone_number") @get:JvmName("phoneNumber") val phoneNumber: Phone? = null,
) : JsonSerializable {

    interface FinalStage {
        fun description(description: String?): FinalStage

        fun usagePattern(usagePattern: UsagePatternPaymentMethodTokens?): FinalStage

        fun shipping(shipping: VaultedDigitalWalletShippingDetails?): FinalStage

        fun permitMultiplePaymentTokens(permitMultiplePaymentTokens: Boolean): FinalStage

        fun usageType(usageType: UsageType?): FinalStage

        fun customerType(customerType: CustomerType?): FinalStage

        fun emailAddress(emailAddress: String?): FinalStage

        fun payerId(payerId: String?): FinalStage

        fun name(name: Name?): FinalStage

        fun phone(phone: PhoneWithTypeOrders?): FinalStage

        fun address(address: AddressVariantLzglth?): FinalStage

        fun accountId(accountId: String?): FinalStage

        fun phoneNumber(phoneNumber: Phone?): FinalStage

        fun build(): PayPalPaymentToken
    }

    private class Builder : FinalStage {
        private var description: String? = null
        private var usagePattern: UsagePatternPaymentMethodTokens? = null
        private var shipping: VaultedDigitalWalletShippingDetails? = null
        private var permitMultiplePaymentTokens: Boolean = false
        private var usageType: UsageType? = null
        private var customerType: CustomerType? = null
        private var emailAddress: String? = null
        private var payerId: String? = null
        private var name: Name? = null
        private var phone: PhoneWithTypeOrders? = null
        private var address: AddressVariantLzglth? = null
        private var accountId: String? = null
        private var phoneNumber: Phone? = null

        constructor()

        constructor(from: PayPalPaymentToken) {
            description = from.description
            usagePattern = from.usagePattern
            shipping = from.shipping
            permitMultiplePaymentTokens = from.permitMultiplePaymentTokens
            usageType = from.usageType
            customerType = from.customerType
            emailAddress = from.emailAddress
            payerId = from.payerId
            name = from.name
            phone = from.phone
            address = from.address
            accountId = from.accountId
            phoneNumber = from.phoneNumber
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

        override fun emailAddress(emailAddress: String?): Builder = apply {
            this.emailAddress = emailAddress
        }

        override fun payerId(payerId: String?): Builder = apply { this.payerId = payerId }

        override fun name(name: Name?): Builder = apply { this.name = name }

        override fun phone(phone: PhoneWithTypeOrders?): Builder = apply { this.phone = phone }

        override fun address(address: AddressVariantLzglth?): Builder = apply {
            this.address = address
        }

        override fun accountId(accountId: String?): Builder = apply { this.accountId = accountId }

        override fun phoneNumber(phoneNumber: Phone?): Builder = apply {
            this.phoneNumber = phoneNumber
        }

        override fun build(): PayPalPaymentToken =
            PayPalPaymentToken(
                description = description,
                usagePattern = usagePattern,
                shipping = shipping,
                permitMultiplePaymentTokens = permitMultiplePaymentTokens,
                usageType = usageType,
                customerType = customerType,
                emailAddress = emailAddress,
                payerId = payerId,
                name = name,
                phone = phone,
                address = address,
                accountId = accountId,
                phoneNumber = phoneNumber,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PayPalPaymentToken &&
                description == other.description &&
                usagePattern == other.usagePattern &&
                shipping == other.shipping &&
                permitMultiplePaymentTokens == other.permitMultiplePaymentTokens &&
                usageType == other.usageType &&
                customerType == other.customerType &&
                emailAddress == other.emailAddress &&
                payerId == other.payerId &&
                name == other.name &&
                phone == other.phone &&
                address == other.address &&
                accountId == other.accountId &&
                phoneNumber == other.phoneNumber)

    override fun hashCode(): Int =
        Objects.hash(
            description,
            usagePattern,
            shipping,
            permitMultiplePaymentTokens,
            usageType,
            customerType,
            emailAddress,
            payerId,
            name,
            phone,
            address,
            accountId,
            phoneNumber,
        )

    override fun toString(): String =
        "PayPalPaymentToken{description=$description, usagePattern=$usagePattern, shipping=$shipping, permitMultiplePaymentTokens=$permitMultiplePaymentTokens, usageType=$usageType, customerType=$customerType, emailAddress=$emailAddress, payerId=$payerId, name=$name, phone=$phone, address=$address, accountId=$accountId, phoneNumber=$phoneNumber}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PayPalPaymentToken>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
