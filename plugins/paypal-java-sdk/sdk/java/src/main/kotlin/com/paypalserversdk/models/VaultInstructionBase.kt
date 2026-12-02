package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.StoreInVaultInstruction
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Basic vault instruction specification that can be extended by specific payment sources that
 * supports vaulting.
 */
@Serializable(with = VaultInstructionBase.Serializer::class)
@KeepGeneratedSerializer
class VaultInstructionBase
private constructor(
    /** Defines how and when the payment source gets vaulted. */
    @SerialName("store_in_vault")
    @get:JvmName("storeInVault")
    val storeInVault: StoreInVaultInstruction? = null
) : JsonSerializable {

    interface FinalStage {
        fun storeInVault(storeInVault: StoreInVaultInstruction?): FinalStage

        fun build(): VaultInstructionBase
    }

    private class Builder : FinalStage {
        private var storeInVault: StoreInVaultInstruction? = null

        constructor()

        constructor(from: VaultInstructionBase) {
            storeInVault = from.storeInVault
        }

        override fun storeInVault(storeInVault: StoreInVaultInstruction?): Builder = apply {
            this.storeInVault = storeInVault
        }

        override fun build(): VaultInstructionBase =
            VaultInstructionBase(storeInVault = storeInVault)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is VaultInstructionBase && storeInVault == other.storeInVault)

    override fun hashCode(): Int = Objects.hash(storeInVault)

    override fun toString(): String = "VaultInstructionBase{storeInVault=$storeInVault}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<VaultInstructionBase>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
