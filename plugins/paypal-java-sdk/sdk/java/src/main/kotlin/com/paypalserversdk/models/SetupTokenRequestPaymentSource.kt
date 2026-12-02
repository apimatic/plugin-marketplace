package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The payment method to vault with the instrument details. */
@Serializable(with = SetupTokenRequestPaymentSource.Serializer::class)
@KeepGeneratedSerializer
class SetupTokenRequestPaymentSource
private constructor(
    /** A Resource representing a request to vault a Card. */
    @SerialName("card") @get:JvmName("card") val card: SetupTokenRequestCard? = null,
    /** A resource representing a request to vault PayPal Wallet. */
    @SerialName("paypal") @get:JvmName("paypal") val paypal: VaultPayPalWalletRequest? = null,
    /** A resource representing a request to vault Venmo. */
    @SerialName("venmo") @get:JvmName("venmo") val venmo: VaultVenmoRequest? = null,
    /** A resource representing a request to vault Apple Pay. */
    @SerialName("apple_pay") @get:JvmName("applePay") val applePay: VaultApplePayRequest? = null,
    /** The Tokenized Payment Source representing a Request to Vault a Token. */
    @SerialName("token") @get:JvmName("token") val token: VaultTokenRequest? = null,
    /** A Resource representing a request to vault a Bank used for ACH Debit. */
    @SerialName("bank") @get:JvmName("bank") val bank: BankRequest? = null,
) : JsonSerializable {

    interface FinalStage {
        fun card(card: SetupTokenRequestCard?): FinalStage

        fun paypal(paypal: VaultPayPalWalletRequest?): FinalStage

        fun venmo(venmo: VaultVenmoRequest?): FinalStage

        fun applePay(applePay: VaultApplePayRequest?): FinalStage

        fun token(token: VaultTokenRequest?): FinalStage

        fun bank(bank: BankRequest?): FinalStage

        fun build(): SetupTokenRequestPaymentSource
    }

    private class Builder : FinalStage {
        private var card: SetupTokenRequestCard? = null
        private var paypal: VaultPayPalWalletRequest? = null
        private var venmo: VaultVenmoRequest? = null
        private var applePay: VaultApplePayRequest? = null
        private var token: VaultTokenRequest? = null
        private var bank: BankRequest? = null

        constructor()

        constructor(from: SetupTokenRequestPaymentSource) {
            card = from.card
            paypal = from.paypal
            venmo = from.venmo
            applePay = from.applePay
            token = from.token
            bank = from.bank
        }

        override fun card(card: SetupTokenRequestCard?): Builder = apply { this.card = card }

        override fun paypal(paypal: VaultPayPalWalletRequest?): Builder = apply {
            this.paypal = paypal
        }

        override fun venmo(venmo: VaultVenmoRequest?): Builder = apply { this.venmo = venmo }

        override fun applePay(applePay: VaultApplePayRequest?): Builder = apply {
            this.applePay = applePay
        }

        override fun token(token: VaultTokenRequest?): Builder = apply { this.token = token }

        override fun bank(bank: BankRequest?): Builder = apply { this.bank = bank }

        override fun build(): SetupTokenRequestPaymentSource =
            SetupTokenRequestPaymentSource(
                card = card,
                paypal = paypal,
                venmo = venmo,
                applePay = applePay,
                token = token,
                bank = bank,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SetupTokenRequestPaymentSource &&
                card == other.card &&
                paypal == other.paypal &&
                venmo == other.venmo &&
                applePay == other.applePay &&
                token == other.token &&
                bank == other.bank)

    override fun hashCode(): Int = Objects.hash(card, paypal, venmo, applePay, token, bank)

    override fun toString(): String =
        "SetupTokenRequestPaymentSource{card=$card, paypal=$paypal, venmo=$venmo, applePay=$applePay, token=$token, bank=$bank}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SetupTokenRequestPaymentSource>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
