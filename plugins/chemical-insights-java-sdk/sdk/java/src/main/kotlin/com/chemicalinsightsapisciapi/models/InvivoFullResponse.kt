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

/** In vivo experimental measurements of toxicokinetic properties (including metadata). */
@Serializable(with = InvivoFullResponse.Serializer::class)
@KeepGeneratedSerializer
class InvivoFullResponse
private constructor(
    /** Internal chemical identifier used by Chemical Insights. */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    /** Description of the toxicokinetic parameter (e.g. half-life, total clearance). */
    @SerialName("invivoParameter")
    @get:JvmName("invivoParameter")
    val invivoParameter: String? = null,
    /** Value of the parameter. */
    @SerialName("invivoValue") @get:JvmName("invivoValue") val invivoValue: Double? = null,
    /** Species from which the data were derived (e.g. human, rat, mouse). */
    @SerialName("invivoSpecies") @get:JvmName("invivoSpecies") val invivoSpecies: String? = null,
    /** Units of the parameter value. */
    @SerialName("invivoUnits") @get:JvmName("invivoUnits") val invivoUnits: String? = null,
    /** Digital Object Identifier (DOI) of the reference, if available. */
    @SerialName("doi") @get:JvmName("doi") val doi: String? = null,
    /** PubMed ID (PMID) of the reference, if available. */
    @SerialName("pmid") @get:JvmName("pmid") val pmid: String? = null,
    /** Citation text for the reference. */
    @SerialName("reference") @get:JvmName("reference") val reference: String? = null,
    /** Date this materialized view was refreshed/exported. */
    @SerialName("exportDate")
    @get:JvmName("exportDate")
    val exportDate: @Contextual LocalDate? = null,
    /** Semantic version of the data contract for this materialized view. */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun cichemId(cichemId: String?): FinalStage

        fun invivoParameter(invivoParameter: String?): FinalStage

        fun invivoValue(invivoValue: Double?): FinalStage

        fun invivoSpecies(invivoSpecies: String?): FinalStage

        fun invivoUnits(invivoUnits: String?): FinalStage

        fun doi(doi: String?): FinalStage

        fun pmid(pmid: String?): FinalStage

        fun reference(reference: String?): FinalStage

        fun exportDate(exportDate: LocalDate?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun build(): InvivoFullResponse
    }

    private class Builder : FinalStage {
        private var cichemId: String? = null
        private var invivoParameter: String? = null
        private var invivoValue: Double? = null
        private var invivoSpecies: String? = null
        private var invivoUnits: String? = null
        private var doi: String? = null
        private var pmid: String? = null
        private var reference: String? = null
        private var exportDate: LocalDate? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: InvivoFullResponse) {
            cichemId = from.cichemId
            invivoParameter = from.invivoParameter
            invivoValue = from.invivoValue
            invivoSpecies = from.invivoSpecies
            invivoUnits = from.invivoUnits
            doi = from.doi
            pmid = from.pmid
            reference = from.reference
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun cichemId(cichemId: String?): Builder = apply { this.cichemId = cichemId }

        override fun invivoParameter(invivoParameter: String?): Builder = apply {
            this.invivoParameter = invivoParameter
        }

        override fun invivoValue(invivoValue: Double?): Builder = apply {
            this.invivoValue = invivoValue
        }

        override fun invivoSpecies(invivoSpecies: String?): Builder = apply {
            this.invivoSpecies = invivoSpecies
        }

        override fun invivoUnits(invivoUnits: String?): Builder = apply {
            this.invivoUnits = invivoUnits
        }

        override fun doi(doi: String?): Builder = apply { this.doi = doi }

        override fun pmid(pmid: String?): Builder = apply { this.pmid = pmid }

        override fun reference(reference: String?): Builder = apply { this.reference = reference }

        override fun exportDate(exportDate: LocalDate?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): InvivoFullResponse =
            InvivoFullResponse(
                cichemId = cichemId,
                invivoParameter = invivoParameter,
                invivoValue = invivoValue,
                invivoSpecies = invivoSpecies,
                invivoUnits = invivoUnits,
                doi = doi,
                pmid = pmid,
                reference = reference,
                exportDate = exportDate,
                dataVersion = dataVersion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is InvivoFullResponse &&
                cichemId == other.cichemId &&
                invivoParameter == other.invivoParameter &&
                invivoValue == other.invivoValue &&
                invivoSpecies == other.invivoSpecies &&
                invivoUnits == other.invivoUnits &&
                doi == other.doi &&
                pmid == other.pmid &&
                reference == other.reference &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            cichemId,
            invivoParameter,
            invivoValue,
            invivoSpecies,
            invivoUnits,
            doi,
            pmid,
            reference,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "InvivoFullResponse{cichemId=$cichemId, invivoParameter=$invivoParameter, invivoValue=$invivoValue, invivoSpecies=$invivoSpecies, invivoUnits=$invivoUnits, doi=$doi, pmid=$pmid, reference=$reference, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<InvivoFullResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
