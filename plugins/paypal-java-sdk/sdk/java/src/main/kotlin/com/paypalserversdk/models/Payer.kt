package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The customer who approves and pays for the order. The customer is also known as the payer. */
@Serializable(with = Payer.Serializer::class)
@KeepGeneratedSerializer
class Payer
private constructor(
    /**
     * The internationalized email address. Note: Up to 64 characters are allowed before and 255
     * characters are allowed after the @ sign. However, the generally accepted maximum length for
     * an email address is 254 characters. The pattern verifies that an unquoted @ sign exists.
     */
    @SerialName("email_address") @get:JvmName("emailAddress") val emailAddress: String? = null,
    /** The account identifier for a PayPal account. */
    @SerialName("payer_id") @get:JvmName("payerId") val payerId: String? = null,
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
) : JsonSerializable {

    interface FinalStage {
        fun emailAddress(emailAddress: String?): FinalStage

        fun payerId(payerId: String?): FinalStage

        fun name(name: Name?): FinalStage

        fun phone(phone: PhoneWithTypeOrders?): FinalStage

        fun birthDate(birthDate: String?): FinalStage

        fun taxInfo(taxInfo: TaxInfo?): FinalStage

        fun address(address: Address?): FinalStage

        fun build(): Payer
    }

    private class Builder : FinalStage {
        private var emailAddress: String? = null
        private var payerId: String? = null
        private var name: Name? = null
        private var phone: PhoneWithTypeOrders? = null
        private var birthDate: String? = null
        private var taxInfo: TaxInfo? = null
        private var address: Address? = null

        constructor()

        constructor(from: Payer) {
            emailAddress = from.emailAddress
            payerId = from.payerId
            name = from.name
            phone = from.phone
            birthDate = from.birthDate
            taxInfo = from.taxInfo
            address = from.address
        }

        override fun emailAddress(emailAddress: String?): Builder = apply {
            this.emailAddress = emailAddress
        }

        override fun payerId(payerId: String?): Builder = apply { this.payerId = payerId }

        override fun name(name: Name?): Builder = apply { this.name = name }

        override fun phone(phone: PhoneWithTypeOrders?): Builder = apply { this.phone = phone }

        override fun birthDate(birthDate: String?): Builder = apply { this.birthDate = birthDate }

        override fun taxInfo(taxInfo: TaxInfo?): Builder = apply { this.taxInfo = taxInfo }

        override fun address(address: Address?): Builder = apply { this.address = address }

        override fun build(): Payer =
            Payer(
                emailAddress = emailAddress,
                payerId = payerId,
                name = name,
                phone = phone,
                birthDate = birthDate,
                taxInfo = taxInfo,
                address = address,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is Payer &&
                emailAddress == other.emailAddress &&
                payerId == other.payerId &&
                name == other.name &&
                phone == other.phone &&
                birthDate == other.birthDate &&
                taxInfo == other.taxInfo &&
                address == other.address)

    override fun hashCode(): Int =
        Objects.hash(emailAddress, payerId, name, phone, birthDate, taxInfo, address)

    override fun toString(): String =
        "Payer{emailAddress=$emailAddress, payerId=$payerId, name=$name, phone=$phone, birthDate=$birthDate, taxInfo=$taxInfo, address=$address}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<Payer>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
