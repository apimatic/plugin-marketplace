package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The payer information. */
@Serializable(with = PayerInformation.Serializer::class)
@KeepGeneratedSerializer
class PayerInformation
private constructor(
    /** The PayPal` customer account ID. */
    @SerialName("account_id") @get:JvmName("accountId") val accountId: String? = null,
    /**
     * The internationalized email address. Note: Up to 64 characters are allowed before and 255
     * characters are allowed after the @ sign. However, the generally accepted maximum length for
     * an email address is 254 characters. The pattern verifies that an unquoted @ sign exists.
     */
    @SerialName("email_address") @get:JvmName("emailAddress") val emailAddress: String? = null,
    /**
     * The phone number, in its canonical international
     * [E.164 numbering plan format](https://www.itu.int/rec/T-REC-E.164/en).
     */
    @SerialName("phone_number")
    @get:JvmName("phoneNumber")
    val phoneNumber: PhoneNumberWithExtension? = null,
    /** The address status of the payer. Value is either: Y. Verified. N. Not verified. */
    @SerialName("address_status") @get:JvmName("addressStatus") val addressStatus: String? = null,
    /** The status of the payer. Value is `Y` or `N`. */
    @SerialName("payer_status") @get:JvmName("payerStatus") val payerStatus: String? = null,
    /** The name of the party. */
    @SerialName("payer_name") @get:JvmName("payerName") val payerName: PayerName? = null,
    /**
     * The [two-character ISO 3166-1 code](/docs/integration/direct/rest/country-codes/) that
     * identifies the country or region. Note: The country code for Great Britain is GB and not UK
     * as used in the top-level domain names for that country. Use the `C2` country code for China
     * worldwide for comparable uncontrolled price (CUP) method, bank card, and cross-border
     * transactions.
     */
    @SerialName("country_code") @get:JvmName("countryCode") val countryCode: String? = null,
    /**
     * A simple postal address with coarse-grained fields. Do not use for an international address.
     * Use for backward compatibility only. Does not contain phone.
     */
    @SerialName("address")
    @get:JvmName("address")
    val address: SimplePostalAddressCoarseGrained? = null,
) : JsonSerializable {

    interface FinalStage {
        fun accountId(accountId: String?): FinalStage

        fun emailAddress(emailAddress: String?): FinalStage

        fun phoneNumber(phoneNumber: PhoneNumberWithExtension?): FinalStage

        fun addressStatus(addressStatus: String?): FinalStage

        fun payerStatus(payerStatus: String?): FinalStage

        fun payerName(payerName: PayerName?): FinalStage

        fun countryCode(countryCode: String?): FinalStage

        fun address(address: SimplePostalAddressCoarseGrained?): FinalStage

        fun build(): PayerInformation
    }

    private class Builder : FinalStage {
        private var accountId: String? = null
        private var emailAddress: String? = null
        private var phoneNumber: PhoneNumberWithExtension? = null
        private var addressStatus: String? = null
        private var payerStatus: String? = null
        private var payerName: PayerName? = null
        private var countryCode: String? = null
        private var address: SimplePostalAddressCoarseGrained? = null

        constructor()

        constructor(from: PayerInformation) {
            accountId = from.accountId
            emailAddress = from.emailAddress
            phoneNumber = from.phoneNumber
            addressStatus = from.addressStatus
            payerStatus = from.payerStatus
            payerName = from.payerName
            countryCode = from.countryCode
            address = from.address
        }

        override fun accountId(accountId: String?): Builder = apply { this.accountId = accountId }

        override fun emailAddress(emailAddress: String?): Builder = apply {
            this.emailAddress = emailAddress
        }

        override fun phoneNumber(phoneNumber: PhoneNumberWithExtension?): Builder = apply {
            this.phoneNumber = phoneNumber
        }

        override fun addressStatus(addressStatus: String?): Builder = apply {
            this.addressStatus = addressStatus
        }

        override fun payerStatus(payerStatus: String?): Builder = apply {
            this.payerStatus = payerStatus
        }

        override fun payerName(payerName: PayerName?): Builder = apply {
            this.payerName = payerName
        }

        override fun countryCode(countryCode: String?): Builder = apply {
            this.countryCode = countryCode
        }

        override fun address(address: SimplePostalAddressCoarseGrained?): Builder = apply {
            this.address = address
        }

        override fun build(): PayerInformation =
            PayerInformation(
                accountId = accountId,
                emailAddress = emailAddress,
                phoneNumber = phoneNumber,
                addressStatus = addressStatus,
                payerStatus = payerStatus,
                payerName = payerName,
                countryCode = countryCode,
                address = address,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PayerInformation &&
                accountId == other.accountId &&
                emailAddress == other.emailAddress &&
                phoneNumber == other.phoneNumber &&
                addressStatus == other.addressStatus &&
                payerStatus == other.payerStatus &&
                payerName == other.payerName &&
                countryCode == other.countryCode &&
                address == other.address)

    override fun hashCode(): Int =
        Objects.hash(
            accountId,
            emailAddress,
            phoneNumber,
            addressStatus,
            payerStatus,
            payerName,
            countryCode,
            address,
        )

    override fun toString(): String =
        "PayerInformation{accountId=$accountId, emailAddress=$emailAddress, phoneNumber=$phoneNumber, addressStatus=$addressStatus, payerStatus=$payerStatus, payerName=$payerName, countryCode=$countryCode, address=$address}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PayerInformation>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
