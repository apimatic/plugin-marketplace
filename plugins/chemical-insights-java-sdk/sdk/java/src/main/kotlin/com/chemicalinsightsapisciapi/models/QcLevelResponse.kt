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

@Serializable(with = QcLevelResponse.Serializer::class)
@KeepGeneratedSerializer
class QcLevelResponse
private constructor(
    @SerialName("id") @get:JvmName("id") val id: Int? = null,
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    @SerialName("weight") @get:JvmName("weight") val weight: Double? = null,
    @SerialName("chemicalCount") @get:JvmName("chemicalCount") val chemicalCount: Int? = null,
    @SerialName("exportDate")
    @get:JvmName("exportDate")
    val exportDate: @Contextual LocalDate? = null,
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: Int?): FinalStage

        fun name(name: String?): FinalStage

        fun description(description: String?): FinalStage

        fun weight(weight: Double?): FinalStage

        fun chemicalCount(chemicalCount: Int?): FinalStage

        fun exportDate(exportDate: LocalDate?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun build(): QcLevelResponse
    }

    private class Builder : FinalStage {
        private var id: Int? = null
        private var name: String? = null
        private var description: String? = null
        private var weight: Double? = null
        private var chemicalCount: Int? = null
        private var exportDate: LocalDate? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: QcLevelResponse) {
            id = from.id
            name = from.name
            description = from.description
            weight = from.weight
            chemicalCount = from.chemicalCount
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Int?): Builder = apply { this.id = id }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun weight(weight: Double?): Builder = apply { this.weight = weight }

        override fun chemicalCount(chemicalCount: Int?): Builder = apply {
            this.chemicalCount = chemicalCount
        }

        override fun exportDate(exportDate: LocalDate?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): QcLevelResponse =
            QcLevelResponse(
                id = id,
                name = name,
                description = description,
                weight = weight,
                chemicalCount = chemicalCount,
                exportDate = exportDate,
                dataVersion = dataVersion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is QcLevelResponse &&
                id == other.id &&
                name == other.name &&
                description == other.description &&
                weight == other.weight &&
                chemicalCount == other.chemicalCount &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(id, name, description, weight, chemicalCount, exportDate, dataVersion)

    override fun toString(): String =
        "QcLevelResponse{id=$id, name=$name, description=$description, weight=$weight, chemicalCount=$chemicalCount, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<QcLevelResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
