package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.CardBrand
import com.paypalserversdk.models.enums.CardType
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The payment card used to fund a Google Pay payment. Can be a credit or debit card. */
@Serializable(with = GooglePayCard.Serializer::class)
@KeepGeneratedSerializer
class GooglePayCard
private constructor(
    /** The card holder's name as it appears on the card. */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    /** The primary account number (PAN) for the payment card. */
    @SerialName("number") @get:JvmName("number") val number: String? = null,
    /**
     * The year and month, in ISO-8601 `YYYY-MM` date format. See
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6).
     */
    @SerialName("expiry") @get:JvmName("expiry") val expiry: String? = null,
    /** The last digits of the payment card. */
    @SerialName("last_digits") @get:JvmName("lastDigits") val lastDigits: String? = null,
    /** Type of card. i.e Credit, Debit and so on. */
    @SerialName("type") @get:JvmName("type") val type: CardType? = null,
    /** The card network or brand. Applies to credit, debit, gift, and payment cards. */
    @SerialName("brand") @get:JvmName("brand") val brand: CardBrand? = null,
    /**
     * The portable international postal address. Maps to
     * [AddressValidationMetadata](https://github.com/googlei18n/libaddressinput/wiki/AddressValidationMetadata)
     * and HTML 5.1
     * [Autofilling form controls: the autocomplete attribute](https://www.w3.org/TR/html51/sec-forms.html#autofilling-form-controls-the-autocomplete-attribute).
     */
    @SerialName("billing_address")
    @get:JvmName("billingAddress")
    val billingAddress: Address? = null,
) : JsonSerializable {

    interface FinalStage {
        fun name(name: String?): FinalStage

        fun number(number: String?): FinalStage

        fun expiry(expiry: String?): FinalStage

        fun lastDigits(lastDigits: String?): FinalStage

        fun type(type: CardType?): FinalStage

        fun brand(brand: CardBrand?): FinalStage

        fun billingAddress(billingAddress: Address?): FinalStage

        fun build(): GooglePayCard
    }

    private class Builder : FinalStage {
        private var name: String? = null
        private var number: String? = null
        private var expiry: String? = null
        private var lastDigits: String? = null
        private var type: CardType? = null
        private var brand: CardBrand? = null
        private var billingAddress: Address? = null

        constructor()

        constructor(from: GooglePayCard) {
            name = from.name
            number = from.number
            expiry = from.expiry
            lastDigits = from.lastDigits
            type = from.type
            brand = from.brand
            billingAddress = from.billingAddress
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun number(number: String?): Builder = apply { this.number = number }

        override fun expiry(expiry: String?): Builder = apply { this.expiry = expiry }

        override fun lastDigits(lastDigits: String?): Builder = apply {
            this.lastDigits = lastDigits
        }

        override fun type(type: CardType?): Builder = apply { this.type = type }

        override fun brand(brand: CardBrand?): Builder = apply { this.brand = brand }

        override fun billingAddress(billingAddress: Address?): Builder = apply {
            this.billingAddress = billingAddress
        }

        override fun build(): GooglePayCard =
            GooglePayCard(
                name = name,
                number = number,
                expiry = expiry,
                lastDigits = lastDigits,
                type = type,
                brand = brand,
                billingAddress = billingAddress,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GooglePayCard &&
                name == other.name &&
                number == other.number &&
                expiry == other.expiry &&
                lastDigits == other.lastDigits &&
                type == other.type &&
                brand == other.brand &&
                billingAddress == other.billingAddress)

    override fun hashCode(): Int =
        Objects.hash(name, number, expiry, lastDigits, type, brand, billingAddress)

    override fun toString(): String =
        "GooglePayCard{name=$name, number=$number, expiry=$expiry, lastDigits=$lastDigits, type=$type, brand=$brand, billingAddress=$billingAddress}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<GooglePayCard>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
