package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Additional attributes associated with the use of this card. */
@Serializable(with = CardAttributesResponse.Serializer::class)
@KeepGeneratedSerializer
class CardAttributesResponse
private constructor(
    /** The details about a saved Card payment source. */
    @SerialName("vault") @get:JvmName("vault") val vault: CardVaultResponse? = null
) : JsonSerializable {

    interface FinalStage {
        fun vault(vault: CardVaultResponse?): FinalStage

        fun build(): CardAttributesResponse
    }

    private class Builder : FinalStage {
        private var vault: CardVaultResponse? = null

        constructor()

        constructor(from: CardAttributesResponse) {
            vault = from.vault
        }

        override fun vault(vault: CardVaultResponse?): Builder = apply { this.vault = vault }

        override fun build(): CardAttributesResponse = CardAttributesResponse(vault = vault)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is CardAttributesResponse && vault == other.vault)

    override fun hashCode(): Int = Objects.hash(vault)

    override fun toString(): String = "CardAttributesResponse{vault=$vault}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CardAttributesResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
