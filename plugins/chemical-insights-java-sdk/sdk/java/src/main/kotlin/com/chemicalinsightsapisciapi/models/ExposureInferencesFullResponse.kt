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

/** Exposures inferred from biomonitoring */
@Serializable(with = ExposureInferencesFullResponse.Serializer::class)
@KeepGeneratedSerializer
class ExposureInferencesFullResponse
private constructor(
    /** Table primary key */
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    /** EPA DSSTox Substance Identifier */
    @SerialName("dtxsid") @get:JvmName("dtxsid") val dtxsid: String? = null,
    /** Chemical Insights Chemical Identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    /** Lower (2.5 percentile) credible interval on median exposure prediction */
    @SerialName("p2_5") @get:JvmName("p25") val p25: Double? = null,
    /** Median exposure prediction */
    @SerialName("p50") @get:JvmName("p50") val p50: Double? = null,
    /** Upper (97.5 percentile) credible interval on median exposure prediction */
    @SerialName("p97_5") @get:JvmName("p975") val p975: Double? = null,
    /** Cohort associated with prediction */
    @SerialName("demographic") @get:JvmName("demographic") val demographic: String? = null,
    /** Exposure prediction method */
    @SerialName("method") @get:JvmName("method") val method: String? = null,
    /** Full name of exposure prediction method */
    @SerialName("fullName") @get:JvmName("fullName") val fullName: String? = null,
    /** Year of publication */
    @SerialName("year") @get:JvmName("year") val year: String? = null,
    /** Publication associated with prediction */
    @SerialName("reference") @get:JvmName("reference") val reference: String? = null,
    /** DOI of publication */
    @SerialName("doi") @get:JvmName("doi") val doi: String? = null,
    /** Metric units */
    @SerialName("units") @get:JvmName("units") val units: String? = null,
    /** Percentile of inference for chemical within demographic */
    @SerialName("demographicPercentile")
    @get:JvmName("demographicPercentile")
    val demographicPercentile: Double? = null,
    /** Rank of the exposure for the chemical within demographic */
    @SerialName("demographicRank") @get:JvmName("demographicRank") val demographicRank: Int? = null,
    /** Date exported from database */
    @SerialName("exportDate")
    @get:JvmName("exportDate")
    val exportDate: @Contextual OffsetDateTime? = null,
    /** Database version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: Long?): FinalStage

        fun dtxsid(dtxsid: String?): FinalStage

        fun cichemId(cichemId: String?): FinalStage

        fun p25(p25: Double?): FinalStage

        fun p50(p50: Double?): FinalStage

        fun p975(p975: Double?): FinalStage

        fun demographic(demographic: String?): FinalStage

        fun method(method: String?): FinalStage

        fun fullName(fullName: String?): FinalStage

        fun year(year: String?): FinalStage

        fun reference(reference: String?): FinalStage

        fun doi(doi: String?): FinalStage

        fun units(units: String?): FinalStage

        fun demographicPercentile(demographicPercentile: Double?): FinalStage

        fun demographicRank(demographicRank: Int?): FinalStage

        fun exportDate(exportDate: OffsetDateTime?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun build(): ExposureInferencesFullResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var dtxsid: String? = null
        private var cichemId: String? = null
        private var p25: Double? = null
        private var p50: Double? = null
        private var p975: Double? = null
        private var demographic: String? = null
        private var method: String? = null
        private var fullName: String? = null
        private var year: String? = null
        private var reference: String? = null
        private var doi: String? = null
        private var units: String? = null
        private var demographicPercentile: Double? = null
        private var demographicRank: Int? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: ExposureInferencesFullResponse) {
            id = from.id
            dtxsid = from.dtxsid
            cichemId = from.cichemId
            p25 = from.p25
            p50 = from.p50
            p975 = from.p975
            demographic = from.demographic
            method = from.method
            fullName = from.fullName
            year = from.year
            reference = from.reference
            doi = from.doi
            units = from.units
            demographicPercentile = from.demographicPercentile
            demographicRank = from.demographicRank
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun dtxsid(dtxsid: String?): Builder = apply { this.dtxsid = dtxsid }

        override fun cichemId(cichemId: String?): Builder = apply { this.cichemId = cichemId }

        override fun p25(p25: Double?): Builder = apply { this.p25 = p25 }

        override fun p50(p50: Double?): Builder = apply { this.p50 = p50 }

        override fun p975(p975: Double?): Builder = apply { this.p975 = p975 }

        override fun demographic(demographic: String?): Builder = apply {
            this.demographic = demographic
        }

        override fun method(method: String?): Builder = apply { this.method = method }

        override fun fullName(fullName: String?): Builder = apply { this.fullName = fullName }

        override fun year(year: String?): Builder = apply { this.year = year }

        override fun reference(reference: String?): Builder = apply { this.reference = reference }

        override fun doi(doi: String?): Builder = apply { this.doi = doi }

        override fun units(units: String?): Builder = apply { this.units = units }

        override fun demographicPercentile(demographicPercentile: Double?): Builder = apply {
            this.demographicPercentile = demographicPercentile
        }

        override fun demographicRank(demographicRank: Int?): Builder = apply {
            this.demographicRank = demographicRank
        }

        override fun exportDate(exportDate: OffsetDateTime?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): ExposureInferencesFullResponse =
            ExposureInferencesFullResponse(
                id = id,
                dtxsid = dtxsid,
                cichemId = cichemId,
                p25 = p25,
                p50 = p50,
                p975 = p975,
                demographic = demographic,
                method = method,
                fullName = fullName,
                year = year,
                reference = reference,
                doi = doi,
                units = units,
                demographicPercentile = demographicPercentile,
                demographicRank = demographicRank,
                exportDate = exportDate,
                dataVersion = dataVersion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureInferencesFullResponse &&
                id == other.id &&
                dtxsid == other.dtxsid &&
                cichemId == other.cichemId &&
                p25 == other.p25 &&
                p50 == other.p50 &&
                p975 == other.p975 &&
                demographic == other.demographic &&
                method == other.method &&
                fullName == other.fullName &&
                year == other.year &&
                reference == other.reference &&
                doi == other.doi &&
                units == other.units &&
                demographicPercentile == other.demographicPercentile &&
                demographicRank == other.demographicRank &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            dtxsid,
            cichemId,
            p25,
            p50,
            p975,
            demographic,
            method,
            fullName,
            year,
            reference,
            doi,
            units,
            demographicPercentile,
            demographicRank,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "ExposureInferencesFullResponse{id=$id, dtxsid=$dtxsid, cichemId=$cichemId, p25=$p25, p50=$p50, p975=$p975, demographic=$demographic, method=$method, fullName=$fullName, year=$year, reference=$reference, doi=$doi, units=$units, demographicPercentile=$demographicPercentile, demographicRank=$demographicRank, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ExposureInferencesFullResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
