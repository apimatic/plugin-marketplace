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

@Serializable(with = ListPresenceKeywordDefinitionDetailResponse.Serializer::class)
@KeepGeneratedSerializer
class ListPresenceKeywordDefinitionDetailResponse
private constructor(
    /** Table primary key */
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    /** List Presence Keyword */
    @SerialName("listPresenceKeyword")
    @get:JvmName("listPresenceKeyword")
    val listPresenceKeyword: String? = null,
    /** List Presence Keyword definition */
    @SerialName("listPresenceKeywordDefinition")
    @get:JvmName("listPresenceKeywordDefinition")
    val listPresenceKeywordDefinition: String? = null,
    /** List Presence Keyword kind */
    @SerialName("listPresenceKeywordKind")
    @get:JvmName("listPresenceKeywordKind")
    val listPresenceKeywordKind: String? = null,
    /** Date exported from database */
    @SerialName("exportDate")
    @get:JvmName("exportDate")
    val exportDate: @Contextual OffsetDateTime? = null,
    /** Database version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: Long?): FinalStage

        fun listPresenceKeyword(listPresenceKeyword: String?): FinalStage

        fun listPresenceKeywordDefinition(listPresenceKeywordDefinition: String?): FinalStage

        fun listPresenceKeywordKind(listPresenceKeywordKind: String?): FinalStage

        fun exportDate(exportDate: OffsetDateTime?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun build(): ListPresenceKeywordDefinitionDetailResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var listPresenceKeyword: String? = null
        private var listPresenceKeywordDefinition: String? = null
        private var listPresenceKeywordKind: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: ListPresenceKeywordDefinitionDetailResponse) {
            id = from.id
            listPresenceKeyword = from.listPresenceKeyword
            listPresenceKeywordDefinition = from.listPresenceKeywordDefinition
            listPresenceKeywordKind = from.listPresenceKeywordKind
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun listPresenceKeyword(listPresenceKeyword: String?): Builder = apply {
            this.listPresenceKeyword = listPresenceKeyword
        }

        override fun listPresenceKeywordDefinition(
            listPresenceKeywordDefinition: String?
        ): Builder = apply { this.listPresenceKeywordDefinition = listPresenceKeywordDefinition }

        override fun listPresenceKeywordKind(listPresenceKeywordKind: String?): Builder = apply {
            this.listPresenceKeywordKind = listPresenceKeywordKind
        }

        override fun exportDate(exportDate: OffsetDateTime?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): ListPresenceKeywordDefinitionDetailResponse =
            ListPresenceKeywordDefinitionDetailResponse(
                id = id,
                listPresenceKeyword = listPresenceKeyword,
                listPresenceKeywordDefinition = listPresenceKeywordDefinition,
                listPresenceKeywordKind = listPresenceKeywordKind,
                exportDate = exportDate,
                dataVersion = dataVersion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ListPresenceKeywordDefinitionDetailResponse &&
                id == other.id &&
                listPresenceKeyword == other.listPresenceKeyword &&
                listPresenceKeywordDefinition == other.listPresenceKeywordDefinition &&
                listPresenceKeywordKind == other.listPresenceKeywordKind &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            listPresenceKeyword,
            listPresenceKeywordDefinition,
            listPresenceKeywordKind,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "ListPresenceKeywordDefinitionDetailResponse{id=$id, listPresenceKeyword=$listPresenceKeyword, listPresenceKeywordDefinition=$listPresenceKeywordDefinition, listPresenceKeywordKind=$listPresenceKeywordKind, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ListPresenceKeywordDefinitionDetailResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
