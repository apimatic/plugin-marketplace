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

/** EPA CDR Industrial use data */
@Serializable(with = CdrIndustrialDataResponse.Serializer::class)
@KeepGeneratedSerializer
class CdrIndustrialDataResponse
private constructor(
    /** Table primary key */
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    /** Chemical Insights Registry of Chemicals Identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    /** EPA DSSTox Substance Identifier */
    @SerialName("dtxsid") @get:JvmName("dtxsid") val dtxsid: String? = null,
    /** Chemical name as reported in source */
    @SerialName("reportedChemicalName")
    @get:JvmName("reportedChemicalName")
    val reportedChemicalName: String? = null,
    /** Chemical identifier as reported in source */
    @SerialName("reportedChemicalId")
    @get:JvmName("reportedChemicalId")
    val reportedChemicalId: String? = null,
    /** NAICS code associated with chemical use in industrial processing, as reported in EPA CDR */
    @SerialName("naics") @get:JvmName("naics") val naics: String? = null,
    /** EPA Facility Registry Service Identifier */
    @SerialName("epaFacilityRegistryId")
    @get:JvmName("epaFacilityRegistryId")
    val epaFacilityRegistryId: String? = null,
    /** Facility address part 1 */
    @SerialName("siteAddressLine1")
    @get:JvmName("siteAddressLine1")
    val siteAddressLine1: String? = null,
    /** Facility address part 2 */
    @SerialName("siteAddressLine2")
    @get:JvmName("siteAddressLine2")
    val siteAddressLine2: String? = null,
    /** Facility city */
    @SerialName("siteCity") @get:JvmName("siteCity") val siteCity: String? = null,
    /** Facility county or parish */
    @SerialName("siteCountyParish")
    @get:JvmName("siteCountyParish")
    val siteCountyParish: String? = null,
    /** Facility state */
    @SerialName("siteState") @get:JvmName("siteState") val siteState: String? = null,
    /** Facility postal code */
    @SerialName("sitePostalCode") @get:JvmName("sitePostalCode") val sitePostalCode: String? = null,
    /** Date exported from database */
    @SerialName("exportDate")
    @get:JvmName("exportDate")
    val exportDate: @Contextual OffsetDateTime? = null,
    /** Database version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String? = null,
    /** Short category name */
    @SerialName("shortCategory") @get:JvmName("shortCategory") val shortCategory: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: Long?): FinalStage

        fun cichemId(cichemId: String?): FinalStage

        fun dtxsid(dtxsid: String?): FinalStage

        fun reportedChemicalName(reportedChemicalName: String?): FinalStage

        fun reportedChemicalId(reportedChemicalId: String?): FinalStage

        fun naics(naics: String?): FinalStage

        fun epaFacilityRegistryId(epaFacilityRegistryId: String?): FinalStage

        fun siteAddressLine1(siteAddressLine1: String?): FinalStage

        fun siteAddressLine2(siteAddressLine2: String?): FinalStage

        fun siteCity(siteCity: String?): FinalStage

        fun siteCountyParish(siteCountyParish: String?): FinalStage

        fun siteState(siteState: String?): FinalStage

        fun sitePostalCode(sitePostalCode: String?): FinalStage

        fun exportDate(exportDate: OffsetDateTime?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun shortCategory(shortCategory: String?): FinalStage

        fun build(): CdrIndustrialDataResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var dtxsid: String? = null
        private var reportedChemicalName: String? = null
        private var reportedChemicalId: String? = null
        private var naics: String? = null
        private var epaFacilityRegistryId: String? = null
        private var siteAddressLine1: String? = null
        private var siteAddressLine2: String? = null
        private var siteCity: String? = null
        private var siteCountyParish: String? = null
        private var siteState: String? = null
        private var sitePostalCode: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null
        private var shortCategory: String? = null

        constructor()

        constructor(from: CdrIndustrialDataResponse) {
            id = from.id
            cichemId = from.cichemId
            dtxsid = from.dtxsid
            reportedChemicalName = from.reportedChemicalName
            reportedChemicalId = from.reportedChemicalId
            naics = from.naics
            epaFacilityRegistryId = from.epaFacilityRegistryId
            siteAddressLine1 = from.siteAddressLine1
            siteAddressLine2 = from.siteAddressLine2
            siteCity = from.siteCity
            siteCountyParish = from.siteCountyParish
            siteState = from.siteState
            sitePostalCode = from.sitePostalCode
            exportDate = from.exportDate
            dataVersion = from.dataVersion
            shortCategory = from.shortCategory
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String?): Builder = apply { this.cichemId = cichemId }

        override fun dtxsid(dtxsid: String?): Builder = apply { this.dtxsid = dtxsid }

        override fun reportedChemicalName(reportedChemicalName: String?): Builder = apply {
            this.reportedChemicalName = reportedChemicalName
        }

        override fun reportedChemicalId(reportedChemicalId: String?): Builder = apply {
            this.reportedChemicalId = reportedChemicalId
        }

        override fun naics(naics: String?): Builder = apply { this.naics = naics }

        override fun epaFacilityRegistryId(epaFacilityRegistryId: String?): Builder = apply {
            this.epaFacilityRegistryId = epaFacilityRegistryId
        }

        override fun siteAddressLine1(siteAddressLine1: String?): Builder = apply {
            this.siteAddressLine1 = siteAddressLine1
        }

        override fun siteAddressLine2(siteAddressLine2: String?): Builder = apply {
            this.siteAddressLine2 = siteAddressLine2
        }

        override fun siteCity(siteCity: String?): Builder = apply { this.siteCity = siteCity }

        override fun siteCountyParish(siteCountyParish: String?): Builder = apply {
            this.siteCountyParish = siteCountyParish
        }

        override fun siteState(siteState: String?): Builder = apply { this.siteState = siteState }

        override fun sitePostalCode(sitePostalCode: String?): Builder = apply {
            this.sitePostalCode = sitePostalCode
        }

        override fun exportDate(exportDate: OffsetDateTime?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun shortCategory(shortCategory: String?): Builder = apply {
            this.shortCategory = shortCategory
        }

        override fun build(): CdrIndustrialDataResponse =
            CdrIndustrialDataResponse(
                id = id,
                cichemId = cichemId,
                dtxsid = dtxsid,
                reportedChemicalName = reportedChemicalName,
                reportedChemicalId = reportedChemicalId,
                naics = naics,
                epaFacilityRegistryId = epaFacilityRegistryId,
                siteAddressLine1 = siteAddressLine1,
                siteAddressLine2 = siteAddressLine2,
                siteCity = siteCity,
                siteCountyParish = siteCountyParish,
                siteState = siteState,
                sitePostalCode = sitePostalCode,
                exportDate = exportDate,
                dataVersion = dataVersion,
                shortCategory = shortCategory,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CdrIndustrialDataResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                dtxsid == other.dtxsid &&
                reportedChemicalName == other.reportedChemicalName &&
                reportedChemicalId == other.reportedChemicalId &&
                naics == other.naics &&
                epaFacilityRegistryId == other.epaFacilityRegistryId &&
                siteAddressLine1 == other.siteAddressLine1 &&
                siteAddressLine2 == other.siteAddressLine2 &&
                siteCity == other.siteCity &&
                siteCountyParish == other.siteCountyParish &&
                siteState == other.siteState &&
                sitePostalCode == other.sitePostalCode &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion &&
                shortCategory == other.shortCategory)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            dtxsid,
            reportedChemicalName,
            reportedChemicalId,
            naics,
            epaFacilityRegistryId,
            siteAddressLine1,
            siteAddressLine2,
            siteCity,
            siteCountyParish,
            siteState,
            sitePostalCode,
            exportDate,
            dataVersion,
            shortCategory,
        )

    override fun toString(): String =
        "CdrIndustrialDataResponse{id=$id, cichemId=$cichemId, dtxsid=$dtxsid, reportedChemicalName=$reportedChemicalName, reportedChemicalId=$reportedChemicalId, naics=$naics, epaFacilityRegistryId=$epaFacilityRegistryId, siteAddressLine1=$siteAddressLine1, siteAddressLine2=$siteAddressLine2, siteCity=$siteCity, siteCountyParish=$siteCountyParish, siteState=$siteState, sitePostalCode=$sitePostalCode, exportDate=$exportDate, dataVersion=$dataVersion, shortCategory=$shortCategory}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CdrIndustrialDataResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
