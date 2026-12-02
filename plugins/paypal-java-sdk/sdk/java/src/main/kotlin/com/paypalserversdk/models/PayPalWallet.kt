package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** A resource that identifies a PayPal Wallet is used for payment. */
@Serializable(with = PayPalWallet.Serializer::class)
@KeepGeneratedSerializer
class PayPalWallet
private constructor(
    /**
     * The PayPal-generated ID for the vaulted payment source. This ID should be stored on the
     * merchant's server so the saved payment source can be used for future transactions.
     */
    @SerialName("vault_id") @get:JvmName("vaultId") val vaultId: String? = null,
    /**
     * The internationalized email address. Note: Up to 64 characters are allowed before and 255
     * characters are allowed after the @ sign. However, the generally accepted maximum length for
     * an email address is 254 characters. The pattern verifies that an unquoted @ sign exists.
     */
    @SerialName("email_address") @get:JvmName("emailAddress") val emailAddress: String? = null,
    /** The name of the party. */
    @SerialName("name") @get:JvmName("name") val name: Name? = null,
    /** The phone information. */
    @SerialName("phone") @get:JvmName("phone") val phone: PhoneWithTypeOrders? = null,
    /**
     * The stand-alone date, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). To
     * represent special legal values, such as a date of birth, you should use dates with no
     * associated time or time-zone data. Whenever possible, use the standard `date_time` type. This
     * regular expression does not validate all dates. For example, February 31 is valid and nothing
     * is known about leap years.
     */
    @SerialName("birth_date") @get:JvmName("birthDate") val birthDate: String? = null,
    /**
     * The tax ID of the customer. The customer is also known as the payer. Both `tax_id` and
     * `tax_id_type` are required.
     */
    @SerialName("tax_info") @get:JvmName("taxInfo") val taxInfo: TaxInfo? = null,
    /**
     * The portable international postal address. Maps to
     * [AddressValidationMetadata](https://github.com/googlei18n/libaddressinput/wiki/AddressValidationMetadata)
     * and HTML 5.1
     * [Autofilling form controls: the autocomplete attribute](https://www.w3.org/TR/html51/sec-forms.html#autofilling-form-controls-the-autocomplete-attribute).
     */
    @SerialName("address") @get:JvmName("address") val address: Address? = null,
    /** Additional attributes associated with the use of this PayPal Wallet. */
    @SerialName("attributes")
    @get:JvmName("attributes")
    val attributes: PayPalWalletAttributes? = null,
    /**
     * Customizes the payer experience during the approval process for payment with PayPal. Note:
     * Partners and Marketplaces might configure brand_name and shipping_preference during partner
     * account setup, which overrides the request values.
     */
    @SerialName("experience_context")
    @get:JvmName("experienceContext")
    val experienceContext: PayPalWalletExperienceContext? = null,
    /**
     * The PayPal billing agreement ID. References an approved recurring payment for goods or
     * services.
     */
    @SerialName("billing_agreement_id")
    @get:JvmName("billingAgreementId")
    val billingAgreementId: String? = null,
    /**
     * Provides additional details to process a payment using the PayPal wallet billing agreement or
     * a vaulted payment method that has been stored or is intended to be stored.
     */
    @SerialName("stored_credential")
    @get:JvmName("storedCredential")
    val storedCredential: PayPalWalletStoredCredential? = null,
) : JsonSerializable {

    interface FinalStage {
        fun vaultId(vaultId: String?): FinalStage

        fun emailAddress(emailAddress: String?): FinalStage

        fun name(name: Name?): FinalStage

        fun phone(phone: PhoneWithTypeOrders?): FinalStage

        fun birthDate(birthDate: String?): FinalStage

        fun taxInfo(taxInfo: TaxInfo?): FinalStage

        fun address(address: Address?): FinalStage

        fun attributes(attributes: PayPalWalletAttributes?): FinalStage

        fun experienceContext(experienceContext: PayPalWalletExperienceContext?): FinalStage

        fun billingAgreementId(billingAgreementId: String?): FinalStage

        fun storedCredential(storedCredential: PayPalWalletStoredCredential?): FinalStage

        fun build(): PayPalWallet
    }

    private class Builder : FinalStage {
        private var vaultId: String? = null
        private var emailAddress: String? = null
        private var name: Name? = null
        private var phone: PhoneWithTypeOrders? = null
        private var birthDate: String? = null
        private var taxInfo: TaxInfo? = null
        private var address: Address? = null
        private var attributes: PayPalWalletAttributes? = null
        private var experienceContext: PayPalWalletExperienceContext? = null
        private var billingAgreementId: String? = null
        private var storedCredential: PayPalWalletStoredCredential? = null

        constructor()

        constructor(from: PayPalWallet) {
            vaultId = from.vaultId
            emailAddress = from.emailAddress
            name = from.name
            phone = from.phone
            birthDate = from.birthDate
            taxInfo = from.taxInfo
            address = from.address
            attributes = from.attributes
            experienceContext = from.experienceContext
            billingAgreementId = from.billingAgreementId
            storedCredential = from.storedCredential
        }

        override fun vaultId(vaultId: String?): Builder = apply { this.vaultId = vaultId }

        override fun emailAddress(emailAddress: String?): Builder = apply {
            this.emailAddress = emailAddress
        }

        override fun name(name: Name?): Builder = apply { this.name = name }

        override fun phone(phone: PhoneWithTypeOrders?): Builder = apply { this.phone = phone }

        override fun birthDate(birthDate: String?): Builder = apply { this.birthDate = birthDate }

        override fun taxInfo(taxInfo: TaxInfo?): Builder = apply { this.taxInfo = taxInfo }

        override fun address(address: Address?): Builder = apply { this.address = address }

        override fun attributes(attributes: PayPalWalletAttributes?): Builder = apply {
            this.attributes = attributes
        }

        override fun experienceContext(experienceContext: PayPalWalletExperienceContext?): Builder =
            apply {
                this.experienceContext = experienceContext
            }

        override fun billingAgreementId(billingAgreementId: String?): Builder = apply {
            this.billingAgreementId = billingAgreementId
        }

        override fun storedCredential(storedCredential: PayPalWalletStoredCredential?): Builder =
            apply {
                this.storedCredential = storedCredential
            }

        override fun build(): PayPalWallet =
            PayPalWallet(
                vaultId = vaultId,
                emailAddress = emailAddress,
                name = name,
                phone = phone,
                birthDate = birthDate,
                taxInfo = taxInfo,
                address = address,
                attributes = attributes,
                experienceContext = experienceContext,
                billingAgreementId = billingAgreementId,
                storedCredential = storedCredential,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PayPalWallet &&
                vaultId == other.vaultId &&
                emailAddress == other.emailAddress &&
                name == other.name &&
                phone == other.phone &&
                birthDate == other.birthDate &&
                taxInfo == other.taxInfo &&
                address == other.address &&
                attributes == other.attributes &&
                experienceContext == other.experienceContext &&
                billingAgreementId == other.billingAgreementId &&
                storedCredential == other.storedCredential)

    override fun hashCode(): Int =
        Objects.hash(
            vaultId,
            emailAddress,
            name,
            phone,
            birthDate,
            taxInfo,
            address,
            attributes,
            experienceContext,
            billingAgreementId,
            storedCredential,
        )

    override fun toString(): String =
        "PayPalWallet{vaultId=$vaultId, emailAddress=$emailAddress, name=$name, phone=$phone, birthDate=$birthDate, taxInfo=$taxInfo, address=$address, attributes=$attributes, experienceContext=$experienceContext, billingAgreementId=$billingAgreementId, storedCredential=$storedCredential}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PayPalWallet>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
