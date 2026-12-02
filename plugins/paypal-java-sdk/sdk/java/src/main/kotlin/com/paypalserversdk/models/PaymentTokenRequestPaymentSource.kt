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
@Serializable(with = PaymentTokenRequestPaymentSource.Serializer::class)
@KeepGeneratedSerializer
class PaymentTokenRequestPaymentSource
private constructor(
    /** A Resource representing a request to vault a Card. */
    @SerialName("card") @get:JvmName("card") val card: PaymentTokenRequestCard? = null,
    /** The Tokenized Payment Source representing a Request to Vault a Token. */
    @SerialName("token") @get:JvmName("token") val token: VaultTokenRequest? = null,
) : JsonSerializable {

    interface FinalStage {
        fun card(card: PaymentTokenRequestCard?): FinalStage

        fun token(token: VaultTokenRequest?): FinalStage

        fun build(): PaymentTokenRequestPaymentSource
    }

    private class Builder : FinalStage {
        private var card: PaymentTokenRequestCard? = null
        private var token: VaultTokenRequest? = null

        constructor()

        constructor(from: PaymentTokenRequestPaymentSource) {
            card = from.card
            token = from.token
        }

        override fun card(card: PaymentTokenRequestCard?): Builder = apply { this.card = card }

        override fun token(token: VaultTokenRequest?): Builder = apply { this.token = token }

        override fun build(): PaymentTokenRequestPaymentSource =
            PaymentTokenRequestPaymentSource(card = card, token = token)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PaymentTokenRequestPaymentSource &&
                card == other.card &&
                token == other.token)

    override fun hashCode(): Int = Objects.hash(card, token)

    override fun toString(): String = "PaymentTokenRequestPaymentSource{card=$card, token=$token}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PaymentTokenRequestPaymentSource>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
