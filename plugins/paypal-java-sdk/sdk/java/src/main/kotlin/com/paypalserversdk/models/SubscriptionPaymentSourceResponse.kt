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
@Serializable(with = SubscriptionPaymentSourceResponse.Serializer::class)
@KeepGeneratedSerializer
class SubscriptionPaymentSourceResponse
private constructor(
    /** The payment card used to fund the payment. Card can be a credit or debit card. */
    @SerialName("card") @get:JvmName("card") val card: CardResponseWithBillingAddress? = null
) : JsonSerializable {

    interface FinalStage {
        fun card(card: CardResponseWithBillingAddress?): FinalStage

        fun build(): SubscriptionPaymentSourceResponse
    }

    private class Builder : FinalStage {
        private var card: CardResponseWithBillingAddress? = null

        constructor()

        constructor(from: SubscriptionPaymentSourceResponse) {
            card = from.card
        }

        override fun card(card: CardResponseWithBillingAddress?): Builder = apply {
            this.card = card
        }

        override fun build(): SubscriptionPaymentSourceResponse =
            SubscriptionPaymentSourceResponse(card = card)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is SubscriptionPaymentSourceResponse && card == other.card)

    override fun hashCode(): Int = Objects.hash(card)

    override fun toString(): String = "SubscriptionPaymentSourceResponse{card=$card}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SubscriptionPaymentSourceResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
