package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Exposure card summary row from the exposure cache */
@Serializable(with = ExposureCardResponse.Serializer::class)
@KeepGeneratedSerializer
class ExposureCardResponse
private constructor(
    /** Display order for the fixed exposure card row */
    @SerialName("displayOrder") @get:JvmName("displayOrder") val displayOrder: Int? = null,
    /** Source data label for the exposure card row */
    @SerialName("sourceData") @get:JvmName("sourceData") val sourceData: String? = null,
    /** Distinct CiChem identifier count */
    @SerialName("cichemCount") @get:JvmName("cichemCount") val cichemCount: Long? = null,
    /** Distinct CiChem identifier count across all exposure card sources */
    @SerialName("totalCount") @get:JvmName("totalCount") val totalCount: Long? = null,
) : JsonSerializable {

    interface FinalStage {
        fun displayOrder(displayOrder: Int?): FinalStage

        fun sourceData(sourceData: String?): FinalStage

        fun cichemCount(cichemCount: Long?): FinalStage

        fun totalCount(totalCount: Long?): FinalStage

        fun build(): ExposureCardResponse
    }

    private class Builder : FinalStage {
        private var displayOrder: Int? = null
        private var sourceData: String? = null
        private var cichemCount: Long? = null
        private var totalCount: Long? = null

        constructor()

        constructor(from: ExposureCardResponse) {
            displayOrder = from.displayOrder
            sourceData = from.sourceData
            cichemCount = from.cichemCount
            totalCount = from.totalCount
        }

        override fun displayOrder(displayOrder: Int?): Builder = apply {
            this.displayOrder = displayOrder
        }

        override fun sourceData(sourceData: String?): Builder = apply {
            this.sourceData = sourceData
        }

        override fun cichemCount(cichemCount: Long?): Builder = apply {
            this.cichemCount = cichemCount
        }

        override fun totalCount(totalCount: Long?): Builder = apply { this.totalCount = totalCount }

        override fun build(): ExposureCardResponse =
            ExposureCardResponse(
                displayOrder = displayOrder,
                sourceData = sourceData,
                cichemCount = cichemCount,
                totalCount = totalCount,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureCardResponse &&
                displayOrder == other.displayOrder &&
                sourceData == other.sourceData &&
                cichemCount == other.cichemCount &&
                totalCount == other.totalCount)

    override fun hashCode(): Int = Objects.hash(displayOrder, sourceData, cichemCount, totalCount)

    override fun toString(): String =
        "ExposureCardResponse{displayOrder=$displayOrder, sourceData=$sourceData, cichemCount=$cichemCount, totalCount=$totalCount}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ExposureCardResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
