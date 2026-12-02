package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Additional attributes associated with the use of a Venmo Wallet. */
@Serializable(with = VenmoWalletAttributesResponse.Serializer::class)
@KeepGeneratedSerializer
class VenmoWalletAttributesResponse
private constructor(
    /** The details about a saved venmo payment source. */
    @SerialName("vault") @get:JvmName("vault") val vault: VenmoVaultResponse? = null
) : JsonSerializable {

    interface FinalStage {
        fun vault(vault: VenmoVaultResponse?): FinalStage

        fun build(): VenmoWalletAttributesResponse
    }

    private class Builder : FinalStage {
        private var vault: VenmoVaultResponse? = null

        constructor()

        constructor(from: VenmoWalletAttributesResponse) {
            vault = from.vault
        }

        override fun vault(vault: VenmoVaultResponse?): Builder = apply { this.vault = vault }

        override fun build(): VenmoWalletAttributesResponse =
            VenmoWalletAttributesResponse(vault = vault)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is VenmoWalletAttributesResponse && vault == other.vault)

    override fun hashCode(): Int = Objects.hash(vault)

    override fun toString(): String = "VenmoWalletAttributesResponse{vault=$vault}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<VenmoWalletAttributesResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
