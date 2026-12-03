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

/**
 * Per-substance x assay-list mc summary: tested/active counts, % active, % screened, AC50
 * range/median.
 */
@Serializable(with = McBioactivitySummaryByAssayListResponse.Serializer::class)
@KeepGeneratedSerializer
class McBioactivitySummaryByAssayListResponse
private constructor(
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    @SerialName("dsstoxSubstanceId")
    @get:JvmName("dsstoxSubstanceId")
    val dsstoxSubstanceId: String? = null,
    @SerialName("assayListId") @get:JvmName("assayListId") val assayListId: Int? = null,
    @SerialName("assayListName") @get:JvmName("assayListName") val assayListName: String? = null,
    @SerialName("nAssayEndpointsActive")
    @get:JvmName("nAssayEndpointsActive")
    val nAssayEndpointsActive: Long? = null,
    @SerialName("nAssayEndpointsTested")
    @get:JvmName("nAssayEndpointsTested")
    val nAssayEndpointsTested: Long? = null,
    @SerialName("nAssayEndpointsInList")
    @get:JvmName("nAssayEndpointsInList")
    val nAssayEndpointsInList: Long? = null,
    @SerialName("pctAssayEndpointsActive")
    @get:JvmName("pctAssayEndpointsActive")
    val pctAssayEndpointsActive: Double? = null,
    @SerialName("pctScreened") @get:JvmName("pctScreened") val pctScreened: Double? = null,
    @SerialName("minAc50Active") @get:JvmName("minAc50Active") val minAc50Active: Double? = null,
    @SerialName("maxAc50Active") @get:JvmName("maxAc50Active") val maxAc50Active: Double? = null,
    @SerialName("rangeAc50") @get:JvmName("rangeAc50") val rangeAc50: String? = null,
    @SerialName("medianAc50") @get:JvmName("medianAc50") val medianAc50: Double? = null,
    @SerialName("representativeQuality")
    @get:JvmName("representativeQuality")
    val representativeQuality: String? = null,
    @SerialName("t0") @get:JvmName("t0") val t0: String? = null,
    @SerialName("t4") @get:JvmName("t4") val t4: String? = null,
    @SerialName("stabilityOverTime")
    @get:JvmName("stabilityOverTime")
    val stabilityOverTime: String? = null,
    @SerialName("annotation") @get:JvmName("annotation") val annotation: String? = null,
    @SerialName("flags") @get:JvmName("flags") val flags: String? = null,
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

        fun nAssayEndpointsActive(nAssayEndpointsActive: Long?): FinalStage

        fun nAssayEndpointsTested(nAssayEndpointsTested: Long?): FinalStage

        fun nAssayEndpointsInList(nAssayEndpointsInList: Long?): FinalStage

        fun pctAssayEndpointsActive(pctAssayEndpointsActive: Double?): FinalStage

        fun pctScreened(pctScreened: Double?): FinalStage

        fun minAc50Active(minAc50Active: Double?): FinalStage

        fun maxAc50Active(maxAc50Active: Double?): FinalStage

        fun rangeAc50(rangeAc50: String?): FinalStage

        fun medianAc50(medianAc50: Double?): FinalStage

        fun representativeQuality(representativeQuality: String?): FinalStage

        fun t0(t0: String?): FinalStage

        fun t4(t4: String?): FinalStage

        fun stabilityOverTime(stabilityOverTime: String?): FinalStage

        fun annotation(annotation: String?): FinalStage

        fun flags(flags: String?): FinalStage

        fun exportDate(exportDate: OffsetDateTime?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun build(): McBioactivitySummaryByAssayListResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var dsstoxSubstanceId: String? = null
        private var assayListId: Int? = null
        private var assayListName: String? = null
        private var nAssayEndpointsActive: Long? = null
        private var nAssayEndpointsTested: Long? = null
        private var nAssayEndpointsInList: Long? = null
        private var pctAssayEndpointsActive: Double? = null
        private var pctScreened: Double? = null
        private var minAc50Active: Double? = null
        private var maxAc50Active: Double? = null
        private var rangeAc50: String? = null
        private var medianAc50: Double? = null
        private var representativeQuality: String? = null
        private var t0: String? = null
        private var t4: String? = null
        private var stabilityOverTime: String? = null
        private var annotation: String? = null
        private var flags: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: McBioactivitySummaryByAssayListResponse) {
            id = from.id
            cichemId = from.cichemId
            dsstoxSubstanceId = from.dsstoxSubstanceId
            assayListId = from.assayListId
            assayListName = from.assayListName
            nAssayEndpointsActive = from.nAssayEndpointsActive
            nAssayEndpointsTested = from.nAssayEndpointsTested
            nAssayEndpointsInList = from.nAssayEndpointsInList
            pctAssayEndpointsActive = from.pctAssayEndpointsActive
            pctScreened = from.pctScreened
            minAc50Active = from.minAc50Active
            maxAc50Active = from.maxAc50Active
            rangeAc50 = from.rangeAc50
            medianAc50 = from.medianAc50
            representativeQuality = from.representativeQuality
            t0 = from.t0
            t4 = from.t4
            stabilityOverTime = from.stabilityOverTime
            annotation = from.annotation
            flags = from.flags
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

        override fun nAssayEndpointsActive(nAssayEndpointsActive: Long?): Builder = apply {
            this.nAssayEndpointsActive = nAssayEndpointsActive
        }

        override fun nAssayEndpointsTested(nAssayEndpointsTested: Long?): Builder = apply {
            this.nAssayEndpointsTested = nAssayEndpointsTested
        }

        override fun nAssayEndpointsInList(nAssayEndpointsInList: Long?): Builder = apply {
            this.nAssayEndpointsInList = nAssayEndpointsInList
        }

        override fun pctAssayEndpointsActive(pctAssayEndpointsActive: Double?): Builder = apply {
            this.pctAssayEndpointsActive = pctAssayEndpointsActive
        }

        override fun pctScreened(pctScreened: Double?): Builder = apply {
            this.pctScreened = pctScreened
        }

        override fun minAc50Active(minAc50Active: Double?): Builder = apply {
            this.minAc50Active = minAc50Active
        }

        override fun maxAc50Active(maxAc50Active: Double?): Builder = apply {
            this.maxAc50Active = maxAc50Active
        }

        override fun rangeAc50(rangeAc50: String?): Builder = apply { this.rangeAc50 = rangeAc50 }

        override fun medianAc50(medianAc50: Double?): Builder = apply {
            this.medianAc50 = medianAc50
        }

        override fun representativeQuality(representativeQuality: String?): Builder = apply {
            this.representativeQuality = representativeQuality
        }

        override fun t0(t0: String?): Builder = apply { this.t0 = t0 }

        override fun t4(t4: String?): Builder = apply { this.t4 = t4 }

        override fun stabilityOverTime(stabilityOverTime: String?): Builder = apply {
            this.stabilityOverTime = stabilityOverTime
        }

        override fun annotation(annotation: String?): Builder = apply {
            this.annotation = annotation
        }

        override fun flags(flags: String?): Builder = apply { this.flags = flags }

        override fun exportDate(exportDate: OffsetDateTime?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): McBioactivitySummaryByAssayListResponse =
            McBioactivitySummaryByAssayListResponse(
                id = id,
                cichemId = cichemId,
                dsstoxSubstanceId = dsstoxSubstanceId,
                assayListId = assayListId,
                assayListName = assayListName,
                nAssayEndpointsActive = nAssayEndpointsActive,
                nAssayEndpointsTested = nAssayEndpointsTested,
                nAssayEndpointsInList = nAssayEndpointsInList,
                pctAssayEndpointsActive = pctAssayEndpointsActive,
                pctScreened = pctScreened,
                minAc50Active = minAc50Active,
                maxAc50Active = maxAc50Active,
                rangeAc50 = rangeAc50,
                medianAc50 = medianAc50,
                representativeQuality = representativeQuality,
                t0 = t0,
                t4 = t4,
                stabilityOverTime = stabilityOverTime,
                annotation = annotation,
                flags = flags,
                exportDate = exportDate,
                dataVersion = dataVersion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is McBioactivitySummaryByAssayListResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                dsstoxSubstanceId == other.dsstoxSubstanceId &&
                assayListId == other.assayListId &&
                assayListName == other.assayListName &&
                nAssayEndpointsActive == other.nAssayEndpointsActive &&
                nAssayEndpointsTested == other.nAssayEndpointsTested &&
                nAssayEndpointsInList == other.nAssayEndpointsInList &&
                pctAssayEndpointsActive == other.pctAssayEndpointsActive &&
                pctScreened == other.pctScreened &&
                minAc50Active == other.minAc50Active &&
                maxAc50Active == other.maxAc50Active &&
                rangeAc50 == other.rangeAc50 &&
                medianAc50 == other.medianAc50 &&
                representativeQuality == other.representativeQuality &&
                t0 == other.t0 &&
                t4 == other.t4 &&
                stabilityOverTime == other.stabilityOverTime &&
                annotation == other.annotation &&
                flags == other.flags &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            dsstoxSubstanceId,
            assayListId,
            assayListName,
            nAssayEndpointsActive,
            nAssayEndpointsTested,
            nAssayEndpointsInList,
            pctAssayEndpointsActive,
            pctScreened,
            minAc50Active,
            maxAc50Active,
            rangeAc50,
            medianAc50,
            representativeQuality,
            t0,
            t4,
            stabilityOverTime,
            annotation,
            flags,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "McBioactivitySummaryByAssayListResponse{id=$id, cichemId=$cichemId, dsstoxSubstanceId=$dsstoxSubstanceId, assayListId=$assayListId, assayListName=$assayListName, nAssayEndpointsActive=$nAssayEndpointsActive, nAssayEndpointsTested=$nAssayEndpointsTested, nAssayEndpointsInList=$nAssayEndpointsInList, pctAssayEndpointsActive=$pctAssayEndpointsActive, pctScreened=$pctScreened, minAc50Active=$minAc50Active, maxAc50Active=$maxAc50Active, rangeAc50=$rangeAc50, medianAc50=$medianAc50, representativeQuality=$representativeQuality, t0=$t0, t4=$t4, stabilityOverTime=$stabilityOverTime, annotation=$annotation, flags=$flags, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<McBioactivitySummaryByAssayListResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
