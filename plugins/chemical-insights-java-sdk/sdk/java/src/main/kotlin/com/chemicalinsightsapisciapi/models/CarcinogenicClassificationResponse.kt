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

/** Hazard carcinogenic classification record */
@Serializable(with = CarcinogenicClassificationResponse.Serializer::class)
@KeepGeneratedSerializer
class CarcinogenicClassificationResponse
private constructor(
    /** Date when data was exported from database version */
    @SerialName("exportDate")
    @get:JvmName("exportDate")
    val exportDate: @Contextual OffsetDateTime? = null,
    /** Database version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String? = null,
    /** Chemical Insights Unique Chemical ID */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    /** DSSTox generic substance ID */
    @SerialName("dtxsid") @get:JvmName("dtxsid") val dtxsid: String? = null,
    /** The institution or group that the observation was taken from to insert into toxval */
    @SerialName("source") @get:JvmName("source") val source: String? = null,
    /** The way in which the study group was exposed to the chemical being studied */
    @SerialName("exposureRoute") @get:JvmName("exposureRoute") val exposureRoute: String? = null,
    /** Overall cancer call */
    @SerialName("cancerCall") @get:JvmName("cancerCall") val cancerCall: String? = null,
    /** Web link to the source */
    @SerialName("sourceUrl") @get:JvmName("sourceUrl") val sourceUrl: String? = null,
    /** TBD */
    @SerialName("citation") @get:JvmName("citation") val citation: String? = null,
    /** TBD */
    @SerialName("studyYear") @get:JvmName("studyYear") val studyYear: String? = null,
    /** TBD */
    @SerialName("reportYear") @get:JvmName("reportYear") val reportYear: String? = null,
    /** TBD */
    @SerialName("curationType") @get:JvmName("curationType") val curationType: String? = null,
    /** Autoincrement unique record identifier column */
    @SerialName("id") @get:JvmName("id") val id: Int? = null,
    /** TBD */
    @SerialName("carcinogenicClassification")
    @get:JvmName("carcinogenicClassification")
    val carcinogenicClassification: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun exportDate(exportDate: OffsetDateTime?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun cichemId(cichemId: String?): FinalStage

        fun dtxsid(dtxsid: String?): FinalStage

        fun source(source: String?): FinalStage

        fun exposureRoute(exposureRoute: String?): FinalStage

        fun cancerCall(cancerCall: String?): FinalStage

        fun sourceUrl(sourceUrl: String?): FinalStage

        fun citation(citation: String?): FinalStage

        fun studyYear(studyYear: String?): FinalStage

        fun reportYear(reportYear: String?): FinalStage

        fun curationType(curationType: String?): FinalStage

        fun id(id: Int?): FinalStage

        fun carcinogenicClassification(carcinogenicClassification: String?): FinalStage

        fun build(): CarcinogenicClassificationResponse
    }

    private class Builder : FinalStage {
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null
        private var cichemId: String? = null
        private var dtxsid: String? = null
        private var source: String? = null
        private var exposureRoute: String? = null
        private var cancerCall: String? = null
        private var sourceUrl: String? = null
        private var citation: String? = null
        private var studyYear: String? = null
        private var reportYear: String? = null
        private var curationType: String? = null
        private var id: Int? = null
        private var carcinogenicClassification: String? = null

        constructor()

        constructor(from: CarcinogenicClassificationResponse) {
            exportDate = from.exportDate
            dataVersion = from.dataVersion
            cichemId = from.cichemId
            dtxsid = from.dtxsid
            source = from.source
            exposureRoute = from.exposureRoute
            cancerCall = from.cancerCall
            sourceUrl = from.sourceUrl
            citation = from.citation
            studyYear = from.studyYear
            reportYear = from.reportYear
            curationType = from.curationType
            id = from.id
            carcinogenicClassification = from.carcinogenicClassification
        }

        override fun exportDate(exportDate: OffsetDateTime?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun cichemId(cichemId: String?): Builder = apply { this.cichemId = cichemId }

        override fun dtxsid(dtxsid: String?): Builder = apply { this.dtxsid = dtxsid }

        override fun source(source: String?): Builder = apply { this.source = source }

        override fun exposureRoute(exposureRoute: String?): Builder = apply {
            this.exposureRoute = exposureRoute
        }

        override fun cancerCall(cancerCall: String?): Builder = apply {
            this.cancerCall = cancerCall
        }

        override fun sourceUrl(sourceUrl: String?): Builder = apply { this.sourceUrl = sourceUrl }

        override fun citation(citation: String?): Builder = apply { this.citation = citation }

        override fun studyYear(studyYear: String?): Builder = apply { this.studyYear = studyYear }

        override fun reportYear(reportYear: String?): Builder = apply {
            this.reportYear = reportYear
        }

        override fun curationType(curationType: String?): Builder = apply {
            this.curationType = curationType
        }

        override fun id(id: Int?): Builder = apply { this.id = id }

        override fun carcinogenicClassification(carcinogenicClassification: String?): Builder =
            apply {
                this.carcinogenicClassification = carcinogenicClassification
            }

        override fun build(): CarcinogenicClassificationResponse =
            CarcinogenicClassificationResponse(
                exportDate = exportDate,
                dataVersion = dataVersion,
                cichemId = cichemId,
                dtxsid = dtxsid,
                source = source,
                exposureRoute = exposureRoute,
                cancerCall = cancerCall,
                sourceUrl = sourceUrl,
                citation = citation,
                studyYear = studyYear,
                reportYear = reportYear,
                curationType = curationType,
                id = id,
                carcinogenicClassification = carcinogenicClassification,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CarcinogenicClassificationResponse &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion &&
                cichemId == other.cichemId &&
                dtxsid == other.dtxsid &&
                source == other.source &&
                exposureRoute == other.exposureRoute &&
                cancerCall == other.cancerCall &&
                sourceUrl == other.sourceUrl &&
                citation == other.citation &&
                studyYear == other.studyYear &&
                reportYear == other.reportYear &&
                curationType == other.curationType &&
                id == other.id &&
                carcinogenicClassification == other.carcinogenicClassification)

    override fun hashCode(): Int =
        Objects.hash(
            exportDate,
            dataVersion,
            cichemId,
            dtxsid,
            source,
            exposureRoute,
            cancerCall,
            sourceUrl,
            citation,
            studyYear,
            reportYear,
            curationType,
            id,
            carcinogenicClassification,
        )

    override fun toString(): String =
        "CarcinogenicClassificationResponse{exportDate=$exportDate, dataVersion=$dataVersion, cichemId=$cichemId, dtxsid=$dtxsid, source=$source, exposureRoute=$exposureRoute, cancerCall=$cancerCall, sourceUrl=$sourceUrl, citation=$citation, studyYear=$studyYear, reportYear=$reportYear, curationType=$curationType, id=$id, carcinogenicClassification=$carcinogenicClassification}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CarcinogenicClassificationResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
