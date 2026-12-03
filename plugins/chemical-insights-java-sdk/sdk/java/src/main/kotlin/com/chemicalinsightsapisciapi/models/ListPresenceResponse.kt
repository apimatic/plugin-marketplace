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

/** List presence data for chemicals in CiExpo-Use */
@Serializable(with = ListPresenceResponse.Serializer::class)
@KeepGeneratedSerializer
class ListPresenceResponse
private constructor(
    /** Table primary key */
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    /** Chemical Insights Registry of Chemicals Identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    /** Title of source document reporting functional use */
    @SerialName("documentTitle") @get:JvmName("documentTitle") val documentTitle: String? = null,
    /** List presence keywords associated with chemical list in source document */
    @SerialName("documentKeywords")
    @get:JvmName("documentKeywords")
    val documentKeywords: String? = null,
    /** Date exported from database */
    @SerialName("exportDate")
    @get:JvmName("exportDate")
    val exportDate: @Contextual OffsetDateTime? = null,
    /** Database version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String? = null,
    /** Document type */
    @SerialName("documentType") @get:JvmName("documentType") val documentType: String? = null,
    /** Organization */
    @SerialName("organization") @get:JvmName("organization") val organization: String? = null,
    /** Document date */
    @SerialName("documentDate") @get:JvmName("documentDate") val documentDate: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: Long?): FinalStage

        fun cichemId(cichemId: String?): FinalStage

        fun documentTitle(documentTitle: String?): FinalStage

        fun documentKeywords(documentKeywords: String?): FinalStage

        fun exportDate(exportDate: OffsetDateTime?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun documentType(documentType: String?): FinalStage

        fun organization(organization: String?): FinalStage

        fun documentDate(documentDate: String?): FinalStage

        fun build(): ListPresenceResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var documentTitle: String? = null
        private var documentKeywords: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null
        private var documentType: String? = null
        private var organization: String? = null
        private var documentDate: String? = null

        constructor()

        constructor(from: ListPresenceResponse) {
            id = from.id
            cichemId = from.cichemId
            documentTitle = from.documentTitle
            documentKeywords = from.documentKeywords
            exportDate = from.exportDate
            dataVersion = from.dataVersion
            documentType = from.documentType
            organization = from.organization
            documentDate = from.documentDate
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String?): Builder = apply { this.cichemId = cichemId }

        override fun documentTitle(documentTitle: String?): Builder = apply {
            this.documentTitle = documentTitle
        }

        override fun documentKeywords(documentKeywords: String?): Builder = apply {
            this.documentKeywords = documentKeywords
        }

        override fun exportDate(exportDate: OffsetDateTime?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun documentType(documentType: String?): Builder = apply {
            this.documentType = documentType
        }

        override fun organization(organization: String?): Builder = apply {
            this.organization = organization
        }

        override fun documentDate(documentDate: String?): Builder = apply {
            this.documentDate = documentDate
        }

        override fun build(): ListPresenceResponse =
            ListPresenceResponse(
                id = id,
                cichemId = cichemId,
                documentTitle = documentTitle,
                documentKeywords = documentKeywords,
                exportDate = exportDate,
                dataVersion = dataVersion,
                documentType = documentType,
                organization = organization,
                documentDate = documentDate,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ListPresenceResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                documentTitle == other.documentTitle &&
                documentKeywords == other.documentKeywords &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion &&
                documentType == other.documentType &&
                organization == other.organization &&
                documentDate == other.documentDate)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            documentTitle,
            documentKeywords,
            exportDate,
            dataVersion,
            documentType,
            organization,
            documentDate,
        )

    override fun toString(): String =
        "ListPresenceResponse{id=$id, cichemId=$cichemId, documentTitle=$documentTitle, documentKeywords=$documentKeywords, exportDate=$exportDate, dataVersion=$dataVersion, documentType=$documentType, organization=$organization, documentDate=$documentDate}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ListPresenceResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
