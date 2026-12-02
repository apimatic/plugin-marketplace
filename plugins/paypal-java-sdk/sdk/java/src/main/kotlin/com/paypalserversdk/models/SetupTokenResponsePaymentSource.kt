package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The setup payment method details. */
@Serializable(with = SetupTokenResponsePaymentSource.Serializer::class)
@KeepGeneratedSerializer
class SetupTokenResponsePaymentSource
private constructor(
    @SerialName("card") @get:JvmName("card") val card: SetupTokenResponseCard? = null,
    /** Full representation of a PayPal Payment Token. */
    @SerialName("paypal") @get:JvmName("paypal") val paypal: PayPalPaymentToken? = null,
    /** Full representation of a Venmo Payment Token. */
    @SerialName("venmo") @get:JvmName("venmo") val venmo: VenmoPaymentToken? = null,
) : JsonSerializable {

    interface FinalStage {
        fun card(card: SetupTokenResponseCard?): FinalStage

        fun paypal(paypal: PayPalPaymentToken?): FinalStage

        fun venmo(venmo: VenmoPaymentToken?): FinalStage

        fun build(): SetupTokenResponsePaymentSource
    }

    private class Builder : FinalStage {
        private var card: SetupTokenResponseCard? = null
        private var paypal: PayPalPaymentToken? = null
        private var venmo: VenmoPaymentToken? = null

        constructor()

        constructor(from: SetupTokenResponsePaymentSource) {
            card = from.card
            paypal = from.paypal
            venmo = from.venmo
        }

        override fun card(card: SetupTokenResponseCard?): Builder = apply { this.card = card }

        override fun paypal(paypal: PayPalPaymentToken?): Builder = apply { this.paypal = paypal }

        override fun venmo(venmo: VenmoPaymentToken?): Builder = apply { this.venmo = venmo }

        override fun build(): SetupTokenResponsePaymentSource =
            SetupTokenResponsePaymentSource(card = card, paypal = paypal, venmo = venmo)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SetupTokenResponsePaymentSource &&
                card == other.card &&
                paypal == other.paypal &&
                venmo == other.venmo)

    override fun hashCode(): Int = Objects.hash(card, paypal, venmo)

    override fun toString(): String =
        "SetupTokenResponsePaymentSource{card=$card, paypal=$paypal, venmo=$venmo}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SetupTokenResponsePaymentSource>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
