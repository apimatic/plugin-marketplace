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
@Serializable(with = OrderAuthorizeResponsePaymentSource.Serializer::class)
@KeepGeneratedSerializer
class OrderAuthorizeResponsePaymentSource
private constructor(
    /** The payment card to use to fund a payment. Card can be a credit or debit card. */
    @SerialName("card") @get:JvmName("card") val card: CardResponse? = null,
    /** The PayPal Wallet response. */
    @SerialName("paypal") @get:JvmName("paypal") val paypal: PayPalWalletResponse? = null,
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

        fun applePay(applePay: ApplePayPaymentObject?): FinalStage

        fun googlePay(googlePay: GooglePayWalletResponse?): FinalStage

        fun venmo(venmo: VenmoWalletResponse?): FinalStage

        fun build(): OrderAuthorizeResponsePaymentSource
    }

    private class Builder : FinalStage {
        private var card: CardResponse? = null
        private var paypal: PayPalWalletResponse? = null
        private var applePay: ApplePayPaymentObject? = null
        private var googlePay: GooglePayWalletResponse? = null
        private var venmo: VenmoWalletResponse? = null

        constructor()

        constructor(from: OrderAuthorizeResponsePaymentSource) {
            card = from.card
            paypal = from.paypal
            applePay = from.applePay
            googlePay = from.googlePay
            venmo = from.venmo
        }

        override fun card(card: CardResponse?): Builder = apply { this.card = card }

        override fun paypal(paypal: PayPalWalletResponse?): Builder = apply { this.paypal = paypal }

        override fun applePay(applePay: ApplePayPaymentObject?): Builder = apply {
            this.applePay = applePay
        }

        override fun googlePay(googlePay: GooglePayWalletResponse?): Builder = apply {
            this.googlePay = googlePay
        }

        override fun venmo(venmo: VenmoWalletResponse?): Builder = apply { this.venmo = venmo }

        override fun build(): OrderAuthorizeResponsePaymentSource =
            OrderAuthorizeResponsePaymentSource(
                card = card,
                paypal = paypal,
                applePay = applePay,
                googlePay = googlePay,
                venmo = venmo,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is OrderAuthorizeResponsePaymentSource &&
                card == other.card &&
                paypal == other.paypal &&
                applePay == other.applePay &&
                googlePay == other.googlePay &&
                venmo == other.venmo)

    override fun hashCode(): Int = Objects.hash(card, paypal, applePay, googlePay, venmo)

    override fun toString(): String =
        "OrderAuthorizeResponsePaymentSource{card=$card, paypal=$paypal, applePay=$applePay, googlePay=$googlePay, venmo=$venmo}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<OrderAuthorizeResponsePaymentSource>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
