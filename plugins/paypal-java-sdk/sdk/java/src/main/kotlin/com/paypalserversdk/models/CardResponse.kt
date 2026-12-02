package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.CardBrand
import com.paypalserversdk.models.enums.CardType
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The payment card to use to fund a payment. Card can be a credit or debit card. */
@Serializable(with = CardResponse.Serializer::class)
@KeepGeneratedSerializer
class CardResponse
private constructor(
    /** The card holder's name as it appears on the card. */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    /** The last digits of the payment card. */
    @SerialName("last_digits") @get:JvmName("lastDigits") val lastDigits: String? = null,
    /** The card network or brand. Applies to credit, debit, gift, and payment cards. */
    @SerialName("brand") @get:JvmName("brand") val brand: CardBrand? = null,
    /** Array of brands or networks associated with the card. */
    @SerialName("available_networks")
    @get:JvmName("availableNetworks")
    val availableNetworks: List<CardBrand>? = null,
    /** Type of card. i.e Credit, Debit and so on. */
    @SerialName("type") @get:JvmName("type") val type: CardType? = null,
    /** Results of Authentication such as 3D Secure. */
    @SerialName("authentication_result")
    @get:JvmName("authenticationResult")
    val authenticationResult: AuthenticationResponse? = null,
    /** Additional attributes associated with the use of this card. */
    @SerialName("attributes")
    @get:JvmName("attributes")
    val attributes: CardAttributesResponse? = null,
    /** Representation of card details as received in the request. */
    @SerialName("from_request")
    @get:JvmName("fromRequest")
    val fromRequest: CardFromRequest? = null,
    /**
     * The year and month, in ISO-8601 `YYYY-MM` date format. See
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6).
     */
    @SerialName("expiry") @get:JvmName("expiry") val expiry: String? = null,
    /** Bank Identification Number (BIN) details used to fund a payment. */
    @SerialName("bin_details") @get:JvmName("binDetails") val binDetails: BinDetails? = null,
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
) : JsonSerializable {

    interface FinalStage {
        fun name(name: String?): FinalStage

        fun lastDigits(lastDigits: String?): FinalStage

        fun brand(brand: CardBrand?): FinalStage

        fun availableNetworks(availableNetworks: List<CardBrand>?): FinalStage

        fun type(type: CardType?): FinalStage

        fun authenticationResult(authenticationResult: AuthenticationResponse?): FinalStage

        fun attributes(attributes: CardAttributesResponse?): FinalStage

        fun fromRequest(fromRequest: CardFromRequest?): FinalStage

        fun expiry(expiry: String?): FinalStage

        fun binDetails(binDetails: BinDetails?): FinalStage

        fun storedCredential(storedCredential: CardStoredCredential?): FinalStage

        fun build(): CardResponse
    }

    private class Builder : FinalStage {
        private var name: String? = null
        private var lastDigits: String? = null
        private var brand: CardBrand? = null
        private var availableNetworks: List<CardBrand>? = null
        private var type: CardType? = null
        private var authenticationResult: AuthenticationResponse? = null
        private var attributes: CardAttributesResponse? = null
        private var fromRequest: CardFromRequest? = null
        private var expiry: String? = null
        private var binDetails: BinDetails? = null
        private var storedCredential: CardStoredCredential? = null

        constructor()

        constructor(from: CardResponse) {
            name = from.name
            lastDigits = from.lastDigits
            brand = from.brand
            availableNetworks = from.availableNetworks
            type = from.type
            authenticationResult = from.authenticationResult
            attributes = from.attributes
            fromRequest = from.fromRequest
            expiry = from.expiry
            binDetails = from.binDetails
            storedCredential = from.storedCredential
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun lastDigits(lastDigits: String?): Builder = apply {
            this.lastDigits = lastDigits
        }

        override fun brand(brand: CardBrand?): Builder = apply { this.brand = brand }

        override fun availableNetworks(availableNetworks: List<CardBrand>?): Builder = apply {
            this.availableNetworks = availableNetworks
        }

        override fun type(type: CardType?): Builder = apply { this.type = type }

        override fun authenticationResult(authenticationResult: AuthenticationResponse?): Builder =
            apply {
                this.authenticationResult = authenticationResult
            }

        override fun attributes(attributes: CardAttributesResponse?): Builder = apply {
            this.attributes = attributes
        }

        override fun fromRequest(fromRequest: CardFromRequest?): Builder = apply {
            this.fromRequest = fromRequest
        }

        override fun expiry(expiry: String?): Builder = apply { this.expiry = expiry }

        override fun binDetails(binDetails: BinDetails?): Builder = apply {
            this.binDetails = binDetails
        }

        override fun storedCredential(storedCredential: CardStoredCredential?): Builder = apply {
            this.storedCredential = storedCredential
        }

        override fun build(): CardResponse =
            CardResponse(
                name = name,
                lastDigits = lastDigits,
                brand = brand,
                availableNetworks =
                    availableNetworks?.let { items ->
                        Collections.unmodifiableList(ArrayList(items))
                    },
                type = type,
                authenticationResult = authenticationResult,
                attributes = attributes,
                fromRequest = fromRequest,
                expiry = expiry,
                binDetails = binDetails,
                storedCredential = storedCredential,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CardResponse &&
                name == other.name &&
                lastDigits == other.lastDigits &&
                brand == other.brand &&
                availableNetworks == other.availableNetworks &&
                type == other.type &&
                authenticationResult == other.authenticationResult &&
                attributes == other.attributes &&
                fromRequest == other.fromRequest &&
                expiry == other.expiry &&
                binDetails == other.binDetails &&
                storedCredential == other.storedCredential)

    override fun hashCode(): Int =
        Objects.hash(
            name,
            lastDigits,
            brand,
            availableNetworks,
            type,
            authenticationResult,
            attributes,
            fromRequest,
            expiry,
            binDetails,
            storedCredential,
        )

    override fun toString(): String =
        "CardResponse{name=$name, lastDigits=$lastDigits, brand=$brand, availableNetworks=$availableNetworks, type=$type, authenticationResult=$authenticationResult, attributes=$attributes, fromRequest=$fromRequest, expiry=$expiry, binDetails=$binDetails, storedCredential=$storedCredential}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<CardResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
