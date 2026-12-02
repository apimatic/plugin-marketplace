package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.CardType
import com.paypalserversdk.models.enums.SubscriptionsCardBrand
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The payment card to use to fund a payment. Can be a credit or debit card. */
@Serializable(with = SubscriptionCardRequest.Serializer::class)
@KeepGeneratedSerializer
class SubscriptionCardRequest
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
    /**
     * The three- or four-digit security code of the card. Also known as the CVV, CVC, CVN, CVE, or
     * CID. This parameter cannot be present in the request when `payment_initiator=MERCHANT`.
     */
    @SerialName("security_code") @get:JvmName("securityCode") val securityCode: String? = null,
    /** Type of card. i.e Credit, Debit and so on. */
    @SerialName("type") @get:JvmName("type") val type: CardType? = null,
    /** The card network or brand. Applies to credit, debit, gift, and payment cards. */
    @SerialName("brand") @get:JvmName("brand") val brand: SubscriptionsCardBrand? = null,
    /**
     * The portable international postal address. Maps to
     * [AddressValidationMetadata](https://github.com/googlei18n/libaddressinput/wiki/AddressValidationMetadata)
     * and HTML 5.1
     * [Autofilling form controls: the autocomplete attribute](https://www.w3.org/TR/html51/sec-forms.html#autofilling-form-controls-the-autocomplete-attribute).
     */
    @SerialName("billing_address")
    @get:JvmName("billingAddress")
    val billingAddress: Address? = null,
    /** Additional attributes associated with the use of this card. */
    @SerialName("attributes")
    @get:JvmName("attributes")
    val attributes: SubscriptionsCardAttributes? = null,
) : JsonSerializable {

    interface FinalStage {
        fun name(name: String?): FinalStage

        fun number(number: String?): FinalStage

        fun expiry(expiry: String?): FinalStage

        fun securityCode(securityCode: String?): FinalStage

        fun type(type: CardType?): FinalStage

        fun brand(brand: SubscriptionsCardBrand?): FinalStage

        fun billingAddress(billingAddress: Address?): FinalStage

        fun attributes(attributes: SubscriptionsCardAttributes?): FinalStage

        fun build(): SubscriptionCardRequest
    }

    private class Builder : FinalStage {
        private var name: String? = null
        private var number: String? = null
        private var expiry: String? = null
        private var securityCode: String? = null
        private var type: CardType? = null
        private var brand: SubscriptionsCardBrand? = null
        private var billingAddress: Address? = null
        private var attributes: SubscriptionsCardAttributes? = null

        constructor()

        constructor(from: SubscriptionCardRequest) {
            name = from.name
            number = from.number
            expiry = from.expiry
            securityCode = from.securityCode
            type = from.type
            brand = from.brand
            billingAddress = from.billingAddress
            attributes = from.attributes
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun number(number: String?): Builder = apply { this.number = number }

        override fun expiry(expiry: String?): Builder = apply { this.expiry = expiry }

        override fun securityCode(securityCode: String?): Builder = apply {
            this.securityCode = securityCode
        }

        override fun type(type: CardType?): Builder = apply { this.type = type }

        override fun brand(brand: SubscriptionsCardBrand?): Builder = apply { this.brand = brand }

        override fun billingAddress(billingAddress: Address?): Builder = apply {
            this.billingAddress = billingAddress
        }

        override fun attributes(attributes: SubscriptionsCardAttributes?): Builder = apply {
            this.attributes = attributes
        }

        override fun build(): SubscriptionCardRequest =
            SubscriptionCardRequest(
                name = name,
                number = number,
                expiry = expiry,
                securityCode = securityCode,
                type = type,
                brand = brand,
                billingAddress = billingAddress,
                attributes = attributes,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SubscriptionCardRequest &&
                name == other.name &&
                number == other.number &&
                expiry == other.expiry &&
                securityCode == other.securityCode &&
                type == other.type &&
                brand == other.brand &&
                billingAddress == other.billingAddress &&
                attributes == other.attributes)

    override fun hashCode(): Int =
        Objects.hash(name, number, expiry, securityCode, type, brand, billingAddress, attributes)

    override fun toString(): String =
        "SubscriptionCardRequest{name=$name, number=$number, expiry=$expiry, securityCode=$securityCode, type=$type, brand=$brand, billingAddress=$billingAddress, attributes=$attributes}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SubscriptionCardRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
