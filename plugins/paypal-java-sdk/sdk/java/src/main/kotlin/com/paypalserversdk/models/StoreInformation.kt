package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The store information. */
@Serializable(with = StoreInformation.Serializer::class)
@KeepGeneratedSerializer
class StoreInformation
private constructor(
    /** The ID of a store for a merchant in the system of record. */
    @SerialName("store_id") @get:JvmName("storeId") val storeId: String? = null,
    /** The terminal ID for the checkout stand in a merchant store. */
    @SerialName("terminal_id") @get:JvmName("terminalId") val terminalId: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun storeId(storeId: String?): FinalStage

        fun terminalId(terminalId: String?): FinalStage

        fun build(): StoreInformation
    }

    private class Builder : FinalStage {
        private var storeId: String? = null
        private var terminalId: String? = null

        constructor()

        constructor(from: StoreInformation) {
            storeId = from.storeId
            terminalId = from.terminalId
        }

        override fun storeId(storeId: String?): Builder = apply { this.storeId = storeId }

        override fun terminalId(terminalId: String?): Builder = apply {
            this.terminalId = terminalId
        }

        override fun build(): StoreInformation =
            StoreInformation(storeId = storeId, terminalId = terminalId)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is StoreInformation &&
                storeId == other.storeId &&
                terminalId == other.terminalId)

    override fun hashCode(): Int = Objects.hash(storeId, terminalId)

    override fun toString(): String = "StoreInformation{storeId=$storeId, terminalId=$terminalId}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<StoreInformation>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
