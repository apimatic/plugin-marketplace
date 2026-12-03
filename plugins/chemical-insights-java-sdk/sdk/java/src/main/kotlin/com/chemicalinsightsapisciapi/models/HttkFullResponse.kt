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

/** Toxicokinetic parameters predicted using HTTK models (including metadata). */
@Serializable(with = HttkFullResponse.Serializer::class)
@KeepGeneratedSerializer
class HttkFullResponse
private constructor(
    /** Surrogate row identifier for the materialized view. */
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    /** Internal chemical identifier used by Chemical Insights. */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    /** Description of the toxicokinetic parameter (e.g. half-life, total clearance). */
    @SerialName("httkParameter") @get:JvmName("httkParameter") val httkParameter: String? = null,
    /** Value of the parameter. */
    @SerialName("httkValue") @get:JvmName("httkValue") val httkValue: String? = null,
    /** Units of the parameter value. */
    @SerialName("units") @get:JvmName("units") val units: String? = null,
    /** Species for which the prediction was made. */
    @SerialName("httkSpecies") @get:JvmName("httkSpecies") val httkSpecies: String? = null,
    /** Species from which the underlying HTTK parameters were derived (e.g. human, rat, mouse). */
    @SerialName("datasourcespecies")
    @get:JvmName("datasourcespecies")
    val datasourcespecies: String? = null,
    /** Digital Object Identifier (DOI) of the reference for the HTTK data, if available. */
    @SerialName("httkRefDoi") @get:JvmName("httkRefDoi") val httkRefDoi: String? = null,
    /** PubMed ID (PMID) of the reference for the HTTK data, if available. */
    @SerialName("httkRefPid") @get:JvmName("httkRefPid") val httkRefPid: String? = null,
    /** Citation text for the reference for the HTTK data. */
    @SerialName("httkReference") @get:JvmName("httkReference") val httkReference: String? = null,
    /** Name of the toxicokinetic model (e.g. sumclearancespfas, 3compartmentss). */
    @SerialName("model") @get:JvmName("model") val model: String? = null,
    /** Digital Object Identifier (DOI) of the reference describing the model, if available. */
    @SerialName("modelRefDoi") @get:JvmName("modelRefDoi") val modelRefDoi: String? = null,
    /** PubMed ID (PMID) of the reference describing the model, if available. */
    @SerialName("modelRefPmid") @get:JvmName("modelRefPmid") val modelRefPmid: String? = null,
    /** Citation text for the reference describing the model. */
    @SerialName("modelRef") @get:JvmName("modelRef") val modelRef: String? = null,
    /** Percentile of the population represented by this cohort/simulation. */
    @SerialName("percentile") @get:JvmName("percentile") val percentile: String? = null,
    /** Species represented by the cohort (e.g. human, rat). */
    @SerialName("cohortSpecies") @get:JvmName("cohortSpecies") val cohortSpecies: String? = null,
    /** Source of the population data used to build the cohort. */
    @SerialName("cohortSource") @get:JvmName("cohortSource") val cohortSource: String? = null,
    /** Free-text description of the cohort. */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /** Whether the Monte Carlo simulation includes measurement uncertainty. */
    @SerialName("uncertainty") @get:JvmName("uncertainty") val uncertainty: Boolean? = null,
    /** Whether the Monte Carlo simulation includes biological variability. */
    @SerialName("variability") @get:JvmName("variability") val variability: Boolean? = null,
    /** Date this materialized view was refreshed/exported. */
    @SerialName("exportDate")
    @get:JvmName("exportDate")
    val exportDate: @Contextual LocalDate? = null,
    /** Semantic version of the data contract for this materialized view. */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: Long?): FinalStage

        fun cichemId(cichemId: String?): FinalStage

        fun httkParameter(httkParameter: String?): FinalStage

        fun httkValue(httkValue: String?): FinalStage

        fun units(units: String?): FinalStage

        fun httkSpecies(httkSpecies: String?): FinalStage

        fun datasourcespecies(datasourcespecies: String?): FinalStage

        fun httkRefDoi(httkRefDoi: String?): FinalStage

        fun httkRefPid(httkRefPid: String?): FinalStage

        fun httkReference(httkReference: String?): FinalStage

        fun model(model: String?): FinalStage

        fun modelRefDoi(modelRefDoi: String?): FinalStage

        fun modelRefPmid(modelRefPmid: String?): FinalStage

        fun modelRef(modelRef: String?): FinalStage

        fun percentile(percentile: String?): FinalStage

        fun cohortSpecies(cohortSpecies: String?): FinalStage

        fun cohortSource(cohortSource: String?): FinalStage

        fun description(description: String?): FinalStage

        fun uncertainty(uncertainty: Boolean?): FinalStage

        fun variability(variability: Boolean?): FinalStage

        fun exportDate(exportDate: LocalDate?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun build(): HttkFullResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var httkParameter: String? = null
        private var httkValue: String? = null
        private var units: String? = null
        private var httkSpecies: String? = null
        private var datasourcespecies: String? = null
        private var httkRefDoi: String? = null
        private var httkRefPid: String? = null
        private var httkReference: String? = null
        private var model: String? = null
        private var modelRefDoi: String? = null
        private var modelRefPmid: String? = null
        private var modelRef: String? = null
        private var percentile: String? = null
        private var cohortSpecies: String? = null
        private var cohortSource: String? = null
        private var description: String? = null
        private var uncertainty: Boolean? = null
        private var variability: Boolean? = null
        private var exportDate: LocalDate? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: HttkFullResponse) {
            id = from.id
            cichemId = from.cichemId
            httkParameter = from.httkParameter
            httkValue = from.httkValue
            units = from.units
            httkSpecies = from.httkSpecies
            datasourcespecies = from.datasourcespecies
            httkRefDoi = from.httkRefDoi
            httkRefPid = from.httkRefPid
            httkReference = from.httkReference
            model = from.model
            modelRefDoi = from.modelRefDoi
            modelRefPmid = from.modelRefPmid
            modelRef = from.modelRef
            percentile = from.percentile
            cohortSpecies = from.cohortSpecies
            cohortSource = from.cohortSource
            description = from.description
            uncertainty = from.uncertainty
            variability = from.variability
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String?): Builder = apply { this.cichemId = cichemId }

        override fun httkParameter(httkParameter: String?): Builder = apply {
            this.httkParameter = httkParameter
        }

        override fun httkValue(httkValue: String?): Builder = apply { this.httkValue = httkValue }

        override fun units(units: String?): Builder = apply { this.units = units }

        override fun httkSpecies(httkSpecies: String?): Builder = apply {
            this.httkSpecies = httkSpecies
        }

        override fun datasourcespecies(datasourcespecies: String?): Builder = apply {
            this.datasourcespecies = datasourcespecies
        }

        override fun httkRefDoi(httkRefDoi: String?): Builder = apply {
            this.httkRefDoi = httkRefDoi
        }

        override fun httkRefPid(httkRefPid: String?): Builder = apply {
            this.httkRefPid = httkRefPid
        }

        override fun httkReference(httkReference: String?): Builder = apply {
            this.httkReference = httkReference
        }

        override fun model(model: String?): Builder = apply { this.model = model }

        override fun modelRefDoi(modelRefDoi: String?): Builder = apply {
            this.modelRefDoi = modelRefDoi
        }

        override fun modelRefPmid(modelRefPmid: String?): Builder = apply {
            this.modelRefPmid = modelRefPmid
        }

        override fun modelRef(modelRef: String?): Builder = apply { this.modelRef = modelRef }

        override fun percentile(percentile: String?): Builder = apply {
            this.percentile = percentile
        }

        override fun cohortSpecies(cohortSpecies: String?): Builder = apply {
            this.cohortSpecies = cohortSpecies
        }

        override fun cohortSource(cohortSource: String?): Builder = apply {
            this.cohortSource = cohortSource
        }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun uncertainty(uncertainty: Boolean?): Builder = apply {
            this.uncertainty = uncertainty
        }

        override fun variability(variability: Boolean?): Builder = apply {
            this.variability = variability
        }

        override fun exportDate(exportDate: LocalDate?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): HttkFullResponse =
            HttkFullResponse(
                id = id,
                cichemId = cichemId,
                httkParameter = httkParameter,
                httkValue = httkValue,
                units = units,
                httkSpecies = httkSpecies,
                datasourcespecies = datasourcespecies,
                httkRefDoi = httkRefDoi,
                httkRefPid = httkRefPid,
                httkReference = httkReference,
                model = model,
                modelRefDoi = modelRefDoi,
                modelRefPmid = modelRefPmid,
                modelRef = modelRef,
                percentile = percentile,
                cohortSpecies = cohortSpecies,
                cohortSource = cohortSource,
                description = description,
                uncertainty = uncertainty,
                variability = variability,
                exportDate = exportDate,
                dataVersion = dataVersion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HttkFullResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                httkParameter == other.httkParameter &&
                httkValue == other.httkValue &&
                units == other.units &&
                httkSpecies == other.httkSpecies &&
                datasourcespecies == other.datasourcespecies &&
                httkRefDoi == other.httkRefDoi &&
                httkRefPid == other.httkRefPid &&
                httkReference == other.httkReference &&
                model == other.model &&
                modelRefDoi == other.modelRefDoi &&
                modelRefPmid == other.modelRefPmid &&
                modelRef == other.modelRef &&
                percentile == other.percentile &&
                cohortSpecies == other.cohortSpecies &&
                cohortSource == other.cohortSource &&
                description == other.description &&
                uncertainty == other.uncertainty &&
                variability == other.variability &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            httkParameter,
            httkValue,
            units,
            httkSpecies,
            datasourcespecies,
            httkRefDoi,
            httkRefPid,
            httkReference,
            model,
            modelRefDoi,
            modelRefPmid,
            modelRef,
            percentile,
            cohortSpecies,
            cohortSource,
            description,
            uncertainty,
            variability,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "HttkFullResponse{id=$id, cichemId=$cichemId, httkParameter=$httkParameter, httkValue=$httkValue, units=$units, httkSpecies=$httkSpecies, datasourcespecies=$datasourcespecies, httkRefDoi=$httkRefDoi, httkRefPid=$httkRefPid, httkReference=$httkReference, model=$model, modelRefDoi=$modelRefDoi, modelRefPmid=$modelRefPmid, modelRef=$modelRef, percentile=$percentile, cohortSpecies=$cohortSpecies, cohortSource=$cohortSource, description=$description, uncertainty=$uncertainty, variability=$variability, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<HttkFullResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
