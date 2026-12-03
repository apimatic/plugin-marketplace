package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** HTTK and IVIVE metrics including chemical counts, in-vivo data, and HTTK measurements */
@Serializable(with = HttkMetricsResponse.Serializer::class)
@KeepGeneratedSerializer
class HttkMetricsResponse
private constructor(
    /** Metric group category */
    @SerialName("metricGroup") @get:JvmName("metricGroup") val metricGroup: String? = null,
    /** Metric name within the group */
    @SerialName("metricName") @get:JvmName("metricName") val metricName: String? = null,
    /** Count of records for this metric */
    @SerialName("resultCount") @get:JvmName("resultCount") val resultCount: Long? = null,
) : JsonSerializable {

    interface FinalStage {
        fun metricGroup(metricGroup: String?): FinalStage

        fun metricName(metricName: String?): FinalStage

        fun resultCount(resultCount: Long?): FinalStage

        fun build(): HttkMetricsResponse
    }

    private class Builder : FinalStage {
        private var metricGroup: String? = null
        private var metricName: String? = null
        private var resultCount: Long? = null

        constructor()

        constructor(from: HttkMetricsResponse) {
            metricGroup = from.metricGroup
            metricName = from.metricName
            resultCount = from.resultCount
        }

        override fun metricGroup(metricGroup: String?): Builder = apply {
            this.metricGroup = metricGroup
        }

        override fun metricName(metricName: String?): Builder = apply {
            this.metricName = metricName
        }

        override fun resultCount(resultCount: Long?): Builder = apply {
            this.resultCount = resultCount
        }

        override fun build(): HttkMetricsResponse =
            HttkMetricsResponse(
                metricGroup = metricGroup,
                metricName = metricName,
                resultCount = resultCount,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HttkMetricsResponse &&
                metricGroup == other.metricGroup &&
                metricName == other.metricName &&
                resultCount == other.resultCount)

    override fun hashCode(): Int = Objects.hash(metricGroup, metricName, resultCount)

    override fun toString(): String =
        "HttkMetricsResponse{metricGroup=$metricGroup, metricName=$metricName, resultCount=$resultCount}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<HttkMetricsResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
