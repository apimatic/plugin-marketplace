package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Skin sensitization search result */
@Serializable(with = SkinSensitizationSummaryResponse.Serializer::class)
@KeepGeneratedSerializer
class SkinSensitizationSummaryResponse
private constructor(
    /** Chemical Insights Unique Chemical ID */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    /** Detailed classification of the result */
    @SerialName("classification") @get:JvmName("classification") val classification: String? = null,
    /** Endpoint reported */
    @SerialName("endpoint") @get:JvmName("endpoint") val endpoint: String? = null,
    /** Textual description of the result */
    @SerialName("resultText") @get:JvmName("resultText") val resultText: String? = null,
    /** Summary score (L, M, H, VH, NC) */
    @SerialName("score") @get:JvmName("score") val score: String? = null,
    /** Common name of the species */
    @SerialName("species") @get:JvmName("species") val species: String? = null,
    /** Report year */
    @SerialName("year") @get:JvmName("year") val year: Int? = null,
    /** The institution or group that the observation was taken from to insert into toxval */
    @SerialName("source") @get:JvmName("source") val source: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun cichemId(cichemId: String?): FinalStage

        fun classification(classification: String?): FinalStage

        fun endpoint(endpoint: String?): FinalStage

        fun resultText(resultText: String?): FinalStage

        fun score(score: String?): FinalStage

        fun species(species: String?): FinalStage

        fun year(year: Int?): FinalStage

        fun source(source: String?): FinalStage

        fun build(): SkinSensitizationSummaryResponse
    }

    private class Builder : FinalStage {
        private var cichemId: String? = null
        private var classification: String? = null
        private var endpoint: String? = null
        private var resultText: String? = null
        private var score: String? = null
        private var species: String? = null
        private var year: Int? = null
        private var source: String? = null

        constructor()

        constructor(from: SkinSensitizationSummaryResponse) {
            cichemId = from.cichemId
            classification = from.classification
            endpoint = from.endpoint
            resultText = from.resultText
            score = from.score
            species = from.species
            year = from.year
            source = from.source
        }

        override fun cichemId(cichemId: String?): Builder = apply { this.cichemId = cichemId }

        override fun classification(classification: String?): Builder = apply {
            this.classification = classification
        }

        override fun endpoint(endpoint: String?): Builder = apply { this.endpoint = endpoint }

        override fun resultText(resultText: String?): Builder = apply {
            this.resultText = resultText
        }

        override fun score(score: String?): Builder = apply { this.score = score }

        override fun species(species: String?): Builder = apply { this.species = species }

        override fun year(year: Int?): Builder = apply { this.year = year }

        override fun source(source: String?): Builder = apply { this.source = source }

        override fun build(): SkinSensitizationSummaryResponse =
            SkinSensitizationSummaryResponse(
                cichemId = cichemId,
                classification = classification,
                endpoint = endpoint,
                resultText = resultText,
                score = score,
                species = species,
                year = year,
                source = source,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SkinSensitizationSummaryResponse &&
                cichemId == other.cichemId &&
                classification == other.classification &&
                endpoint == other.endpoint &&
                resultText == other.resultText &&
                score == other.score &&
                species == other.species &&
                year == other.year &&
                source == other.source)

    override fun hashCode(): Int =
        Objects.hash(cichemId, classification, endpoint, resultText, score, species, year, source)

    override fun toString(): String =
        "SkinSensitizationSummaryResponse{cichemId=$cichemId, classification=$classification, endpoint=$endpoint, resultText=$resultText, score=$score, species=$species, year=$year, source=$source}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SkinSensitizationSummaryResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
