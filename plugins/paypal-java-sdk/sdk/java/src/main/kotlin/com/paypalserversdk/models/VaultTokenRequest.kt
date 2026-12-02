package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The Tokenized Payment Source representing a Request to Vault a Token. */
@Serializable(with = VaultTokenRequest.Serializer::class)
@KeepGeneratedSerializer
class VaultTokenRequest
private constructor(
    /** The PayPal-generated ID for the token. */
    @SerialName("id") @get:JvmName("id") val id: String
) : JsonSerializable {

    /** The tokenization method that generated the ID. */
    @SerialName("type") @EncodeDefault @get:JvmName("type") val type: String = "SETUP_TOKEN"

    interface IdStage {
        fun id(id: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun build(): VaultTokenRequest
    }

    private class Builder : IdStage, FinalStage {
        private var id: String? = null

        constructor()

        constructor(from: VaultTokenRequest) {
            id = from.id
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun build(): VaultTokenRequest =
            VaultTokenRequest(id = checkNotNull(id) { "id is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is VaultTokenRequest && id == other.id)

    override fun hashCode(): Int = Objects.hash(id)

    override fun toString(): String = "VaultTokenRequest{id=$id, type=$type}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<VaultTokenRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
