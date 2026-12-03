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

/** IVIVE factors predicted with HTTK (including metadata). */
@Serializable(with = IviveFullResponse.Serializer::class)
@KeepGeneratedSerializer
class IviveFullResponse
private constructor(
    /** Internal chemical identifier used by Chemical Insights. */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    /** Citation text for the reference for the IVIVE data. */
    @SerialName("reference") @get:JvmName("reference") val reference: String? = null,
    /** PubMed ID (PMID) of the reference for the IVIVE data, if available. */
    @SerialName("pmid") @get:JvmName("pmid") val pmid: String? = null,
    /** Digital Object Identifier (DOI) of the reference for the IVIVE data, if available. */
    @SerialName("doi") @get:JvmName("doi") val doi: String? = null,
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
    @SerialName("cohortDescription")
    @get:JvmName("cohortDescription")
    val cohortDescription: String? = null,
    /** Description of the route of exposure (e.g. oral, dermal, inhalation). */
    @SerialName("routeDescription")
    @get:JvmName("routeDescription")
    val routeDescription: String? = null,
    /** Units of the unit exposure magnitude (e.g. mg/kg/day, ppm). */
    @SerialName("routeUnits") @get:JvmName("routeUnits") val routeUnits: String? = null,
    /** Magnitude of the unit exposure used for the Css calculation. */
    @SerialName("routeMagnitude") @get:JvmName("routeMagnitude") val routeMagnitude: Double? = null,
    /** Description of the predicted parameter (e.g. Css). */
    @SerialName("iviveParameter") @get:JvmName("iviveParameter") val iviveParameter: String? = null,
    /** Whether the value is a measurement or a prediction. */
    @SerialName("iviveType") @get:JvmName("iviveType") val iviveType: String? = null,
    /** Value of the parameter. */
    @SerialName("iviveValue") @get:JvmName("iviveValue") val iviveValue: Double? = null,
    /** Whether an in vivo measured oral bioavailability (Foral) was used for this calculation. */
    @SerialName("invivoforal") @get:JvmName("invivoforal") val invivoforal: Boolean? = null,
    /** Whether the underlying HTTK parameters were measured, QSPR-predicted, or a mix. */
    @SerialName("httkbasis") @get:JvmName("httkbasis") val httkbasis: String? = null,
    /** Units of the parameter value. */
    @SerialName("iviveUnits") @get:JvmName("iviveUnits") val iviveUnits: String? = null,
    /** Species for which the prediction was made. */
    @SerialName("iviveSpecies") @get:JvmName("iviveSpecies") val iviveSpecies: String? = null,
    /** Species from which the underlying HTTK parameters were derived (e.g. human, rat, mouse). */
    @SerialName("datasourcespecies")
    @get:JvmName("datasourcespecies")
    val datasourcespecies: String? = null,
    /** Date this materialized view was refreshed/exported. */
    @SerialName("exportDate")
    @get:JvmName("exportDate")
    val exportDate: @Contextual LocalDate? = null,
    /** Semantic version of the data contract for this materialized view. */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String? = null,
    /** Whether the Monte Carlo simulation includes measurement uncertainty. */
    @SerialName("cohortUncertainty")
    @get:JvmName("cohortUncertainty")
    val cohortUncertainty: Boolean? = null,
    /** Whether the Monte Carlo simulation includes biological variability. */
    @SerialName("cohortVariability")
    @get:JvmName("cohortVariability")
    val cohortVariability: Boolean? = null,
    /** Route of exposure (e.g. oral, dermal, inhalation). */
    @SerialName("route") @get:JvmName("route") val route: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun cichemId(cichemId: String?): FinalStage

        fun reference(reference: String?): FinalStage

        fun pmid(pmid: String?): FinalStage

        fun doi(doi: String?): FinalStage

        fun model(model: String?): FinalStage

        fun modelRefDoi(modelRefDoi: String?): FinalStage

        fun modelRefPmid(modelRefPmid: String?): FinalStage

        fun modelRef(modelRef: String?): FinalStage

        fun percentile(percentile: String?): FinalStage

        fun cohortSpecies(cohortSpecies: String?): FinalStage

        fun cohortSource(cohortSource: String?): FinalStage

        fun cohortDescription(cohortDescription: String?): FinalStage

        fun routeDescription(routeDescription: String?): FinalStage

        fun routeUnits(routeUnits: String?): FinalStage

        fun routeMagnitude(routeMagnitude: Double?): FinalStage

        fun iviveParameter(iviveParameter: String?): FinalStage

        fun iviveType(iviveType: String?): FinalStage

        fun iviveValue(iviveValue: Double?): FinalStage

        fun invivoforal(invivoforal: Boolean?): FinalStage

        fun httkbasis(httkbasis: String?): FinalStage

        fun iviveUnits(iviveUnits: String?): FinalStage

        fun iviveSpecies(iviveSpecies: String?): FinalStage

        fun datasourcespecies(datasourcespecies: String?): FinalStage

        fun exportDate(exportDate: LocalDate?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun cohortUncertainty(cohortUncertainty: Boolean?): FinalStage

        fun cohortVariability(cohortVariability: Boolean?): FinalStage

        fun route(route: String?): FinalStage

        fun build(): IviveFullResponse
    }

    private class Builder : FinalStage {
        private var cichemId: String? = null
        private var reference: String? = null
        private var pmid: String? = null
        private var doi: String? = null
        private var model: String? = null
        private var modelRefDoi: String? = null
        private var modelRefPmid: String? = null
        private var modelRef: String? = null
        private var percentile: String? = null
        private var cohortSpecies: String? = null
        private var cohortSource: String? = null
        private var cohortDescription: String? = null
        private var routeDescription: String? = null
        private var routeUnits: String? = null
        private var routeMagnitude: Double? = null
        private var iviveParameter: String? = null
        private var iviveType: String? = null
        private var iviveValue: Double? = null
        private var invivoforal: Boolean? = null
        private var httkbasis: String? = null
        private var iviveUnits: String? = null
        private var iviveSpecies: String? = null
        private var datasourcespecies: String? = null
        private var exportDate: LocalDate? = null
        private var dataVersion: String? = null
        private var cohortUncertainty: Boolean? = null
        private var cohortVariability: Boolean? = null
        private var route: String? = null

        constructor()

        constructor(from: IviveFullResponse) {
            cichemId = from.cichemId
            reference = from.reference
            pmid = from.pmid
            doi = from.doi
            model = from.model
            modelRefDoi = from.modelRefDoi
            modelRefPmid = from.modelRefPmid
            modelRef = from.modelRef
            percentile = from.percentile
            cohortSpecies = from.cohortSpecies
            cohortSource = from.cohortSource
            cohortDescription = from.cohortDescription
            routeDescription = from.routeDescription
            routeUnits = from.routeUnits
            routeMagnitude = from.routeMagnitude
            iviveParameter = from.iviveParameter
            iviveType = from.iviveType
            iviveValue = from.iviveValue
            invivoforal = from.invivoforal
            httkbasis = from.httkbasis
            iviveUnits = from.iviveUnits
            iviveSpecies = from.iviveSpecies
            datasourcespecies = from.datasourcespecies
            exportDate = from.exportDate
            dataVersion = from.dataVersion
            cohortUncertainty = from.cohortUncertainty
            cohortVariability = from.cohortVariability
            route = from.route
        }

        override fun cichemId(cichemId: String?): Builder = apply { this.cichemId = cichemId }

        override fun reference(reference: String?): Builder = apply { this.reference = reference }

        override fun pmid(pmid: String?): Builder = apply { this.pmid = pmid }

        override fun doi(doi: String?): Builder = apply { this.doi = doi }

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

        override fun cohortDescription(cohortDescription: String?): Builder = apply {
            this.cohortDescription = cohortDescription
        }

        override fun routeDescription(routeDescription: String?): Builder = apply {
            this.routeDescription = routeDescription
        }

        override fun routeUnits(routeUnits: String?): Builder = apply {
            this.routeUnits = routeUnits
        }

        override fun routeMagnitude(routeMagnitude: Double?): Builder = apply {
            this.routeMagnitude = routeMagnitude
        }

        override fun iviveParameter(iviveParameter: String?): Builder = apply {
            this.iviveParameter = iviveParameter
        }

        override fun iviveType(iviveType: String?): Builder = apply { this.iviveType = iviveType }

        override fun iviveValue(iviveValue: Double?): Builder = apply {
            this.iviveValue = iviveValue
        }

        override fun invivoforal(invivoforal: Boolean?): Builder = apply {
            this.invivoforal = invivoforal
        }

        override fun httkbasis(httkbasis: String?): Builder = apply { this.httkbasis = httkbasis }

        override fun iviveUnits(iviveUnits: String?): Builder = apply {
            this.iviveUnits = iviveUnits
        }

        override fun iviveSpecies(iviveSpecies: String?): Builder = apply {
            this.iviveSpecies = iviveSpecies
        }

        override fun datasourcespecies(datasourcespecies: String?): Builder = apply {
            this.datasourcespecies = datasourcespecies
        }

        override fun exportDate(exportDate: LocalDate?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun cohortUncertainty(cohortUncertainty: Boolean?): Builder = apply {
            this.cohortUncertainty = cohortUncertainty
        }

        override fun cohortVariability(cohortVariability: Boolean?): Builder = apply {
            this.cohortVariability = cohortVariability
        }

        override fun route(route: String?): Builder = apply { this.route = route }

        override fun build(): IviveFullResponse =
            IviveFullResponse(
                cichemId = cichemId,
                reference = reference,
                pmid = pmid,
                doi = doi,
                model = model,
                modelRefDoi = modelRefDoi,
                modelRefPmid = modelRefPmid,
                modelRef = modelRef,
                percentile = percentile,
                cohortSpecies = cohortSpecies,
                cohortSource = cohortSource,
                cohortDescription = cohortDescription,
                routeDescription = routeDescription,
                routeUnits = routeUnits,
                routeMagnitude = routeMagnitude,
                iviveParameter = iviveParameter,
                iviveType = iviveType,
                iviveValue = iviveValue,
                invivoforal = invivoforal,
                httkbasis = httkbasis,
                iviveUnits = iviveUnits,
                iviveSpecies = iviveSpecies,
                datasourcespecies = datasourcespecies,
                exportDate = exportDate,
                dataVersion = dataVersion,
                cohortUncertainty = cohortUncertainty,
                cohortVariability = cohortVariability,
                route = route,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is IviveFullResponse &&
                cichemId == other.cichemId &&
                reference == other.reference &&
                pmid == other.pmid &&
                doi == other.doi &&
                model == other.model &&
                modelRefDoi == other.modelRefDoi &&
                modelRefPmid == other.modelRefPmid &&
                modelRef == other.modelRef &&
                percentile == other.percentile &&
                cohortSpecies == other.cohortSpecies &&
                cohortSource == other.cohortSource &&
                cohortDescription == other.cohortDescription &&
                routeDescription == other.routeDescription &&
                routeUnits == other.routeUnits &&
                routeMagnitude == other.routeMagnitude &&
                iviveParameter == other.iviveParameter &&
                iviveType == other.iviveType &&
                iviveValue == other.iviveValue &&
                invivoforal == other.invivoforal &&
                httkbasis == other.httkbasis &&
                iviveUnits == other.iviveUnits &&
                iviveSpecies == other.iviveSpecies &&
                datasourcespecies == other.datasourcespecies &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion &&
                cohortUncertainty == other.cohortUncertainty &&
                cohortVariability == other.cohortVariability &&
                route == other.route)

    override fun hashCode(): Int =
        Objects.hash(
            cichemId,
            reference,
            pmid,
            doi,
            model,
            modelRefDoi,
            modelRefPmid,
            modelRef,
            percentile,
            cohortSpecies,
            cohortSource,
            cohortDescription,
            routeDescription,
            routeUnits,
            routeMagnitude,
            iviveParameter,
            iviveType,
            iviveValue,
            invivoforal,
            httkbasis,
            iviveUnits,
            iviveSpecies,
            datasourcespecies,
            exportDate,
            dataVersion,
            cohortUncertainty,
            cohortVariability,
            route,
        )

    override fun toString(): String =
        "IviveFullResponse{cichemId=$cichemId, reference=$reference, pmid=$pmid, doi=$doi, model=$model, modelRefDoi=$modelRefDoi, modelRefPmid=$modelRefPmid, modelRef=$modelRef, percentile=$percentile, cohortSpecies=$cohortSpecies, cohortSource=$cohortSource, cohortDescription=$cohortDescription, routeDescription=$routeDescription, routeUnits=$routeUnits, routeMagnitude=$routeMagnitude, iviveParameter=$iviveParameter, iviveType=$iviveType, iviveValue=$iviveValue, invivoforal=$invivoforal, httkbasis=$httkbasis, iviveUnits=$iviveUnits, iviveSpecies=$iviveSpecies, datasourcespecies=$datasourcespecies, exportDate=$exportDate, dataVersion=$dataVersion, cohortUncertainty=$cohortUncertainty, cohortVariability=$cohortVariability, route=$route}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<IviveFullResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
