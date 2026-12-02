package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Google Pay Wallet payment data. */
@Serializable(with = GooglePayWalletResponse.Serializer::class)
@KeepGeneratedSerializer
class GooglePayWalletResponse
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
    /**
     * The payment card to use to fund a Google Pay payment response. Can be a credit or debit card.
     */
    @SerialName("card") @get:JvmName("card") val card: GooglePayCardResponse? = null,
) : JsonSerializable {

    interface FinalStage {
        fun name(name: String?): FinalStage

        fun emailAddress(emailAddress: String?): FinalStage

        fun phoneNumber(phoneNumber: PhoneNumberWithCountryCodeOrders?): FinalStage

        fun card(card: GooglePayCardResponse?): FinalStage

        fun build(): GooglePayWalletResponse
    }

    private class Builder : FinalStage {
        private var name: String? = null
        private var emailAddress: String? = null
        private var phoneNumber: PhoneNumberWithCountryCodeOrders? = null
        private var card: GooglePayCardResponse? = null

        constructor()

        constructor(from: GooglePayWalletResponse) {
            name = from.name
            emailAddress = from.emailAddress
            phoneNumber = from.phoneNumber
            card = from.card
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun emailAddress(emailAddress: String?): Builder = apply {
            this.emailAddress = emailAddress
        }

        override fun phoneNumber(phoneNumber: PhoneNumberWithCountryCodeOrders?): Builder = apply {
            this.phoneNumber = phoneNumber
        }

        override fun card(card: GooglePayCardResponse?): Builder = apply { this.card = card }

        override fun build(): GooglePayWalletResponse =
            GooglePayWalletResponse(
                name = name,
                emailAddress = emailAddress,
                phoneNumber = phoneNumber,
                card = card,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GooglePayWalletResponse &&
                name == other.name &&
                emailAddress == other.emailAddress &&
                phoneNumber == other.phoneNumber &&
                card == other.card)

    override fun hashCode(): Int = Objects.hash(name, emailAddress, phoneNumber, card)

    override fun toString(): String =
        "GooglePayWalletResponse{name=$name, emailAddress=$emailAddress, phoneNumber=$phoneNumber, card=$card}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<GooglePayWalletResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
