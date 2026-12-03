package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable(with = ExposureIntakeSummaryResponse.Serializer::class)
@KeepGeneratedSerializer
class ExposureIntakeSummaryResponse
private constructor(
    /** Demographic percentile for inference data */
    @SerialName("percentileInference")
    @get:JvmName("percentileInference")
    val percentileInference: Double? = null,
    /** Demographic rank for inference data */
    @SerialName("rankInference") @get:JvmName("rankInference") val rankInference: Double? = null,
    /** Total number of chemicals in inferences data with Total demographic */
    @SerialName("totalChemsInferences")
    @get:JvmName("totalChemsInferences")
    val totalChemsInferences: Long? = null,
    /** 50th percentile exposure value (p50) from inference data */
    @SerialName("exposureInference")
    @get:JvmName("exposureInference")
    val exposureInference: Double? = null,
    /** Method demographic percentile for prediction data */
    @SerialName("percentilePrediction")
    @get:JvmName("percentilePrediction")
    val percentilePrediction: Double? = null,
    /** Method demographic rank for prediction data */
    @SerialName("rankPrediction") @get:JvmName("rankPrediction") val rankPrediction: Double? = null,
    /**
     * Total number of chemicals in predictions data with Total demographic and SEEM3-Consensus
     * method
     */
    @SerialName("totalChemsPredictions")
    @get:JvmName("totalChemsPredictions")
    val totalChemsPredictions: Long? = null,
    /** 50th percentile exposure value (p50) from prediction data */
    @SerialName("exposurePrediction")
    @get:JvmName("exposurePrediction")
    val exposurePrediction: Double? = null,
    /** Chemical Insights Registry of Chemicals Identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    /** Exposure prediction method */
    @SerialName("method") @get:JvmName("method") val method: String? = null,
    /** Demographic group */
    @SerialName("demographic") @get:JvmName("demographic") val demographic: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun percentileInference(percentileInference: Double?): FinalStage

        fun rankInference(rankInference: Double?): FinalStage

        fun totalChemsInferences(totalChemsInferences: Long?): FinalStage

        fun exposureInference(exposureInference: Double?): FinalStage

        fun percentilePrediction(percentilePrediction: Double?): FinalStage

        fun rankPrediction(rankPrediction: Double?): FinalStage

        fun totalChemsPredictions(totalChemsPredictions: Long?): FinalStage

        fun exposurePrediction(exposurePrediction: Double?): FinalStage

        fun cichemId(cichemId: String?): FinalStage

        fun method(method: String?): FinalStage

        fun demographic(demographic: String?): FinalStage

        fun build(): ExposureIntakeSummaryResponse
    }

    private class Builder : FinalStage {
        private var percentileInference: Double? = null
        private var rankInference: Double? = null
        private var totalChemsInferences: Long? = null
        private var exposureInference: Double? = null
        private var percentilePrediction: Double? = null
        private var rankPrediction: Double? = null
        private var totalChemsPredictions: Long? = null
        private var exposurePrediction: Double? = null
        private var cichemId: String? = null
        private var method: String? = null
        private var demographic: String? = null

        constructor()

        constructor(from: ExposureIntakeSummaryResponse) {
            percentileInference = from.percentileInference
            rankInference = from.rankInference
            totalChemsInferences = from.totalChemsInferences
            exposureInference = from.exposureInference
            percentilePrediction = from.percentilePrediction
            rankPrediction = from.rankPrediction
            totalChemsPredictions = from.totalChemsPredictions
            exposurePrediction = from.exposurePrediction
            cichemId = from.cichemId
            method = from.method
            demographic = from.demographic
        }

        override fun percentileInference(percentileInference: Double?): Builder = apply {
            this.percentileInference = percentileInference
        }

        override fun rankInference(rankInference: Double?): Builder = apply {
            this.rankInference = rankInference
        }

        override fun totalChemsInferences(totalChemsInferences: Long?): Builder = apply {
            this.totalChemsInferences = totalChemsInferences
        }

        override fun exposureInference(exposureInference: Double?): Builder = apply {
            this.exposureInference = exposureInference
        }

        override fun percentilePrediction(percentilePrediction: Double?): Builder = apply {
            this.percentilePrediction = percentilePrediction
        }

        override fun rankPrediction(rankPrediction: Double?): Builder = apply {
            this.rankPrediction = rankPrediction
        }

        override fun totalChemsPredictions(totalChemsPredictions: Long?): Builder = apply {
            this.totalChemsPredictions = totalChemsPredictions
        }

        override fun exposurePrediction(exposurePrediction: Double?): Builder = apply {
            this.exposurePrediction = exposurePrediction
        }

        override fun cichemId(cichemId: String?): Builder = apply { this.cichemId = cichemId }

        override fun method(method: String?): Builder = apply { this.method = method }

        override fun demographic(demographic: String?): Builder = apply {
            this.demographic = demographic
        }

        override fun build(): ExposureIntakeSummaryResponse =
            ExposureIntakeSummaryResponse(
                percentileInference = percentileInference,
                rankInference = rankInference,
                totalChemsInferences = totalChemsInferences,
                exposureInference = exposureInference,
                percentilePrediction = percentilePrediction,
                rankPrediction = rankPrediction,
                totalChemsPredictions = totalChemsPredictions,
                exposurePrediction = exposurePrediction,
                cichemId = cichemId,
                method = method,
                demographic = demographic,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureIntakeSummaryResponse &&
                percentileInference == other.percentileInference &&
                rankInference == other.rankInference &&
                totalChemsInferences == other.totalChemsInferences &&
                exposureInference == other.exposureInference &&
                percentilePrediction == other.percentilePrediction &&
                rankPrediction == other.rankPrediction &&
                totalChemsPredictions == other.totalChemsPredictions &&
                exposurePrediction == other.exposurePrediction &&
                cichemId == other.cichemId &&
                method == other.method &&
                demographic == other.demographic)

    override fun hashCode(): Int =
        Objects.hash(
            percentileInference,
            rankInference,
            totalChemsInferences,
            exposureInference,
            percentilePrediction,
            rankPrediction,
            totalChemsPredictions,
            exposurePrediction,
            cichemId,
            method,
            demographic,
        )

    override fun toString(): String =
        "ExposureIntakeSummaryResponse{percentileInference=$percentileInference, rankInference=$rankInference, totalChemsInferences=$totalChemsInferences, exposureInference=$exposureInference, percentilePrediction=$percentilePrediction, rankPrediction=$rankPrediction, totalChemsPredictions=$totalChemsPredictions, exposurePrediction=$exposurePrediction, cichemId=$cichemId, method=$method, demographic=$demographic}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ExposureIntakeSummaryResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
