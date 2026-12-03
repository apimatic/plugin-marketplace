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

/** Summary of commercial or consumer use categories in EPA CDR */
@Serializable(with = CdrConsumerSummaryResponse.Serializer::class)
@KeepGeneratedSerializer
class CdrConsumerSummaryResponse
private constructor(
    /** Table primary key */
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    /** Chemical Insights Registry of Chemicals Identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    /** Consumer or commercial product category in which chemical is used, as reported in EPA CDR */
    @SerialName("consumerCommercialProductCategory")
    @get:JvmName("consumerCommercialProductCategory")
    val consumerCommercialProductCategory: String? = null,
    /** Number of CDR facilities reporting category */
    @SerialName("numFacilities") @get:JvmName("numFacilities") val numFacilities: Int? = null,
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

        fun consumerCommercialProductCategory(
            consumerCommercialProductCategory: String?
        ): FinalStage

        fun numFacilities(numFacilities: Int?): FinalStage

        fun exportDate(exportDate: OffsetDateTime?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun shortCategory(shortCategory: String?): FinalStage

        fun build(): CdrConsumerSummaryResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var consumerCommercialProductCategory: String? = null
        private var numFacilities: Int? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null
        private var shortCategory: String? = null

        constructor()

        constructor(from: CdrConsumerSummaryResponse) {
            id = from.id
            cichemId = from.cichemId
            consumerCommercialProductCategory = from.consumerCommercialProductCategory
            numFacilities = from.numFacilities
            exportDate = from.exportDate
            dataVersion = from.dataVersion
            shortCategory = from.shortCategory
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String?): Builder = apply { this.cichemId = cichemId }

        override fun consumerCommercialProductCategory(
            consumerCommercialProductCategory: String?
        ): Builder = apply {
            this.consumerCommercialProductCategory = consumerCommercialProductCategory
        }

        override fun numFacilities(numFacilities: Int?): Builder = apply {
            this.numFacilities = numFacilities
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

        override fun build(): CdrConsumerSummaryResponse =
            CdrConsumerSummaryResponse(
                id = id,
                cichemId = cichemId,
                consumerCommercialProductCategory = consumerCommercialProductCategory,
                numFacilities = numFacilities,
                exportDate = exportDate,
                dataVersion = dataVersion,
                shortCategory = shortCategory,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CdrConsumerSummaryResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                consumerCommercialProductCategory == other.consumerCommercialProductCategory &&
                numFacilities == other.numFacilities &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion &&
                shortCategory == other.shortCategory)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            consumerCommercialProductCategory,
            numFacilities,
            exportDate,
            dataVersion,
            shortCategory,
        )

    override fun toString(): String =
        "CdrConsumerSummaryResponse{id=$id, cichemId=$cichemId, consumerCommercialProductCategory=$consumerCommercialProductCategory, numFacilities=$numFacilities, exportDate=$exportDate, dataVersion=$dataVersion, shortCategory=$shortCategory}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CdrConsumerSummaryResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
