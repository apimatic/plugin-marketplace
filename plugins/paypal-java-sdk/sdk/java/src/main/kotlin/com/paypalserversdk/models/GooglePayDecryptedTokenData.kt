package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.GooglePayAuthenticationMethod
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Details shared by Google for the merchant to be shared with PayPal. This is required to process
 * the transaction using the Google Pay payment method.
 */
@Serializable(with = GooglePayDecryptedTokenData.Serializer::class)
@KeepGeneratedSerializer
class GooglePayDecryptedTokenData
private constructor(
    /**
     * A unique ID that identifies the message in case it needs to be revoked or located at a later
     * time.
     */
    @SerialName("message_id") @get:JvmName("messageId") val messageId: String? = null,
    /**
     * Date and time at which the message expires as UTC milliseconds since epoch. Integrators
     * should reject any message that's expired.
     */
    @SerialName("message_expiration")
    @get:JvmName("messageExpiration")
    val messageExpiration: String? = null,
    /** The payment card used to fund a Google Pay payment. Can be a credit or debit card. */
    @SerialName("card") @get:JvmName("card") val card: GooglePayCard,
    /** Authentication Method which is used for the card transaction. */
    @SerialName("authentication_method")
    @get:JvmName("authenticationMethod")
    val authenticationMethod: GooglePayAuthenticationMethod,
    /**
     * Base-64 cryptographic identifier used by card schemes to validate the token verification
     * result. This is a conditionally required field if authentication_method is CRYPTOGRAM_3DS.
     */
    @SerialName("cryptogram") @get:JvmName("cryptogram") val cryptogram: String? = null,
    /**
     * Electronic Commerce Indicator may not always be present. It is only returned for tokens on
     * the Visa card network. This value is passed through in the payment authorization request.
     */
    @SerialName("eci_indicator") @get:JvmName("eciIndicator") val eciIndicator: String? = null,
) : JsonSerializable {

    /** The type of the payment credential. Currently, only CARD is supported. */
    @SerialName("payment_method")
    @EncodeDefault
    @get:JvmName("paymentMethod")
    val paymentMethod: String = "CARD"

    interface CardStage {
        fun card(card: GooglePayCard): AuthenticationMethodStage
    }

    interface AuthenticationMethodStage {
        fun authenticationMethod(authenticationMethod: GooglePayAuthenticationMethod): FinalStage
    }

    interface FinalStage {
        fun messageId(messageId: String?): FinalStage

        fun messageExpiration(messageExpiration: String?): FinalStage

        fun card(card: GooglePayCard): FinalStage

        fun authenticationMethod(authenticationMethod: GooglePayAuthenticationMethod): FinalStage

        fun cryptogram(cryptogram: String?): FinalStage

        fun eciIndicator(eciIndicator: String?): FinalStage

        fun build(): GooglePayDecryptedTokenData
    }

    private class Builder : CardStage, AuthenticationMethodStage, FinalStage {
        private var messageId: String? = null
        private var messageExpiration: String? = null
        private var card: GooglePayCard? = null
        private var authenticationMethod: GooglePayAuthenticationMethod? = null
        private var cryptogram: String? = null
        private var eciIndicator: String? = null

        constructor()

        constructor(from: GooglePayDecryptedTokenData) {
            messageId = from.messageId
            messageExpiration = from.messageExpiration
            card = from.card
            authenticationMethod = from.authenticationMethod
            cryptogram = from.cryptogram
            eciIndicator = from.eciIndicator
        }

        override fun messageId(messageId: String?): Builder = apply { this.messageId = messageId }

        override fun messageExpiration(messageExpiration: String?): Builder = apply {
            this.messageExpiration = messageExpiration
        }

        override fun card(card: GooglePayCard): Builder = apply { this.card = card }

        override fun authenticationMethod(
            authenticationMethod: GooglePayAuthenticationMethod
        ): Builder = apply { this.authenticationMethod = authenticationMethod }

        override fun cryptogram(cryptogram: String?): Builder = apply {
            this.cryptogram = cryptogram
        }

        override fun eciIndicator(eciIndicator: String?): Builder = apply {
            this.eciIndicator = eciIndicator
        }

        override fun build(): GooglePayDecryptedTokenData =
            GooglePayDecryptedTokenData(
                messageId = messageId,
                messageExpiration = messageExpiration,
                card = checkNotNull(card) { "card is required" },
                authenticationMethod =
                    checkNotNull(authenticationMethod) { "authenticationMethod is required" },
                cryptogram = cryptogram,
                eciIndicator = eciIndicator,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GooglePayDecryptedTokenData &&
                messageId == other.messageId &&
                messageExpiration == other.messageExpiration &&
                card == other.card &&
                authenticationMethod == other.authenticationMethod &&
                cryptogram == other.cryptogram &&
                eciIndicator == other.eciIndicator)

    override fun hashCode(): Int =
        Objects.hash(
            messageId,
            messageExpiration,
            card,
            authenticationMethod,
            cryptogram,
            eciIndicator,
        )

    override fun toString(): String =
        "GooglePayDecryptedTokenData{messageId=$messageId, messageExpiration=$messageExpiration, paymentMethod=$paymentMethod, card=$card, authenticationMethod=$authenticationMethod, cryptogram=$cryptogram, eciIndicator=$eciIndicator}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<GooglePayDecryptedTokenData>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CardStage = Builder()
    }
}
