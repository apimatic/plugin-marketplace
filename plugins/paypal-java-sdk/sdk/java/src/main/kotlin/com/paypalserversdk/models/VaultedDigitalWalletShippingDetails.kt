package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.FulfillmentType
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The shipping details. */
@Serializable(with = VaultedDigitalWalletShippingDetails.Serializer::class)
@KeepGeneratedSerializer
class VaultedDigitalWalletShippingDetails
private constructor(
    /** The name of the party. */
    @SerialName("name") @get:JvmName("name") val name: ShippingName? = null,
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
    val phoneNumber: ShippingPhoneNumber? = null,
    /**
     * A classification for the method of purchase fulfillment (e.g shipping, in-store pickup, etc).
     * Either `type` or `options` may be present, but not both.
     */
    @SerialName("type") @get:JvmName("type") val type: FulfillmentType? = null,
    /**
     * The portable international postal address. Maps to
     * [AddressValidationMetadata](https://github.com/googlei18n/libaddressinput/wiki/AddressValidationMetadata)
     * and HTML 5.1
     * [Autofilling form controls: the autocomplete attribute](https://www.w3.org/TR/html51/sec-forms.html#autofilling-form-controls-the-autocomplete-attribute).
     */
    @SerialName("address") @get:JvmName("address") val address: Address? = null,
) : JsonSerializable {

    interface FinalStage {
        fun name(name: ShippingName?): FinalStage

        fun emailAddress(emailAddress: String?): FinalStage

        fun phoneNumber(phoneNumber: ShippingPhoneNumber?): FinalStage

        fun type(type: FulfillmentType?): FinalStage

        fun address(address: Address?): FinalStage

        fun build(): VaultedDigitalWalletShippingDetails
    }

    private class Builder : FinalStage {
        private var name: ShippingName? = null
        private var emailAddress: String? = null
        private var phoneNumber: ShippingPhoneNumber? = null
        private var type: FulfillmentType? = null
        private var address: Address? = null

        constructor()

        constructor(from: VaultedDigitalWalletShippingDetails) {
            name = from.name
            emailAddress = from.emailAddress
            phoneNumber = from.phoneNumber
            type = from.type
            address = from.address
        }

        override fun name(name: ShippingName?): Builder = apply { this.name = name }

        override fun emailAddress(emailAddress: String?): Builder = apply {
            this.emailAddress = emailAddress
        }

        override fun phoneNumber(phoneNumber: ShippingPhoneNumber?): Builder = apply {
            this.phoneNumber = phoneNumber
        }

        override fun type(type: FulfillmentType?): Builder = apply { this.type = type }

        override fun address(address: Address?): Builder = apply { this.address = address }

        override fun build(): VaultedDigitalWalletShippingDetails =
            VaultedDigitalWalletShippingDetails(
                name = name,
                emailAddress = emailAddress,
                phoneNumber = phoneNumber,
                type = type,
                address = address,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is VaultedDigitalWalletShippingDetails &&
                name == other.name &&
                emailAddress == other.emailAddress &&
                phoneNumber == other.phoneNumber &&
                type == other.type &&
                address == other.address)

    override fun hashCode(): Int = Objects.hash(name, emailAddress, phoneNumber, type, address)

    override fun toString(): String =
        "VaultedDigitalWalletShippingDetails{name=$name, emailAddress=$emailAddress, phoneNumber=$phoneNumber, type=$type, address=$address}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<VaultedDigitalWalletShippingDetails>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
