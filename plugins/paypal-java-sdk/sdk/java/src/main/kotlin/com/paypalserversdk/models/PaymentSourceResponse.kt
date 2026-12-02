package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The payment source used to fund the payment. */
@Serializable(with = PaymentSourceResponse.Serializer::class)
@KeepGeneratedSerializer
class PaymentSourceResponse
private constructor(
    /** The payment card to use to fund a payment. Card can be a credit or debit card. */
    @SerialName("card") @get:JvmName("card") val card: CardResponse? = null,
    /** The PayPal Wallet response. */
    @SerialName("paypal") @get:JvmName("paypal") val paypal: PayPalWalletResponse? = null,
    /** Information used to pay Bancontact. */
    @SerialName("bancontact")
    @get:JvmName("bancontact")
    val bancontact: BancontactPaymentObject? = null,
    /** Information used to pay using BLIK. */
    @SerialName("blik") @get:JvmName("blik") val blik: BlikPaymentObject? = null,
    /** Information used to pay using eps. */
    @SerialName("eps") @get:JvmName("eps") val eps: EpsPaymentObject? = null,
    /** Information needed to pay using giropay. */
    @SerialName("giropay") @get:JvmName("giropay") val giropay: GiropayPaymentObject? = null,
    /** Information used to pay using iDEAL. */
    @SerialName("ideal") @get:JvmName("ideal") val ideal: IDealPaymentObject? = null,
    /** Information used to pay using MyBank. */
    @SerialName("mybank") @get:JvmName("mybank") val mybank: MyBankPaymentObject? = null,
    /** Information used to pay using P24(Przelewy24). */
    @SerialName("p24") @get:JvmName("p24") val p24: P24PaymentObject? = null,
    /** Information used to pay using Sofort. */
    @SerialName("sofort") @get:JvmName("sofort") val sofort: SofortPaymentObject? = null,
    /** Information needed to pay using Trustly. */
    @SerialName("trustly") @get:JvmName("trustly") val trustly: TrustlyPaymentObject? = null,
    /** Information needed to pay using ApplePay. */
    @SerialName("apple_pay") @get:JvmName("applePay") val applePay: ApplePayPaymentObject? = null,
    /** Google Pay Wallet payment data. */
    @SerialName("google_pay")
    @get:JvmName("googlePay")
    val googlePay: GooglePayWalletResponse? = null,
    /** Venmo wallet response. */
    @SerialName("venmo") @get:JvmName("venmo") val venmo: VenmoWalletResponse? = null,
) : JsonSerializable {

    interface FinalStage {
        fun card(card: CardResponse?): FinalStage

        fun paypal(paypal: PayPalWalletResponse?): FinalStage

        fun bancontact(bancontact: BancontactPaymentObject?): FinalStage

        fun blik(blik: BlikPaymentObject?): FinalStage

        fun eps(eps: EpsPaymentObject?): FinalStage

        fun giropay(giropay: GiropayPaymentObject?): FinalStage

        fun ideal(ideal: IDealPaymentObject?): FinalStage

        fun mybank(mybank: MyBankPaymentObject?): FinalStage

        fun p24(p24: P24PaymentObject?): FinalStage

        fun sofort(sofort: SofortPaymentObject?): FinalStage

        fun trustly(trustly: TrustlyPaymentObject?): FinalStage

        fun applePay(applePay: ApplePayPaymentObject?): FinalStage

        fun googlePay(googlePay: GooglePayWalletResponse?): FinalStage

        fun venmo(venmo: VenmoWalletResponse?): FinalStage

        fun build(): PaymentSourceResponse
    }

    private class Builder : FinalStage {
        private var card: CardResponse? = null
        private var paypal: PayPalWalletResponse? = null
        private var bancontact: BancontactPaymentObject? = null
        private var blik: BlikPaymentObject? = null
        private var eps: EpsPaymentObject? = null
        private var giropay: GiropayPaymentObject? = null
        private var ideal: IDealPaymentObject? = null
        private var mybank: MyBankPaymentObject? = null
        private var p24: P24PaymentObject? = null
        private var sofort: SofortPaymentObject? = null
        private var trustly: TrustlyPaymentObject? = null
        private var applePay: ApplePayPaymentObject? = null
        private var googlePay: GooglePayWalletResponse? = null
        private var venmo: VenmoWalletResponse? = null

        constructor()

        constructor(from: PaymentSourceResponse) {
            card = from.card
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

        override fun card(card: CardResponse?): Builder = apply { this.card = card }

        override fun paypal(paypal: PayPalWalletResponse?): Builder = apply { this.paypal = paypal }

        override fun bancontact(bancontact: BancontactPaymentObject?): Builder = apply {
            this.bancontact = bancontact
        }

        override fun blik(blik: BlikPaymentObject?): Builder = apply { this.blik = blik }

        override fun eps(eps: EpsPaymentObject?): Builder = apply { this.eps = eps }

        override fun giropay(giropay: GiropayPaymentObject?): Builder = apply {
            this.giropay = giropay
        }

        override fun ideal(ideal: IDealPaymentObject?): Builder = apply { this.ideal = ideal }

        override fun mybank(mybank: MyBankPaymentObject?): Builder = apply { this.mybank = mybank }

        override fun p24(p24: P24PaymentObject?): Builder = apply { this.p24 = p24 }

        override fun sofort(sofort: SofortPaymentObject?): Builder = apply { this.sofort = sofort }

        override fun trustly(trustly: TrustlyPaymentObject?): Builder = apply {
            this.trustly = trustly
        }

        override fun applePay(applePay: ApplePayPaymentObject?): Builder = apply {
            this.applePay = applePay
        }

        override fun googlePay(googlePay: GooglePayWalletResponse?): Builder = apply {
            this.googlePay = googlePay
        }

        override fun venmo(venmo: VenmoWalletResponse?): Builder = apply { this.venmo = venmo }

        override fun build(): PaymentSourceResponse =
            PaymentSourceResponse(
                card = card,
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
            (other is PaymentSourceResponse &&
                card == other.card &&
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
        "PaymentSourceResponse{card=$card, paypal=$paypal, bancontact=$bancontact, blik=$blik, eps=$eps, giropay=$giropay, ideal=$ideal, mybank=$mybank, p24=$p24, sofort=$sofort, trustly=$trustly, applePay=$applePay, googlePay=$googlePay, venmo=$venmo}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PaymentSourceResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
