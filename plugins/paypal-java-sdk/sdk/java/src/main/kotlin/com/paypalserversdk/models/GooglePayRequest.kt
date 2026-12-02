package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Information needed to pay using Google Pay. */
@Serializable(with = GooglePayRequest.Serializer::class)
@KeepGeneratedSerializer
class GooglePayRequest
private constructor(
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
    val phoneNumber: PhoneNumberWithCountryCodeOrders? = null,
    /** The payment card used to fund a Google Pay payment. Can be a credit or debit card. */
    @SerialName("card") @get:JvmName("card") val card: GooglePayRequestCard? = null,
    /**
     * Details shared by Google for the merchant to be shared with PayPal. This is required to
     * process the transaction using the Google Pay payment method.
     */
    @SerialName("decrypted_token")
    @get:JvmName("decryptedToken")
    val decryptedToken: GooglePayDecryptedTokenData? = null,
    /**
     * Information about cardholder possession validation and cardholder identification and
     * verifications (ID&V).
     */
    @SerialName("assurance_details")
    @get:JvmName("assuranceDetails")
    val assuranceDetails: AssuranceDetails? = null,
    /** Customizes the payer experience during the approval process for the payment. */
    @SerialName("experience_context")
    @get:JvmName("experienceContext")
    val experienceContext: GooglePayExperienceContext? = null,
) : JsonSerializable {

    interface FinalStage {
        fun name(name: String?): FinalStage

        fun emailAddress(emailAddress: String?): FinalStage

        fun phoneNumber(phoneNumber: PhoneNumberWithCountryCodeOrders?): FinalStage

        fun card(card: GooglePayRequestCard?): FinalStage

        fun decryptedToken(decryptedToken: GooglePayDecryptedTokenData?): FinalStage

        fun assuranceDetails(assuranceDetails: AssuranceDetails?): FinalStage

        fun experienceContext(experienceContext: GooglePayExperienceContext?): FinalStage

        fun build(): GooglePayRequest
    }

    private class Builder : FinalStage {
        private var name: String? = null
        private var emailAddress: String? = null
        private var phoneNumber: PhoneNumberWithCountryCodeOrders? = null
        private var card: GooglePayRequestCard? = null
        private var decryptedToken: GooglePayDecryptedTokenData? = null
        private var assuranceDetails: AssuranceDetails? = null
        private var experienceContext: GooglePayExperienceContext? = null

        constructor()

        constructor(from: GooglePayRequest) {
            name = from.name
            emailAddress = from.emailAddress
            phoneNumber = from.phoneNumber
            card = from.card
            decryptedToken = from.decryptedToken
            assuranceDetails = from.assuranceDetails
            experienceContext = from.experienceContext
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun emailAddress(emailAddress: String?): Builder = apply {
            this.emailAddress = emailAddress
        }

        override fun phoneNumber(phoneNumber: PhoneNumberWithCountryCodeOrders?): Builder = apply {
            this.phoneNumber = phoneNumber
        }

        override fun card(card: GooglePayRequestCard?): Builder = apply { this.card = card }

        override fun decryptedToken(decryptedToken: GooglePayDecryptedTokenData?): Builder = apply {
            this.decryptedToken = decryptedToken
        }

        override fun assuranceDetails(assuranceDetails: AssuranceDetails?): Builder = apply {
            this.assuranceDetails = assuranceDetails
        }

        override fun experienceContext(experienceContext: GooglePayExperienceContext?): Builder =
            apply {
                this.experienceContext = experienceContext
            }

        override fun build(): GooglePayRequest =
            GooglePayRequest(
                name = name,
                emailAddress = emailAddress,
                phoneNumber = phoneNumber,
                card = card,
                decryptedToken = decryptedToken,
                assuranceDetails = assuranceDetails,
                experienceContext = experienceContext,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GooglePayRequest &&
                name == other.name &&
                emailAddress == other.emailAddress &&
                phoneNumber == other.phoneNumber &&
                card == other.card &&
                decryptedToken == other.decryptedToken &&
                assuranceDetails == other.assuranceDetails &&
                experienceContext == other.experienceContext)

    override fun hashCode(): Int =
        Objects.hash(
            name,
            emailAddress,
            phoneNumber,
            card,
            decryptedToken,
            assuranceDetails,
            experienceContext,
        )

    override fun toString(): String =
        "GooglePayRequest{name=$name, emailAddress=$emailAddress, phoneNumber=$phoneNumber, card=$card, decryptedToken=$decryptedToken, assuranceDetails=$assuranceDetails, experienceContext=$experienceContext}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<GooglePayRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
