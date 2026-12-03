package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Per-endpoint (aeid) assay-design annotations: assay/source/target/gene metadata. */
@Serializable(with = AssayAnnotationsSummaryResponse.Serializer::class)
@KeepGeneratedSerializer
class AssayAnnotationsSummaryResponse
private constructor(
    /** Surrogate bigint row key for this materialized view (ROW_NUMBER) */
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    /** invitrodb assay endpoint id (aeid) */
    @SerialName("aeid") @get:JvmName("aeid") val aeid: Int? = null,
    /** Name of the assay component endpoint (aeid) */
    @SerialName("assayComponentEndpointName")
    @get:JvmName("assayComponentEndpointName")
    val assayComponentEndpointName: String? = null,
    /** Intended target family of the assay (e.g. nuclear receptor) */
    @SerialName("intendedTargetFamily")
    @get:JvmName("intendedTargetFamily")
    val intendedTargetFamily: String? = null,
    /** Human-readable assay name */
    @SerialName("assayName") @get:JvmName("assayName") val assayName: String? = null,
    /** Assay description text */
    @SerialName("assayDesc") @get:JvmName("assayDesc") val assayDesc: String? = null,
    /** Assay readout timepoint in hours */
    @SerialName("timepointHr") @get:JvmName("timepointHr") val timepointHr: Double? = null,
    /** NCBI taxonomy id of the assay organism */
    @SerialName("ncbiTaxonId") @get:JvmName("ncbiTaxonId") val ncbiTaxonId: Int? = null,
    /** Source organism of the assay biological system */
    @SerialName("organism") @get:JvmName("organism") val organism: String? = null,
    /** Tissue of origin for the assay system */
    @SerialName("tissue") @get:JvmName("tissue") val tissue: String? = null,
    /** Cell format of the assay (e.g. cell line, primary cells, cell-free) */
    @SerialName("cellFormat") @get:JvmName("cellFormat") val cellFormat: String? = null,
    /** Short name of the cell line or cell type used */
    @SerialName("cellShortName") @get:JvmName("cellShortName") val cellShortName: String? = null,
    /** Assay source or vendor name (e.g. ATG, NVS, BSK) */
    @SerialName("assaySourceName")
    @get:JvmName("assaySourceName")
    val assaySourceName: String? = null,
    /** Assay collections (lists) containing this endpoint (semicolon list) */
    @SerialName("assayListNames") @get:JvmName("assayListNames") val assayListNames: String? = null,
    /** Official gene symbols for the assay targets (semicolon list) */
    @SerialName("officialSymbolCollapsed")
    @get:JvmName("officialSymbolCollapsed")
    val officialSymbolCollapsed: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: Long?): FinalStage

        fun aeid(aeid: Int?): FinalStage

        fun assayComponentEndpointName(assayComponentEndpointName: String?): FinalStage

        fun intendedTargetFamily(intendedTargetFamily: String?): FinalStage

        fun assayName(assayName: String?): FinalStage

        fun assayDesc(assayDesc: String?): FinalStage

        fun timepointHr(timepointHr: Double?): FinalStage

        fun ncbiTaxonId(ncbiTaxonId: Int?): FinalStage

        fun organism(organism: String?): FinalStage

        fun tissue(tissue: String?): FinalStage

        fun cellFormat(cellFormat: String?): FinalStage

        fun cellShortName(cellShortName: String?): FinalStage

        fun assaySourceName(assaySourceName: String?): FinalStage

        fun assayListNames(assayListNames: String?): FinalStage

        fun officialSymbolCollapsed(officialSymbolCollapsed: String?): FinalStage

        fun build(): AssayAnnotationsSummaryResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var aeid: Int? = null
        private var assayComponentEndpointName: String? = null
        private var intendedTargetFamily: String? = null
        private var assayName: String? = null
        private var assayDesc: String? = null
        private var timepointHr: Double? = null
        private var ncbiTaxonId: Int? = null
        private var organism: String? = null
        private var tissue: String? = null
        private var cellFormat: String? = null
        private var cellShortName: String? = null
        private var assaySourceName: String? = null
        private var assayListNames: String? = null
        private var officialSymbolCollapsed: String? = null

        constructor()

        constructor(from: AssayAnnotationsSummaryResponse) {
            id = from.id
            aeid = from.aeid
            assayComponentEndpointName = from.assayComponentEndpointName
            intendedTargetFamily = from.intendedTargetFamily
            assayName = from.assayName
            assayDesc = from.assayDesc
            timepointHr = from.timepointHr
            ncbiTaxonId = from.ncbiTaxonId
            organism = from.organism
            tissue = from.tissue
            cellFormat = from.cellFormat
            cellShortName = from.cellShortName
            assaySourceName = from.assaySourceName
            assayListNames = from.assayListNames
            officialSymbolCollapsed = from.officialSymbolCollapsed
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun aeid(aeid: Int?): Builder = apply { this.aeid = aeid }

        override fun assayComponentEndpointName(assayComponentEndpointName: String?): Builder =
            apply {
                this.assayComponentEndpointName = assayComponentEndpointName
            }

        override fun intendedTargetFamily(intendedTargetFamily: String?): Builder = apply {
            this.intendedTargetFamily = intendedTargetFamily
        }

        override fun assayName(assayName: String?): Builder = apply { this.assayName = assayName }

        override fun assayDesc(assayDesc: String?): Builder = apply { this.assayDesc = assayDesc }

        override fun timepointHr(timepointHr: Double?): Builder = apply {
            this.timepointHr = timepointHr
        }

        override fun ncbiTaxonId(ncbiTaxonId: Int?): Builder = apply {
            this.ncbiTaxonId = ncbiTaxonId
        }

        override fun organism(organism: String?): Builder = apply { this.organism = organism }

        override fun tissue(tissue: String?): Builder = apply { this.tissue = tissue }

        override fun cellFormat(cellFormat: String?): Builder = apply {
            this.cellFormat = cellFormat
        }

        override fun cellShortName(cellShortName: String?): Builder = apply {
            this.cellShortName = cellShortName
        }

        override fun assaySourceName(assaySourceName: String?): Builder = apply {
            this.assaySourceName = assaySourceName
        }

        override fun assayListNames(assayListNames: String?): Builder = apply {
            this.assayListNames = assayListNames
        }

        override fun officialSymbolCollapsed(officialSymbolCollapsed: String?): Builder = apply {
            this.officialSymbolCollapsed = officialSymbolCollapsed
        }

        override fun build(): AssayAnnotationsSummaryResponse =
            AssayAnnotationsSummaryResponse(
                id = id,
                aeid = aeid,
                assayComponentEndpointName = assayComponentEndpointName,
                intendedTargetFamily = intendedTargetFamily,
                assayName = assayName,
                assayDesc = assayDesc,
                timepointHr = timepointHr,
                ncbiTaxonId = ncbiTaxonId,
                organism = organism,
                tissue = tissue,
                cellFormat = cellFormat,
                cellShortName = cellShortName,
                assaySourceName = assaySourceName,
                assayListNames = assayListNames,
                officialSymbolCollapsed = officialSymbolCollapsed,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is AssayAnnotationsSummaryResponse &&
                id == other.id &&
                aeid == other.aeid &&
                assayComponentEndpointName == other.assayComponentEndpointName &&
                intendedTargetFamily == other.intendedTargetFamily &&
                assayName == other.assayName &&
                assayDesc == other.assayDesc &&
                timepointHr == other.timepointHr &&
                ncbiTaxonId == other.ncbiTaxonId &&
                organism == other.organism &&
                tissue == other.tissue &&
                cellFormat == other.cellFormat &&
                cellShortName == other.cellShortName &&
                assaySourceName == other.assaySourceName &&
                assayListNames == other.assayListNames &&
                officialSymbolCollapsed == other.officialSymbolCollapsed)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            aeid,
            assayComponentEndpointName,
            intendedTargetFamily,
            assayName,
            assayDesc,
            timepointHr,
            ncbiTaxonId,
            organism,
            tissue,
            cellFormat,
            cellShortName,
            assaySourceName,
            assayListNames,
            officialSymbolCollapsed,
        )

    override fun toString(): String =
        "AssayAnnotationsSummaryResponse{id=$id, aeid=$aeid, assayComponentEndpointName=$assayComponentEndpointName, intendedTargetFamily=$intendedTargetFamily, assayName=$assayName, assayDesc=$assayDesc, timepointHr=$timepointHr, ncbiTaxonId=$ncbiTaxonId, organism=$organism, tissue=$tissue, cellFormat=$cellFormat, cellShortName=$cellShortName, assaySourceName=$assaySourceName, assayListNames=$assayListNames, officialSymbolCollapsed=$officialSymbolCollapsed}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<AssayAnnotationsSummaryResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
