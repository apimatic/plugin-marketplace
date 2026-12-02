package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** A resource representing a request to vault Apple Pay. */
@Serializable(with = VaultApplePayRequest.Serializer::class)
@KeepGeneratedSerializer
class VaultApplePayRequest
private constructor(
    /**
     * Encrypted Apple Pay token, containing card information. This token would be base64 encoded.
     */
    @SerialName("token") @get:JvmName("token") val token: String? = null,
    /** The payment card to be used to fund a payment. Can be a credit or debit card. */
    @SerialName("card") @get:JvmName("card") val card: ApplePayRequestCard? = null,
) : JsonSerializable {

    interface FinalStage {
        fun token(token: String?): FinalStage

        fun card(card: ApplePayRequestCard?): FinalStage

        fun build(): VaultApplePayRequest
    }

    private class Builder : FinalStage {
        private var token: String? = null
        private var card: ApplePayRequestCard? = null

        constructor()

        constructor(from: VaultApplePayRequest) {
            token = from.token
            card = from.card
        }

        override fun token(token: String?): Builder = apply { this.token = token }

        override fun card(card: ApplePayRequestCard?): Builder = apply { this.card = card }

        override fun build(): VaultApplePayRequest =
            VaultApplePayRequest(token = token, card = card)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is VaultApplePayRequest && token == other.token && card == other.card)

    override fun hashCode(): Int = Objects.hash(token, card)

    override fun toString(): String = "VaultApplePayRequest{token=$token, card=$card}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<VaultApplePayRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
