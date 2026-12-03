package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.time.LocalDate
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable(with = CollectionChemicalFullResponse.Serializer::class)
@KeepGeneratedSerializer
class CollectionChemicalFullResponse
private constructor(
    @SerialName("id") @get:JvmName("id") val id: Int? = null,
    @SerialName("collectionId") @get:JvmName("collectionId") val collectionId: Int? = null,
    @SerialName("chemicalId") @get:JvmName("chemicalId") val chemicalId: Int? = null,
    @SerialName("exportDate")
    @get:JvmName("exportDate")
    val exportDate: @Contextual LocalDate? = null,
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: Int?): FinalStage

        fun collectionId(collectionId: Int?): FinalStage

        fun chemicalId(chemicalId: Int?): FinalStage

        fun exportDate(exportDate: LocalDate?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun build(): CollectionChemicalFullResponse
    }

    private class Builder : FinalStage {
        private var id: Int? = null
        private var collectionId: Int? = null
        private var chemicalId: Int? = null
        private var exportDate: LocalDate? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: CollectionChemicalFullResponse) {
            id = from.id
            collectionId = from.collectionId
            chemicalId = from.chemicalId
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Int?): Builder = apply { this.id = id }

        override fun collectionId(collectionId: Int?): Builder = apply {
            this.collectionId = collectionId
        }

        override fun chemicalId(chemicalId: Int?): Builder = apply { this.chemicalId = chemicalId }

        override fun exportDate(exportDate: LocalDate?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): CollectionChemicalFullResponse =
            CollectionChemicalFullResponse(
                id = id,
                collectionId = collectionId,
                chemicalId = chemicalId,
                exportDate = exportDate,
                dataVersion = dataVersion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CollectionChemicalFullResponse &&
                id == other.id &&
                collectionId == other.collectionId &&
                chemicalId == other.chemicalId &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(id, collectionId, chemicalId, exportDate, dataVersion)

    override fun toString(): String =
        "CollectionChemicalFullResponse{id=$id, collectionId=$collectionId, chemicalId=$chemicalId, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CollectionChemicalFullResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
