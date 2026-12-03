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

/**
 * Predicted functional use for chemicals in CiExpo-Use based on Quantitative Structure Use
 * Relationship models of Phillips et al., doi: 10.1039/C6GC02744J
 */
@Serializable(with = PredictedFunctionalUseResponse.Serializer::class)
@KeepGeneratedSerializer
class PredictedFunctionalUseResponse
private constructor(
    /** Table primary key */
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    /** Chemical Insights Registry of Chemicals Identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    /** Harmonized functional use as defined in Phillips et al., doi: 10.1039/C6GC02744J */
    @SerialName("harmonizedFunctionalUse")
    @get:JvmName("harmonizedFunctionalUse")
    val harmonizedFunctionalUse: String? = null,
    /**
     * Probability of the chemical having the harmonized functional use, as predicted by the QSUR
     * model in Phillips et al., doi: 10.1039/C6GC02744J
     */
    @SerialName("probability") @get:JvmName("probability") val probability: Double? = null,
    /** Date exported from database */
    @SerialName("exportDate")
    @get:JvmName("exportDate")
    val exportDate: @Contextual OffsetDateTime? = null,
    /** Database version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: Long?): FinalStage

        fun cichemId(cichemId: String?): FinalStage

        fun harmonizedFunctionalUse(harmonizedFunctionalUse: String?): FinalStage

        fun probability(probability: Double?): FinalStage

        fun exportDate(exportDate: OffsetDateTime?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun build(): PredictedFunctionalUseResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var harmonizedFunctionalUse: String? = null
        private var probability: Double? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: PredictedFunctionalUseResponse) {
            id = from.id
            cichemId = from.cichemId
            harmonizedFunctionalUse = from.harmonizedFunctionalUse
            probability = from.probability
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String?): Builder = apply { this.cichemId = cichemId }

        override fun harmonizedFunctionalUse(harmonizedFunctionalUse: String?): Builder = apply {
            this.harmonizedFunctionalUse = harmonizedFunctionalUse
        }

        override fun probability(probability: Double?): Builder = apply {
            this.probability = probability
        }

        override fun exportDate(exportDate: OffsetDateTime?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): PredictedFunctionalUseResponse =
            PredictedFunctionalUseResponse(
                id = id,
                cichemId = cichemId,
                harmonizedFunctionalUse = harmonizedFunctionalUse,
                probability = probability,
                exportDate = exportDate,
                dataVersion = dataVersion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PredictedFunctionalUseResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                harmonizedFunctionalUse == other.harmonizedFunctionalUse &&
                probability == other.probability &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(id, cichemId, harmonizedFunctionalUse, probability, exportDate, dataVersion)

    override fun toString(): String =
        "PredictedFunctionalUseResponse{id=$id, cichemId=$cichemId, harmonizedFunctionalUse=$harmonizedFunctionalUse, probability=$probability, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PredictedFunctionalUseResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
