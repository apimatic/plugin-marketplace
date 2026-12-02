package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Additional attributes associated with the use of Apple Pay. */
@Serializable(with = ApplePayAttributesResponse.Serializer::class)
@KeepGeneratedSerializer
class ApplePayAttributesResponse
private constructor(
    /** The details about a saved payment source. */
    @SerialName("vault") @get:JvmName("vault") val vault: VaultResponse? = null
) : JsonSerializable {

    interface FinalStage {
        fun vault(vault: VaultResponse?): FinalStage

        fun build(): ApplePayAttributesResponse
    }

    private class Builder : FinalStage {
        private var vault: VaultResponse? = null

        constructor()

        constructor(from: ApplePayAttributesResponse) {
            vault = from.vault
        }

        override fun vault(vault: VaultResponse?): Builder = apply { this.vault = vault }

        override fun build(): ApplePayAttributesResponse = ApplePayAttributesResponse(vault = vault)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is ApplePayAttributesResponse && vault == other.vault)

    override fun hashCode(): Int = Objects.hash(vault)

    override fun toString(): String = "ApplePayAttributesResponse{vault=$vault}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ApplePayAttributesResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
