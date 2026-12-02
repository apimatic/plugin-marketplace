package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Additional attributes associated with the use of a PayPal Wallet. */
@Serializable(with = PayPalWalletAttributesResponse.Serializer::class)
@KeepGeneratedSerializer
class PayPalWalletAttributesResponse
private constructor(
    /** The details about a saved PayPal Wallet payment source. */
    @SerialName("vault") @get:JvmName("vault") val vault: PayPalWalletVaultResponse? = null,
    /**
     * An array of merchant cobranded cards used by buyer to complete an order. This array will be
     * present if a merchant has onboarded their cobranded card with PayPal and provided
     * corresponding label(s).
     */
    @SerialName("cobranded_cards")
    @get:JvmName("cobrandedCards")
    val cobrandedCards: List<CobrandedCard>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun vault(vault: PayPalWalletVaultResponse?): FinalStage

        fun cobrandedCards(cobrandedCards: List<CobrandedCard>?): FinalStage

        fun build(): PayPalWalletAttributesResponse
    }

    private class Builder : FinalStage {
        private var vault: PayPalWalletVaultResponse? = null
        private var cobrandedCards: List<CobrandedCard>? = null

        constructor()

        constructor(from: PayPalWalletAttributesResponse) {
            vault = from.vault
            cobrandedCards = from.cobrandedCards
        }

        override fun vault(vault: PayPalWalletVaultResponse?): Builder = apply {
            this.vault = vault
        }

        override fun cobrandedCards(cobrandedCards: List<CobrandedCard>?): Builder = apply {
            this.cobrandedCards = cobrandedCards
        }

        override fun build(): PayPalWalletAttributesResponse =
            PayPalWalletAttributesResponse(
                vault = vault,
                cobrandedCards =
                    cobrandedCards?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PayPalWalletAttributesResponse &&
                vault == other.vault &&
                cobrandedCards == other.cobrandedCards)

    override fun hashCode(): Int = Objects.hash(vault, cobrandedCards)

    override fun toString(): String =
        "PayPalWalletAttributesResponse{vault=$vault, cobrandedCards=$cobrandedCards}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<PayPalWalletAttributesResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
