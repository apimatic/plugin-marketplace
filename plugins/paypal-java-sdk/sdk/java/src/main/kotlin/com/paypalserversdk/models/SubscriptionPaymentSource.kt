package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * The payment source definition. To be eligible to create subscription using debit or credit card,
 * you will need to sign up here (https://www.paypal.com/bizsignup/entry/product/ppcp). Please note,
 * its available only for non-3DS cards and for merchants in US and AU regions.
 */
@Serializable(with = SubscriptionPaymentSource.Serializer::class)
@KeepGeneratedSerializer
class SubscriptionPaymentSource
private constructor(
    /** The payment card to use to fund a payment. Can be a credit or debit card. */
    @SerialName("card") @get:JvmName("card") val card: SubscriptionCardRequest? = null
) : JsonSerializable {

    interface FinalStage {
        fun card(card: SubscriptionCardRequest?): FinalStage

        fun build(): SubscriptionPaymentSource
    }

    private class Builder : FinalStage {
        private var card: SubscriptionCardRequest? = null

        constructor()

        constructor(from: SubscriptionPaymentSource) {
            card = from.card
        }

        override fun card(card: SubscriptionCardRequest?): Builder = apply { this.card = card }

        override fun build(): SubscriptionPaymentSource = SubscriptionPaymentSource(card = card)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is SubscriptionPaymentSource && card == other.card)

    override fun hashCode(): Int = Objects.hash(card)

    override fun toString(): String = "SubscriptionPaymentSource{card=$card}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SubscriptionPaymentSource>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
