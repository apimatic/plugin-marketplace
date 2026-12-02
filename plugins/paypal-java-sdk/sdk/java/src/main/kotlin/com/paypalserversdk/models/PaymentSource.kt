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
@Serializable(with = PaymentSource.Serializer::class)
@KeepGeneratedSerializer
class PaymentSource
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
    /** Information needed to pay using Bancontact. */
    @SerialName("bancontact")
    @get:JvmName("bancontact")
    val bancontact: BancontactPaymentRequest? = null,
    /** Information needed to pay using BLIK. */
    @SerialName("blik") @get:JvmName("blik") val blik: BlikPaymentRequest? = null,
    /** Information needed to pay using eps. */
    @SerialName("eps") @get:JvmName("eps") val eps: EpsPaymentRequest? = null,
    /** Information needed to pay using giropay. */
    @SerialName("giropay") @get:JvmName("giropay") val giropay: GiropayPaymentRequest? = null,
    /** Information needed to pay using iDEAL. */
    @SerialName("ideal") @get:JvmName("ideal") val ideal: IDealPaymentRequest? = null,
    /** Information needed to pay using MyBank. */
    @SerialName("mybank") @get:JvmName("mybank") val mybank: MyBankPaymentRequest? = null,
    /** Information needed to pay using P24 (Przelewy24). */
    @SerialName("p24") @get:JvmName("p24") val p24: P24PaymentRequest? = null,
    /** Information needed to pay using Sofort. */
    @SerialName("sofort") @get:JvmName("sofort") val sofort: SofortPaymentRequest? = null,
    /** Information needed to pay using Trustly. */
    @SerialName("trustly") @get:JvmName("trustly") val trustly: TrustlyPaymentRequest? = null,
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

        fun bancontact(bancontact: BancontactPaymentRequest?): FinalStage

        fun blik(blik: BlikPaymentRequest?): FinalStage

        fun eps(eps: EpsPaymentRequest?): FinalStage

        fun giropay(giropay: GiropayPaymentRequest?): FinalStage

        fun ideal(ideal: IDealPaymentRequest?): FinalStage

        fun mybank(mybank: MyBankPaymentRequest?): FinalStage

        fun p24(p24: P24PaymentRequest?): FinalStage

        fun sofort(sofort: SofortPaymentRequest?): FinalStage

        fun trustly(trustly: TrustlyPaymentRequest?): FinalStage

        fun applePay(applePay: ApplePayRequest?): FinalStage

        fun googlePay(googlePay: GooglePayRequest?): FinalStage

        fun venmo(venmo: VenmoWalletRequest?): FinalStage

        fun build(): PaymentSource
    }

    private class Builder : FinalStage {
        private var card: CardRequest? = null
        private var token: Token? = null
        private var paypal: PayPalWallet? = null
        private var bancontact: BancontactPaymentRequest? = null
        private var blik: BlikPaymentRequest? = null
        private var eps: EpsPaymentRequest? = null
        private var giropay: GiropayPaymentRequest? = null
        private var ideal: IDealPaymentRequest? = null
        private var mybank: MyBankPaymentRequest? = null
        private var p24: P24PaymentRequest? = null
        private var sofort: SofortPaymentRequest? = null
        private var trustly: TrustlyPaymentRequest? = null
        private var applePay: ApplePayRequest? = null
        private var googlePay: GooglePayRequest? = null
        private var venmo: VenmoWalletRequest? = null

        constructor()

        constructor(from: PaymentSource) {
            card = from.card
            token = from.token
            paypal = from.paypal
            bancontact = from.bancontact
            blik = from.blik
            eps = from.eps
            giropay = from.giropay
            ideal = from.ideal
            mybank = from.mybank
            p24 = from.p24
            sofort = from.sofort
            trustly = from.trustly
            applePay = from.applePay
            googlePay = from.googlePay
            venmo = from.venmo
        }

        override fun card(card: CardRequest?): Builder = apply { this.card = card }

        override fun token(token: Token?): Builder = apply { this.token = token }

        override fun paypal(paypal: PayPalWallet?): Builder = apply { this.paypal = paypal }

        override fun bancontact(bancontact: BancontactPaymentRequest?): Builder = apply {
            this.bancontact = bancontact
        }

        override fun blik(blik: BlikPaymentRequest?): Builder = apply { this.blik = blik }

        override fun eps(eps: EpsPaymentRequest?): Builder = apply { this.eps = eps }

        override fun giropay(giropay: GiropayPaymentRequest?): Builder = apply {
            this.giropay = giropay
        }

        override fun ideal(ideal: IDealPaymentRequest?): Builder = apply { this.ideal = ideal }

        override fun mybank(mybank: MyBankPaymentRequest?): Builder = apply { this.mybank = mybank }

        override fun p24(p24: P24PaymentRequest?): Builder = apply { this.p24 = p24 }

        override fun sofort(sofort: SofortPaymentRequest?): Builder = apply { this.sofort = sofort }

        override fun trustly(trustly: TrustlyPaymentRequest?): Builder = apply {
            this.trustly = trustly
        }

        override fun applePay(applePay: ApplePayRequest?): Builder = apply {
            this.applePay = applePay
        }

        override fun googlePay(googlePay: GooglePayRequest?): Builder = apply {
            this.googlePay = googlePay
        }

        override fun venmo(venmo: VenmoWalletRequest?): Builder = apply { this.venmo = venmo }

        override fun build(): PaymentSource =
            PaymentSource(
                card = card,
                token = token,
                paypal = paypal,
                bancontact = bancontact,
                blik = blik,
                eps = eps,
                giropay = giropay,
                ideal = ideal,
                mybank = mybank,
                p24 = p24,
                sofort = sofort,
                trustly = trustly,
                applePay = applePay,
                googlePay = googlePay,
                venmo = venmo,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PaymentSource &&
                card == other.card &&
                token == other.token &&
                paypal == other.paypal &&
                bancontact == other.bancontact &&
                blik == other.blik &&
                eps == other.eps &&
                giropay == other.giropay &&
                ideal == other.ideal &&
                mybank == other.mybank &&
                p24 == other.p24 &&
                sofort == other.sofort &&
                trustly == other.trustly &&
                applePay == other.applePay &&
                googlePay == other.googlePay &&
                venmo == other.venmo)

    override fun hashCode(): Int =
        Objects.hash(
            card,
            token,
            paypal,
            bancontact,
            blik,
            eps,
            giropay,
            ideal,
            mybank,
            p24,
            sofort,
            trustly,
            applePay,
            googlePay,
            venmo,
        )

    override fun toString(): String =
        "PaymentSource{card=$card, token=$token, paypal=$paypal, bancontact=$bancontact, blik=$blik, eps=$eps, giropay=$giropay, ideal=$ideal, mybank=$mybank, p24=$p24, sofort=$sofort, trustly=$trustly, applePay=$applePay, googlePay=$googlePay, venmo=$venmo}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PaymentSource>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
