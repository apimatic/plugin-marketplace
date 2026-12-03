package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.time.OffsetDateTime
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable(with = FunctionCategoryDefinitionDetailResponse.Serializer::class)
@KeepGeneratedSerializer
class FunctionCategoryDefinitionDetailResponse
private constructor(
    /** Table primary key */
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    /** Chemical function category, either OECD harmonized category or custom harmonized category */
    @SerialName("functionCategory")
    @get:JvmName("functionCategory")
    val functionCategory: String? = null,
    /** Function category definition */
    @SerialName("functionCategoryDefinition")
    @get:JvmName("functionCategoryDefinition")
    val functionCategoryDefinition: String? = null,
    /** Date exported from database */
    @SerialName("exportDate")
    @get:JvmName("exportDate")
    val exportDate: @Contextual OffsetDateTime? = null,
    /** Database version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: Long?): FinalStage

        fun functionCategory(functionCategory: String?): FinalStage

        fun functionCategoryDefinition(functionCategoryDefinition: String?): FinalStage

        fun exportDate(exportDate: OffsetDateTime?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun build(): FunctionCategoryDefinitionDetailResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var functionCategory: String? = null
        private var functionCategoryDefinition: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: FunctionCategoryDefinitionDetailResponse) {
            id = from.id
            functionCategory = from.functionCategory
            functionCategoryDefinition = from.functionCategoryDefinition
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun functionCategory(functionCategory: String?): Builder = apply {
            this.functionCategory = functionCategory
        }

        override fun functionCategoryDefinition(functionCategoryDefinition: String?): Builder =
            apply {
                this.functionCategoryDefinition = functionCategoryDefinition
            }

        override fun exportDate(exportDate: OffsetDateTime?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): FunctionCategoryDefinitionDetailResponse =
            FunctionCategoryDefinitionDetailResponse(
                id = id,
                functionCategory = functionCategory,
                functionCategoryDefinition = functionCategoryDefinition,
                exportDate = exportDate,
                dataVersion = dataVersion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is FunctionCategoryDefinitionDetailResponse &&
                id == other.id &&
                functionCategory == other.functionCategory &&
                functionCategoryDefinition == other.functionCategoryDefinition &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(id, functionCategory, functionCategoryDefinition, exportDate, dataVersion)

    override fun toString(): String =
        "FunctionCategoryDefinitionDetailResponse{id=$id, functionCategory=$functionCategory, functionCategoryDefinition=$functionCategoryDefinition, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<FunctionCategoryDefinitionDetailResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
