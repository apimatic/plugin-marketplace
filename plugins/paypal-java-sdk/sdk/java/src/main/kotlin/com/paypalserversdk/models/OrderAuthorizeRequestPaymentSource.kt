package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The payment source definition. */
@Serializable(with = OrderAuthorizeRequestPaymentSource.Serializer::class)
@KeepGeneratedSerializer
class OrderAuthorizeRequestPaymentSource
private constructor(
    /**
     * The payment card to use to fund a payment. Can be a credit or debit card. Note: Passing card
     * number, cvv and expiry directly via the API requires PCI SAQ D compliance. *PayPal offers a
     * mechanism by which you do not have to take on the PCI SAQ D burden by using hosted fields -
     * refer to this Integration Guide*.
     */
    @SerialName("card") @get:JvmName("card") val card: CardRequest? = null,
    /** The tokenized payment source to fund a payment. */
    @SerialName("token") @get:JvmName("token") val token: Token? = null,
    /** A resource that identifies a PayPal Wallet is used for payment. */
    @SerialName("paypal") @get:JvmName("paypal") val paypal: PayPalWallet? = null,
    /** Information needed to pay using ApplePay. */
    @SerialName("apple_pay") @get:JvmName("applePay") val applePay: ApplePayRequest? = null,
    /** Information needed to pay using Google Pay. */
    @SerialName("google_pay") @get:JvmName("googlePay") val googlePay: GooglePayRequest? = null,
    /** Information needed to pay using Venmo. */
    @SerialName("venmo") @get:JvmName("venmo") val venmo: VenmoWalletRequest? = null,
) : JsonSerializable {

    interface FinalStage {
        fun card(card: CardRequest?): FinalStage

        fun token(token: Token?): FinalStage

        fun paypal(paypal: PayPalWallet?): FinalStage

        fun applePay(applePay: ApplePayRequest?): FinalStage

        fun googlePay(googlePay: GooglePayRequest?): FinalStage

        fun venmo(venmo: VenmoWalletRequest?): FinalStage

        fun build(): OrderAuthorizeRequestPaymentSource
    }

    private class Builder : FinalStage {
        private var card: CardRequest? = null
        private var token: Token? = null
        private var paypal: PayPalWallet? = null
        private var applePay: ApplePayRequest? = null
        private var googlePay: GooglePayRequest? = null
        private var venmo: VenmoWalletRequest? = null

        constructor()

        constructor(from: OrderAuthorizeRequestPaymentSource) {
            card = from.card
            token = from.token
            paypal = from.paypal
            applePay = from.applePay
            googlePay = from.googlePay
            venmo = from.venmo
        }

        override fun card(card: CardRequest?): Builder = apply { this.card = card }

        override fun token(token: Token?): Builder = apply { this.token = token }

        override fun paypal(paypal: PayPalWallet?): Builder = apply { this.paypal = paypal }

        override fun applePay(applePay: ApplePayRequest?): Builder = apply {
            this.applePay = applePay
        }

        override fun googlePay(googlePay: GooglePayRequest?): Builder = apply {
            this.googlePay = googlePay
        }

        override fun venmo(venmo: VenmoWalletRequest?): Builder = apply { this.venmo = venmo }

        override fun build(): OrderAuthorizeRequestPaymentSource =
            OrderAuthorizeRequestPaymentSource(
                card = card,
                token = token,
                paypal = paypal,
                applePay = applePay,
                googlePay = googlePay,
                venmo = venmo,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is OrderAuthorizeRequestPaymentSource &&
                card == other.card &&
                token == other.token &&
                paypal == other.paypal &&
                applePay == other.applePay &&
                googlePay == other.googlePay &&
                venmo == other.venmo)

    override fun hashCode(): Int = Objects.hash(card, token, paypal, applePay, googlePay, venmo)

    override fun toString(): String =
        "OrderAuthorizeRequestPaymentSource{card=$card, token=$token, paypal=$paypal, applePay=$applePay, googlePay=$googlePay, venmo=$venmo}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<OrderAuthorizeRequestPaymentSource>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
