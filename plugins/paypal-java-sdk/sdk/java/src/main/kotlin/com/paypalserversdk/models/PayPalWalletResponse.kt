package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.ExperienceStatus
import com.paypalserversdk.models.enums.PayPalWalletAccountVerificationStatus
import com.paypalserversdk.models.enums.PhoneTypeOrders
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The PayPal Wallet response. */
@Serializable(with = PayPalWalletResponse.Serializer::class)
@KeepGeneratedSerializer
class PayPalWalletResponse
private constructor(
    /**
     * The internationalized email address. Note: Up to 64 characters are allowed before and 255
     * characters are allowed after the @ sign. However, the generally accepted maximum length for
     * an email address is 254 characters. The pattern verifies that an unquoted @ sign exists.
     */
    @SerialName("email_address") @get:JvmName("emailAddress") val emailAddress: String? = null,
    /**
     * The PayPal payer ID, which is a masked version of the PayPal account number intended for use
     * with third parties. The account number is reversibly encrypted and a proprietary variant of
     * Base32 is used to encode the result.
     */
    @SerialName("account_id") @get:JvmName("accountId") val accountId: String? = null,
    /**
     * The account status indicates whether the buyer has verified the financial details associated
     * with their PayPal account.
     */
    @SerialName("account_status")
    @get:JvmName("accountStatus")
    val accountStatus: PayPalWalletAccountVerificationStatus? = null,
    /** The name of the party. */
    @SerialName("name") @get:JvmName("name") val name: Name? = null,
    /** The phone type. */
    @SerialName("phone_type") @get:JvmName("phoneType") val phoneType: PhoneTypeOrders? = null,
    /**
     * The phone number in its canonical international
     * [E.164 numbering plan format](https://www.itu.int/rec/T-REC-E.164/en).
     */
    @SerialName("phone_number")
    @get:JvmName("phoneNumber")
    val phoneNumber: PhoneNumberOrders? = null,
    /**
     * The stand-alone date, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). To
     * represent special legal values, such as a date of birth, you should use dates with no
     * associated time or time-zone data. Whenever possible, use the standard `date_time` type. This
     * regular expression does not validate all dates. For example, February 31 is valid and nothing
     * is known about leap years.
     */
    @SerialName("birth_date") @get:JvmName("birthDate") val birthDate: String? = null,
    /** The business name of the PayPal account holder (populated for business accounts only) */
    @SerialName("business_name") @get:JvmName("businessName") val businessName: String? = null,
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
    /** Additional attributes associated with the use of a PayPal Wallet. */
    @SerialName("attributes")
    @get:JvmName("attributes")
    val attributes: PayPalWalletAttributesResponse? = null,
    /**
     * Provides additional details to process a payment using the PayPal wallet billing agreement or
     * a vaulted payment method that has been stored or is intended to be stored.
     */
    @SerialName("stored_credential")
    @get:JvmName("storedCredential")
    val storedCredential: PayPalWalletStoredCredential? = null,
    /**
     * This field indicates the status of PayPal's Checkout experience throughout the order
     * lifecycle. The values reflect the current stage of the checkout process.
     */
    @SerialName("experience_status")
    @get:JvmName("experienceStatus")
    val experienceStatus: ExperienceStatus? = null,
) : JsonSerializable {

    interface FinalStage {
        fun emailAddress(emailAddress: String?): FinalStage

        fun accountId(accountId: String?): FinalStage

        fun accountStatus(accountStatus: PayPalWalletAccountVerificationStatus?): FinalStage

        fun name(name: Name?): FinalStage

        fun phoneType(phoneType: PhoneTypeOrders?): FinalStage

        fun phoneNumber(phoneNumber: PhoneNumberOrders?): FinalStage

        fun birthDate(birthDate: String?): FinalStage

        fun businessName(businessName: String?): FinalStage

        fun taxInfo(taxInfo: TaxInfo?): FinalStage

        fun address(address: Address?): FinalStage

        fun attributes(attributes: PayPalWalletAttributesResponse?): FinalStage

        fun storedCredential(storedCredential: PayPalWalletStoredCredential?): FinalStage

        fun experienceStatus(experienceStatus: ExperienceStatus?): FinalStage

        fun build(): PayPalWalletResponse
    }

    private class Builder : FinalStage {
        private var emailAddress: String? = null
        private var accountId: String? = null
        private var accountStatus: PayPalWalletAccountVerificationStatus? = null
        private var name: Name? = null
        private var phoneType: PhoneTypeOrders? = null
        private var phoneNumber: PhoneNumberOrders? = null
        private var birthDate: String? = null
        private var businessName: String? = null
        private var taxInfo: TaxInfo? = null
        private var address: Address? = null
        private var attributes: PayPalWalletAttributesResponse? = null
        private var storedCredential: PayPalWalletStoredCredential? = null
        private var experienceStatus: ExperienceStatus? = null

        constructor()

        constructor(from: PayPalWalletResponse) {
            emailAddress = from.emailAddress
            accountId = from.accountId
            accountStatus = from.accountStatus
            name = from.name
            phoneType = from.phoneType
            phoneNumber = from.phoneNumber
            birthDate = from.birthDate
            businessName = from.businessName
            taxInfo = from.taxInfo
            address = from.address
            attributes = from.attributes
            storedCredential = from.storedCredential
            experienceStatus = from.experienceStatus
        }

        override fun emailAddress(emailAddress: String?): Builder = apply {
            this.emailAddress = emailAddress
        }

        override fun accountId(accountId: String?): Builder = apply { this.accountId = accountId }

        override fun accountStatus(accountStatus: PayPalWalletAccountVerificationStatus?): Builder =
            apply {
                this.accountStatus = accountStatus
            }

        override fun name(name: Name?): Builder = apply { this.name = name }

        override fun phoneType(phoneType: PhoneTypeOrders?): Builder = apply {
            this.phoneType = phoneType
        }

        override fun phoneNumber(phoneNumber: PhoneNumberOrders?): Builder = apply {
            this.phoneNumber = phoneNumber
        }

        override fun birthDate(birthDate: String?): Builder = apply { this.birthDate = birthDate }

        override fun businessName(businessName: String?): Builder = apply {
            this.businessName = businessName
        }

        override fun taxInfo(taxInfo: TaxInfo?): Builder = apply { this.taxInfo = taxInfo }

        override fun address(address: Address?): Builder = apply { this.address = address }

        override fun attributes(attributes: PayPalWalletAttributesResponse?): Builder = apply {
            this.attributes = attributes
        }

        override fun storedCredential(storedCredential: PayPalWalletStoredCredential?): Builder =
            apply {
                this.storedCredential = storedCredential
            }

        override fun experienceStatus(experienceStatus: ExperienceStatus?): Builder = apply {
            this.experienceStatus = experienceStatus
        }

        override fun build(): PayPalWalletResponse =
            PayPalWalletResponse(
                emailAddress = emailAddress,
                accountId = accountId,
                accountStatus = accountStatus,
                name = name,
                phoneType = phoneType,
                phoneNumber = phoneNumber,
                birthDate = birthDate,
                businessName = businessName,
                taxInfo = taxInfo,
                address = address,
                attributes = attributes,
                storedCredential = storedCredential,
                experienceStatus = experienceStatus,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PayPalWalletResponse &&
                emailAddress == other.emailAddress &&
                accountId == other.accountId &&
                accountStatus == other.accountStatus &&
                name == other.name &&
                phoneType == other.phoneType &&
                phoneNumber == other.phoneNumber &&
                birthDate == other.birthDate &&
                businessName == other.businessName &&
                taxInfo == other.taxInfo &&
                address == other.address &&
                attributes == other.attributes &&
                storedCredential == other.storedCredential &&
                experienceStatus == other.experienceStatus)

    override fun hashCode(): Int =
        Objects.hash(
            emailAddress,
            accountId,
            accountStatus,
            name,
            phoneType,
            phoneNumber,
            birthDate,
            businessName,
            taxInfo,
            address,
            attributes,
            storedCredential,
            experienceStatus,
        )

    override fun toString(): String =
        "PayPalWalletResponse{emailAddress=$emailAddress, accountId=$accountId, accountStatus=$accountStatus, name=$name, phoneType=$phoneType, phoneNumber=$phoneNumber, birthDate=$birthDate, businessName=$businessName, taxInfo=$taxInfo, address=$address, attributes=$attributes, storedCredential=$storedCredential, experienceStatus=$experienceStatus}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PayPalWalletResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
