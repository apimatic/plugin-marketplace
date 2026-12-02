package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * The payment card to use to fund a payment. Can be a credit or debit card. Note: Passing card
 * number, cvv and expiry directly via the API requires PCI SAQ D compliance. *PayPal offers a
 * mechanism by which you do not have to take on the PCI SAQ D burden by using hosted fields - refer
 * to this Integration Guide*.
 */
@Serializable(with = CardRequest.Serializer::class)
@KeepGeneratedSerializer
class CardRequest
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
    @SerialName("attributes") @get:JvmName("attributes") val attributes: CardAttributes? = null,
    /**
     * The PayPal-generated ID for the vaulted payment source. This ID should be stored on the
     * merchant's server so the saved payment source can be used for future transactions.
     */
    @SerialName("vault_id") @get:JvmName("vaultId") val vaultId: String? = null,
    /**
     * The PayPal-generated, short-lived, one-time-use token, used to communicate payment
     * information to PayPal for transaction processing.
     */
    @SerialName("single_use_token")
    @get:JvmName("singleUseToken")
    val singleUseToken: String? = null,
    /**
     * Provides additional details to process a payment using a `card` that has been stored or is
     * intended to be stored (also referred to as stored_credential or card-on-file). Parameter
     * compatibility: `payment_type=ONE_TIME` is compatible only with `payment_initiator=CUSTOMER`.
     * `usage=FIRST` is compatible only with `payment_initiator=CUSTOMER`.
     * `previous_transaction_reference` or `previous_network_transaction_reference` is compatible
     * only with `payment_initiator=MERCHANT`. Only one of the parameters -
     * `previous_transaction_reference` and `previous_network_transaction_reference` - can be
     * present in the request.
     */
    @SerialName("stored_credential")
    @get:JvmName("storedCredential")
    val storedCredential: CardStoredCredential? = null,
    /** The Third Party Network token used to fund a payment. */
    @SerialName("network_token")
    @get:JvmName("networkToken")
    val networkToken: NetworkToken? = null,
    /** Customizes the payer experience during the 3DS Approval for payment. */
    @SerialName("experience_context")
    @get:JvmName("experienceContext")
    val experienceContext: CardExperienceContext? = null,
) : JsonSerializable {

    interface FinalStage {
        fun name(name: String?): FinalStage

        fun number(number: String?): FinalStage

        fun expiry(expiry: String?): FinalStage

        fun securityCode(securityCode: String?): FinalStage

        fun billingAddress(billingAddress: Address?): FinalStage

        fun attributes(attributes: CardAttributes?): FinalStage

        fun vaultId(vaultId: String?): FinalStage

        fun singleUseToken(singleUseToken: String?): FinalStage

        fun storedCredential(storedCredential: CardStoredCredential?): FinalStage

        fun networkToken(networkToken: NetworkToken?): FinalStage

        fun experienceContext(experienceContext: CardExperienceContext?): FinalStage

        fun build(): CardRequest
    }

    private class Builder : FinalStage {
        private var name: String? = null
        private var number: String? = null
        private var expiry: String? = null
        private var securityCode: String? = null
        private var billingAddress: Address? = null
        private var attributes: CardAttributes? = null
        private var vaultId: String? = null
        private var singleUseToken: String? = null
        private var storedCredential: CardStoredCredential? = null
        private var networkToken: NetworkToken? = null
        private var experienceContext: CardExperienceContext? = null

        constructor()

        constructor(from: CardRequest) {
            name = from.name
            number = from.number
            expiry = from.expiry
            securityCode = from.securityCode
            billingAddress = from.billingAddress
            attributes = from.attributes
            vaultId = from.vaultId
            singleUseToken = from.singleUseToken
            storedCredential = from.storedCredential
            networkToken = from.networkToken
            experienceContext = from.experienceContext
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun number(number: String?): Builder = apply { this.number = number }

        override fun expiry(expiry: String?): Builder = apply { this.expiry = expiry }

        override fun securityCode(securityCode: String?): Builder = apply {
            this.securityCode = securityCode
        }

        override fun billingAddress(billingAddress: Address?): Builder = apply {
            this.billingAddress = billingAddress
        }

        override fun attributes(attributes: CardAttributes?): Builder = apply {
            this.attributes = attributes
        }

        override fun vaultId(vaultId: String?): Builder = apply { this.vaultId = vaultId }

        override fun singleUseToken(singleUseToken: String?): Builder = apply {
            this.singleUseToken = singleUseToken
        }

        override fun storedCredential(storedCredential: CardStoredCredential?): Builder = apply {
            this.storedCredential = storedCredential
        }

        override fun networkToken(networkToken: NetworkToken?): Builder = apply {
            this.networkToken = networkToken
        }

        override fun experienceContext(experienceContext: CardExperienceContext?): Builder = apply {
            this.experienceContext = experienceContext
        }

        override fun build(): CardRequest =
            CardRequest(
                name = name,
                number = number,
                expiry = expiry,
                securityCode = securityCode,
                billingAddress = billingAddress,
                attributes = attributes,
                vaultId = vaultId,
                singleUseToken = singleUseToken,
                storedCredential = storedCredential,
                networkToken = networkToken,
                experienceContext = experienceContext,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CardRequest &&
                name == other.name &&
                number == other.number &&
                expiry == other.expiry &&
                securityCode == other.securityCode &&
                billingAddress == other.billingAddress &&
                attributes == other.attributes &&
                vaultId == other.vaultId &&
                singleUseToken == other.singleUseToken &&
                storedCredential == other.storedCredential &&
                networkToken == other.networkToken &&
                experienceContext == other.experienceContext)

    override fun hashCode(): Int =
        Objects.hash(
            name,
            number,
            expiry,
            securityCode,
            billingAddress,
            attributes,
            vaultId,
            singleUseToken,
            storedCredential,
            networkToken,
            experienceContext,
        )

    override fun toString(): String =
        "CardRequest{name=$name, number=$number, expiry=$expiry, securityCode=$securityCode, billingAddress=$billingAddress, attributes=$attributes, vaultId=$vaultId, singleUseToken=$singleUseToken, storedCredential=$storedCredential, networkToken=$networkToken, experienceContext=$experienceContext}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CardRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
