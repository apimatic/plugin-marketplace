package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The vaulted payment method details. */
@Serializable(with = PaymentTokenResponsePaymentSource.Serializer::class)
@KeepGeneratedSerializer
class PaymentTokenResponsePaymentSource
private constructor(
    /** Full representation of a Card Payment Token including network token. */
    @SerialName("card") @get:JvmName("card") val card: CardPaymentTokenEntity? = null,
    /** Full representation of a PayPal Payment Token. */
    @SerialName("paypal") @get:JvmName("paypal") val paypal: PayPalPaymentToken? = null,
    /** Full representation of a Venmo Payment Token. */
    @SerialName("venmo") @get:JvmName("venmo") val venmo: VenmoPaymentToken? = null,
    /** A resource representing a response for Apple Pay. */
    @SerialName("apple_pay") @get:JvmName("applePay") val applePay: ApplePayPaymentToken? = null,
) : JsonSerializable {

    interface FinalStage {
        fun card(card: CardPaymentTokenEntity?): FinalStage

        fun paypal(paypal: PayPalPaymentToken?): FinalStage

        fun venmo(venmo: VenmoPaymentToken?): FinalStage

        fun applePay(applePay: ApplePayPaymentToken?): FinalStage

        fun build(): PaymentTokenResponsePaymentSource
    }

    private class Builder : FinalStage {
        private var card: CardPaymentTokenEntity? = null
        private var paypal: PayPalPaymentToken? = null
        private var venmo: VenmoPaymentToken? = null
        private var applePay: ApplePayPaymentToken? = null

        constructor()

        constructor(from: PaymentTokenResponsePaymentSource) {
            card = from.card
            paypal = from.paypal
            venmo = from.venmo
            applePay = from.applePay
        }

        override fun card(card: CardPaymentTokenEntity?): Builder = apply { this.card = card }

        override fun paypal(paypal: PayPalPaymentToken?): Builder = apply { this.paypal = paypal }

        override fun venmo(venmo: VenmoPaymentToken?): Builder = apply { this.venmo = venmo }

        override fun applePay(applePay: ApplePayPaymentToken?): Builder = apply {
            this.applePay = applePay
        }

        override fun build(): PaymentTokenResponsePaymentSource =
            PaymentTokenResponsePaymentSource(
                card = card,
                paypal = paypal,
                venmo = venmo,
                applePay = applePay,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PaymentTokenResponsePaymentSource &&
                card == other.card &&
                paypal == other.paypal &&
                venmo == other.venmo &&
                applePay == other.applePay)

    override fun hashCode(): Int = Objects.hash(card, paypal, venmo, applePay)

    override fun toString(): String =
        "PaymentTokenResponsePaymentSource{card=$card, paypal=$paypal, venmo=$venmo, applePay=$applePay}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PaymentTokenResponsePaymentSource>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
