package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Base vaulting specification. The object can be extended for specific use cases within each
 * payment_source that supports vaulting.
 */
@Serializable(with = VaultInstruction.Serializer::class)
@KeepGeneratedSerializer
class VaultInstruction private constructor() : JsonSerializable {

    /** Defines how and when the payment source gets vaulted. */
    @SerialName("store_in_vault")
    @EncodeDefault
    @get:JvmName("storeInVault")
    val storeInVault: String = "ON_SUCCESS"

    interface FinalStage {
        fun build(): VaultInstruction
    }

    private class Builder : FinalStage {
        override fun build(): VaultInstruction = VaultInstruction()
    }

    fun toBuilder(): FinalStage = Builder()

    override fun equals(other: Any?): Boolean = this === other || other is VaultInstruction

    override fun hashCode(): Int = javaClass.hashCode()

    override fun toString(): String = "VaultInstruction{storeInVault=$storeInVault}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<VaultInstruction>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
