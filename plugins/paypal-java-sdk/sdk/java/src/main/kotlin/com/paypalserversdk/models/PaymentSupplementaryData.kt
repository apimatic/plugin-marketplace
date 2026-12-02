package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The supplementary data. */
@Serializable(with = PaymentSupplementaryData.Serializer::class)
@KeepGeneratedSerializer
class PaymentSupplementaryData
private constructor(
    /** Identifiers related to a specific resource. */
    @SerialName("related_ids") @get:JvmName("relatedIds") val relatedIds: RelatedIdentifiers? = null
) : JsonSerializable {

    interface FinalStage {
        fun relatedIds(relatedIds: RelatedIdentifiers?): FinalStage

        fun build(): PaymentSupplementaryData
    }

    private class Builder : FinalStage {
        private var relatedIds: RelatedIdentifiers? = null

        constructor()

        constructor(from: PaymentSupplementaryData) {
            relatedIds = from.relatedIds
        }

        override fun relatedIds(relatedIds: RelatedIdentifiers?): Builder = apply {
            this.relatedIds = relatedIds
        }

        override fun build(): PaymentSupplementaryData =
            PaymentSupplementaryData(relatedIds = relatedIds)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is PaymentSupplementaryData && relatedIds == other.relatedIds)

    override fun hashCode(): Int = Objects.hash(relatedIds)

    override fun toString(): String = "PaymentSupplementaryData{relatedIds=$relatedIds}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PaymentSupplementaryData>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
