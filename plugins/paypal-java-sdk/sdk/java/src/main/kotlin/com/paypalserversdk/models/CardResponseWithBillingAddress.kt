package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The payment card used to fund the payment. Card can be a credit or debit card. */
@Serializable(with = CardResponseWithBillingAddress.Serializer::class)
@KeepGeneratedSerializer
class CardResponseWithBillingAddress
private constructor(
    /** The card holder's name as it appears on the card. */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    /**
     * The portable international postal address. Maps to
     * [AddressValidationMetadata](https://github.com/googlei18n/libaddressinput/wiki/AddressValidationMetadata)
     * and HTML 5.1
     * [Autofilling form controls: the autocomplete attribute](https://www.w3.org/TR/html51/sec-forms.html#autofilling-form-controls-the-autocomplete-attribute).
     */
    @SerialName("billing_address")
    @get:JvmName("billingAddress")
    val billingAddress: Address? = null,
    /**
     * The year and month, in ISO-8601 `YYYY-MM` date format. See
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6).
     */
    @SerialName("expiry") @get:JvmName("expiry") val expiry: String? = null,
    /**
     * The [three-character ISO-4217 currency code](/api/rest/reference/currency-codes/) that
     * identifies the currency.
     */
    @SerialName("currency_code") @get:JvmName("currencyCode") val currencyCode: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun name(name: String?): FinalStage

        fun billingAddress(billingAddress: Address?): FinalStage

        fun expiry(expiry: String?): FinalStage

        fun currencyCode(currencyCode: String?): FinalStage

        fun build(): CardResponseWithBillingAddress
    }

    private class Builder : FinalStage {
        private var name: String? = null
        private var billingAddress: Address? = null
        private var expiry: String? = null
        private var currencyCode: String? = null

        constructor()

        constructor(from: CardResponseWithBillingAddress) {
            name = from.name
            billingAddress = from.billingAddress
            expiry = from.expiry
            currencyCode = from.currencyCode
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun billingAddress(billingAddress: Address?): Builder = apply {
            this.billingAddress = billingAddress
        }

        override fun expiry(expiry: String?): Builder = apply { this.expiry = expiry }

        override fun currencyCode(currencyCode: String?): Builder = apply {
            this.currencyCode = currencyCode
        }

        override fun build(): CardResponseWithBillingAddress =
            CardResponseWithBillingAddress(
                name = name,
                billingAddress = billingAddress,
                expiry = expiry,
                currencyCode = currencyCode,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CardResponseWithBillingAddress &&
                name == other.name &&
                billingAddress == other.billingAddress &&
                expiry == other.expiry &&
                currencyCode == other.currencyCode)

    override fun hashCode(): Int = Objects.hash(name, billingAddress, expiry, currencyCode)

    override fun toString(): String =
        "CardResponseWithBillingAddress{name=$name, billingAddress=$billingAddress, expiry=$expiry, currencyCode=$currencyCode}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CardResponseWithBillingAddress>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
