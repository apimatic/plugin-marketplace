package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.ReturnFlow
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Venmo wallet response. */
@Serializable(with = VenmoWalletResponse.Serializer::class)
@KeepGeneratedSerializer
class VenmoWalletResponse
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
    /** The Venmo user name chosen by the user, also know as a Venmo handle. */
    @SerialName("user_name") @get:JvmName("userName") val userName: String? = null,
    /** The name of the party. */
    @SerialName("name") @get:JvmName("name") val name: Name? = null,
    /**
     * The phone number in its canonical international
     * [E.164 numbering plan format](https://www.itu.int/rec/T-REC-E.164/en).
     */
    @SerialName("phone_number")
    @get:JvmName("phoneNumber")
    val phoneNumber: PhoneNumberOrders? = null,
    /**
     * The portable international postal address. Maps to
     * [AddressValidationMetadata](https://github.com/googlei18n/libaddressinput/wiki/AddressValidationMetadata)
     * and HTML 5.1
     * [Autofilling form controls: the autocomplete attribute](https://www.w3.org/TR/html51/sec-forms.html#autofilling-form-controls-the-autocomplete-attribute).
     */
    @SerialName("address") @get:JvmName("address") val address: Address? = null,
    /**
     * Merchant preference on how the buyer can navigate back to merchant website post approving the
     * transaction on the Venmo App.
     */
    @SerialName("return_flow")
    @EncodeDefault
    @get:JvmName("returnFlow")
    val returnFlow: ReturnFlow = ReturnFlow.AUTO,
    /** Additional attributes associated with the use of a Venmo Wallet. */
    @SerialName("attributes")
    @get:JvmName("attributes")
    val attributes: VenmoWalletAttributesResponse? = null,
) : JsonSerializable {

    interface FinalStage {
        fun emailAddress(emailAddress: String?): FinalStage

        fun accountId(accountId: String?): FinalStage

        fun userName(userName: String?): FinalStage

        fun name(name: Name?): FinalStage

        fun phoneNumber(phoneNumber: PhoneNumberOrders?): FinalStage

        fun address(address: Address?): FinalStage

        fun returnFlow(returnFlow: ReturnFlow): FinalStage

        fun attributes(attributes: VenmoWalletAttributesResponse?): FinalStage

        fun build(): VenmoWalletResponse
    }

    private class Builder : FinalStage {
        private var emailAddress: String? = null
        private var accountId: String? = null
        private var userName: String? = null
        private var name: Name? = null
        private var phoneNumber: PhoneNumberOrders? = null
        private var address: Address? = null
        private var returnFlow: ReturnFlow = ReturnFlow.AUTO
        private var attributes: VenmoWalletAttributesResponse? = null

        constructor()

        constructor(from: VenmoWalletResponse) {
            emailAddress = from.emailAddress
            accountId = from.accountId
            userName = from.userName
            name = from.name
            phoneNumber = from.phoneNumber
            address = from.address
            returnFlow = from.returnFlow
            attributes = from.attributes
        }

        override fun emailAddress(emailAddress: String?): Builder = apply {
            this.emailAddress = emailAddress
        }

        override fun accountId(accountId: String?): Builder = apply { this.accountId = accountId }

        override fun userName(userName: String?): Builder = apply { this.userName = userName }

        override fun name(name: Name?): Builder = apply { this.name = name }

        override fun phoneNumber(phoneNumber: PhoneNumberOrders?): Builder = apply {
            this.phoneNumber = phoneNumber
        }

        override fun address(address: Address?): Builder = apply { this.address = address }

        override fun returnFlow(returnFlow: ReturnFlow): Builder = apply {
            this.returnFlow = returnFlow
        }

        override fun attributes(attributes: VenmoWalletAttributesResponse?): Builder = apply {
            this.attributes = attributes
        }

        override fun build(): VenmoWalletResponse =
            VenmoWalletResponse(
                emailAddress = emailAddress,
                accountId = accountId,
                userName = userName,
                name = name,
                phoneNumber = phoneNumber,
                address = address,
                returnFlow = returnFlow,
                attributes = attributes,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is VenmoWalletResponse &&
                emailAddress == other.emailAddress &&
                accountId == other.accountId &&
                userName == other.userName &&
                name == other.name &&
                phoneNumber == other.phoneNumber &&
                address == other.address &&
                returnFlow == other.returnFlow &&
                attributes == other.attributes)

    override fun hashCode(): Int =
        Objects.hash(
            emailAddress,
            accountId,
            userName,
            name,
            phoneNumber,
            address,
            returnFlow,
            attributes,
        )

    override fun toString(): String =
        "VenmoWalletResponse{emailAddress=$emailAddress, accountId=$accountId, userName=$userName, name=$name, phoneNumber=$phoneNumber, address=$address, returnFlow=$returnFlow, attributes=$attributes}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<VenmoWalletResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
