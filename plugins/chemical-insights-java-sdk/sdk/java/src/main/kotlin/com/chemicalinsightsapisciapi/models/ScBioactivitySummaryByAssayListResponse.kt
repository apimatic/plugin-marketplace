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

/** Per-substance x assay-list sc summary: tested/active counts, % active, % screened. */
@Serializable(with = ScBioactivitySummaryByAssayListResponse.Serializer::class)
@KeepGeneratedSerializer
class ScBioactivitySummaryByAssayListResponse
private constructor(
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    @SerialName("dsstoxSubstanceId")
    @get:JvmName("dsstoxSubstanceId")
    val dsstoxSubstanceId: String? = null,
    @SerialName("assayListId") @get:JvmName("assayListId") val assayListId: Int? = null,
    @SerialName("assayListName") @get:JvmName("assayListName") val assayListName: String? = null,
    @SerialName("nAssayEndpointsInList")
    @get:JvmName("nAssayEndpointsInList")
    val nAssayEndpointsInList: Long? = null,
    @SerialName("nAssayEndpointsActiveSc")
    @get:JvmName("nAssayEndpointsActiveSc")
    val nAssayEndpointsActiveSc: Long? = null,
    @SerialName("nAssayEndpointsTestedSc")
    @get:JvmName("nAssayEndpointsTestedSc")
    val nAssayEndpointsTestedSc: Long? = null,
    @SerialName("pctAssayEndpointsActiveSc")
    @get:JvmName("pctAssayEndpointsActiveSc")
    val pctAssayEndpointsActiveSc: Double? = null,
    @SerialName("pctScreenedSc") @get:JvmName("pctScreenedSc") val pctScreenedSc: Double? = null,
    @SerialName("exportDate")
    @get:JvmName("exportDate")
    val exportDate: @Contextual OffsetDateTime? = null,
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: Long?): FinalStage

        fun cichemId(cichemId: String?): FinalStage

        fun dsstoxSubstanceId(dsstoxSubstanceId: String?): FinalStage

        fun assayListId(assayListId: Int?): FinalStage

        fun assayListName(assayListName: String?): FinalStage

        fun nAssayEndpointsInList(nAssayEndpointsInList: Long?): FinalStage

        fun nAssayEndpointsActiveSc(nAssayEndpointsActiveSc: Long?): FinalStage

        fun nAssayEndpointsTestedSc(nAssayEndpointsTestedSc: Long?): FinalStage

        fun pctAssayEndpointsActiveSc(pctAssayEndpointsActiveSc: Double?): FinalStage

        fun pctScreenedSc(pctScreenedSc: Double?): FinalStage

        fun exportDate(exportDate: OffsetDateTime?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun build(): ScBioactivitySummaryByAssayListResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var dsstoxSubstanceId: String? = null
        private var assayListId: Int? = null
        private var assayListName: String? = null
        private var nAssayEndpointsInList: Long? = null
        private var nAssayEndpointsActiveSc: Long? = null
        private var nAssayEndpointsTestedSc: Long? = null
        private var pctAssayEndpointsActiveSc: Double? = null
        private var pctScreenedSc: Double? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: ScBioactivitySummaryByAssayListResponse) {
            id = from.id
            cichemId = from.cichemId
            dsstoxSubstanceId = from.dsstoxSubstanceId
            assayListId = from.assayListId
            assayListName = from.assayListName
            nAssayEndpointsInList = from.nAssayEndpointsInList
            nAssayEndpointsActiveSc = from.nAssayEndpointsActiveSc
            nAssayEndpointsTestedSc = from.nAssayEndpointsTestedSc
            pctAssayEndpointsActiveSc = from.pctAssayEndpointsActiveSc
            pctScreenedSc = from.pctScreenedSc
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String?): Builder = apply { this.cichemId = cichemId }

        override fun dsstoxSubstanceId(dsstoxSubstanceId: String?): Builder = apply {
            this.dsstoxSubstanceId = dsstoxSubstanceId
        }

        override fun assayListId(assayListId: Int?): Builder = apply {
            this.assayListId = assayListId
        }

        override fun assayListName(assayListName: String?): Builder = apply {
            this.assayListName = assayListName
        }

        override fun nAssayEndpointsInList(nAssayEndpointsInList: Long?): Builder = apply {
            this.nAssayEndpointsInList = nAssayEndpointsInList
        }

        override fun nAssayEndpointsActiveSc(nAssayEndpointsActiveSc: Long?): Builder = apply {
            this.nAssayEndpointsActiveSc = nAssayEndpointsActiveSc
        }

        override fun nAssayEndpointsTestedSc(nAssayEndpointsTestedSc: Long?): Builder = apply {
            this.nAssayEndpointsTestedSc = nAssayEndpointsTestedSc
        }

        override fun pctAssayEndpointsActiveSc(pctAssayEndpointsActiveSc: Double?): Builder =
            apply {
                this.pctAssayEndpointsActiveSc = pctAssayEndpointsActiveSc
            }

        override fun pctScreenedSc(pctScreenedSc: Double?): Builder = apply {
            this.pctScreenedSc = pctScreenedSc
        }

        override fun exportDate(exportDate: OffsetDateTime?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): ScBioactivitySummaryByAssayListResponse =
            ScBioactivitySummaryByAssayListResponse(
                id = id,
                cichemId = cichemId,
                dsstoxSubstanceId = dsstoxSubstanceId,
                assayListId = assayListId,
                assayListName = assayListName,
                nAssayEndpointsInList = nAssayEndpointsInList,
                nAssayEndpointsActiveSc = nAssayEndpointsActiveSc,
                nAssayEndpointsTestedSc = nAssayEndpointsTestedSc,
                pctAssayEndpointsActiveSc = pctAssayEndpointsActiveSc,
                pctScreenedSc = pctScreenedSc,
                exportDate = exportDate,
                dataVersion = dataVersion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ScBioactivitySummaryByAssayListResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                dsstoxSubstanceId == other.dsstoxSubstanceId &&
                assayListId == other.assayListId &&
                assayListName == other.assayListName &&
                nAssayEndpointsInList == other.nAssayEndpointsInList &&
                nAssayEndpointsActiveSc == other.nAssayEndpointsActiveSc &&
                nAssayEndpointsTestedSc == other.nAssayEndpointsTestedSc &&
                pctAssayEndpointsActiveSc == other.pctAssayEndpointsActiveSc &&
                pctScreenedSc == other.pctScreenedSc &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            dsstoxSubstanceId,
            assayListId,
            assayListName,
            nAssayEndpointsInList,
            nAssayEndpointsActiveSc,
            nAssayEndpointsTestedSc,
            pctAssayEndpointsActiveSc,
            pctScreenedSc,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "ScBioactivitySummaryByAssayListResponse{id=$id, cichemId=$cichemId, dsstoxSubstanceId=$dsstoxSubstanceId, assayListId=$assayListId, assayListName=$assayListName, nAssayEndpointsInList=$nAssayEndpointsInList, nAssayEndpointsActiveSc=$nAssayEndpointsActiveSc, nAssayEndpointsTestedSc=$nAssayEndpointsTestedSc, pctAssayEndpointsActiveSc=$pctAssayEndpointsActiveSc, pctScreenedSc=$pctScreenedSc, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ScBioactivitySummaryByAssayListResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
