package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Information needed to pay using ApplePay. */
@Serializable(with = ApplePayPaymentObject.Serializer::class)
@KeepGeneratedSerializer
class ApplePayPaymentObject
private constructor(
    /**
     * ApplePay transaction identifier, this will be the unique identifier for this transaction
     * provided by Apple. The pattern is defined by an external party and supports Unicode.
     */
    @SerialName("id") @get:JvmName("id") val id: String? = null,
    /**
     * Encrypted ApplePay token, containing card information. This token would be base64encoded. The
     * pattern is defined by an external party and supports Unicode.
     */
    @SerialName("token") @get:JvmName("token") val token: String? = null,
    /** The full name representation like Mr J Smith. */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    /**
     * The internationalized email address. Note: Up to 64 characters are allowed before and 255
     * characters are allowed after the @ sign. However, the generally accepted maximum length for
     * an email address is 254 characters. The pattern verifies that an unquoted @ sign exists.
     */
    @SerialName("email_address") @get:JvmName("emailAddress") val emailAddress: String? = null,
    /**
     * The phone number in its canonical international
     * [E.164 numbering plan format](https://www.itu.int/rec/T-REC-E.164/en).
     */
    @SerialName("phone_number")
    @get:JvmName("phoneNumber")
    val phoneNumber: PhoneNumberOrders? = null,
    /** The Card from Apple Pay Wallet used to fund the payment. */
    @SerialName("card") @get:JvmName("card") val card: ApplePayCardResponse? = null,
    /** Additional attributes associated with the use of Apple Pay. */
    @SerialName("attributes")
    @get:JvmName("attributes")
    val attributes: ApplePayAttributesResponse? = null,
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
        fun id(id: String?): FinalStage

        fun token(token: String?): FinalStage

        fun name(name: String?): FinalStage

        fun emailAddress(emailAddress: String?): FinalStage

        fun phoneNumber(phoneNumber: PhoneNumberOrders?): FinalStage

        fun card(card: ApplePayCardResponse?): FinalStage

        fun attributes(attributes: ApplePayAttributesResponse?): FinalStage

        fun storedCredential(storedCredential: CardStoredCredential?): FinalStage

        fun build(): ApplePayPaymentObject
    }

    private class Builder : FinalStage {
        private var id: String? = null
        private var token: String? = null
        private var name: String? = null
        private var emailAddress: String? = null
        private var phoneNumber: PhoneNumberOrders? = null
        private var card: ApplePayCardResponse? = null
        private var attributes: ApplePayAttributesResponse? = null
        private var storedCredential: CardStoredCredential? = null

        constructor()

        constructor(from: ApplePayPaymentObject) {
            id = from.id
            token = from.token
            name = from.name
            emailAddress = from.emailAddress
            phoneNumber = from.phoneNumber
            card = from.card
            attributes = from.attributes
            storedCredential = from.storedCredential
        }

        override fun id(id: String?): Builder = apply { this.id = id }

        override fun token(token: String?): Builder = apply { this.token = token }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun emailAddress(emailAddress: String?): Builder = apply {
            this.emailAddress = emailAddress
        }

        override fun phoneNumber(phoneNumber: PhoneNumberOrders?): Builder = apply {
            this.phoneNumber = phoneNumber
        }

        override fun card(card: ApplePayCardResponse?): Builder = apply { this.card = card }

        override fun attributes(attributes: ApplePayAttributesResponse?): Builder = apply {
            this.attributes = attributes
        }

        override fun storedCredential(storedCredential: CardStoredCredential?): Builder = apply {
            this.storedCredential = storedCredential
        }

        override fun build(): ApplePayPaymentObject =
            ApplePayPaymentObject(
                id = id,
                token = token,
                name = name,
                emailAddress = emailAddress,
                phoneNumber = phoneNumber,
                card = card,
                attributes = attributes,
                storedCredential = storedCredential,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ApplePayPaymentObject &&
                id == other.id &&
                token == other.token &&
                name == other.name &&
                emailAddress == other.emailAddress &&
                phoneNumber == other.phoneNumber &&
                card == other.card &&
                attributes == other.attributes &&
                storedCredential == other.storedCredential)

    override fun hashCode(): Int =
        Objects.hash(id, token, name, emailAddress, phoneNumber, card, attributes, storedCredential)

    override fun toString(): String =
        "ApplePayPaymentObject{id=$id, token=$token, name=$name, emailAddress=$emailAddress, phoneNumber=$phoneNumber, card=$card, attributes=$attributes, storedCredential=$storedCredential}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ApplePayPaymentObject>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
