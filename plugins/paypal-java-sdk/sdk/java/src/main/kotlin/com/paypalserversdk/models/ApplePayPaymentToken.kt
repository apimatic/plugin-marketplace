package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** A resource representing a response for Apple Pay. */
@Serializable(with = ApplePayPaymentToken.Serializer::class)
@KeepGeneratedSerializer
class ApplePayPaymentToken
private constructor(
    /** The payment card to be used to fund a payment. Can be a credit or debit card. */
    @SerialName("card") @get:JvmName("card") val card: ApplePayCard? = null
) : JsonSerializable {

    interface FinalStage {
        fun card(card: ApplePayCard?): FinalStage

        fun build(): ApplePayPaymentToken
    }

    private class Builder : FinalStage {
        private var card: ApplePayCard? = null

        constructor()

        constructor(from: ApplePayPaymentToken) {
            card = from.card
        }

        override fun card(card: ApplePayCard?): Builder = apply { this.card = card }

        override fun build(): ApplePayPaymentToken = ApplePayPaymentToken(card = card)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is ApplePayPaymentToken && card == other.card)

    override fun hashCode(): Int = Objects.hash(card)

    override fun toString(): String = "ApplePayPaymentToken{card=$card}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ApplePayPaymentToken>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
