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

/** Minimum bioactive concentrations (MBC) and MBC-derived AEDs per substance. */
@Serializable(with = MinimumBioactivityResponse.Serializer::class)
@KeepGeneratedSerializer
class MinimumBioactivityResponse
private constructor(
    /** Surrogate bigint row key for this materialized view (ROW_NUMBER) */
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    /** CIChem checksum chemical identifier used to join to CIRI chemical records */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    /** DSSTox substance identifier (DTXSID) for the tested chemical */
    @SerialName("dsstoxSubstanceId")
    @get:JvmName("dsstoxSubstanceId")
    val dsstoxSubstanceId: String? = null,
    /** Minimum bioactive concentration across the targeted assay battery (uM) */
    @SerialName("mbcTargetedBattery")
    @get:JvmName("mbcTargetedBattery")
    val mbcTargetedBattery: Double? = null,
    /** 5th-percentile ACC minimum bioactive concentration (uM) */
    @SerialName("mbcAccP05") @get:JvmName("mbcAccP05") val mbcAccP05: Double? = null,
    /** 5th-percentile AC50 minimum bioactive concentration (uM) */
    @SerialName("mbcAc50P05") @get:JvmName("mbcAc50P05") val mbcAc50P05: Double? = null,
    /** AED of the targeted-battery MBC, sum-of-clearances 50th-pct Css (mg/kg/day) */
    @SerialName("mbcTargetedBatteryAedSumcl50")
    @get:JvmName("mbcTargetedBatteryAedSumcl50")
    val mbcTargetedBatteryAedSumcl50: Double? = null,
    /** AED of the 5th-pct ACC MBC, sum-of-clearances 50th-pct Css (mg/kg/day) */
    @SerialName("mbcAccP05AedSumcl50")
    @get:JvmName("mbcAccP05AedSumcl50")
    val mbcAccP05AedSumcl50: Double? = null,
    /** AED of the 5th-pct AC50 MBC, sum-of-clearances 50th-pct Css (mg/kg/day) */
    @SerialName("mbcAc50P05AedSumcl50")
    @get:JvmName("mbcAc50P05AedSumcl50")
    val mbcAc50P05AedSumcl50: Double? = null,
    /** AED of the targeted-battery MBC, sum-of-clearances 95th-pct Css (mg/kg/day) */
    @SerialName("mbcTargetedBatteryAedSumcl95")
    @get:JvmName("mbcTargetedBatteryAedSumcl95")
    val mbcTargetedBatteryAedSumcl95: Double? = null,
    /** AED of the 5th-pct ACC MBC, sum-of-clearances 95th-pct Css (mg/kg/day) */
    @SerialName("mbcAccP05AedSumcl95")
    @get:JvmName("mbcAccP05AedSumcl95")
    val mbcAccP05AedSumcl95: Double? = null,
    /** AED of the 5th-pct AC50 MBC, sum-of-clearances 95th-pct Css (mg/kg/day) */
    @SerialName("mbcAc50P05AedSumcl95")
    @get:JvmName("mbcAc50P05AedSumcl95")
    val mbcAc50P05AedSumcl95: Double? = null,
    /** Date the source data were exported from invitrodb/HTTK */
    @SerialName("exportDate")
    @get:JvmName("exportDate")
    val exportDate: @Contextual OffsetDateTime? = null,
    /** Version tag of the served data snapshot */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: Long?): FinalStage

        fun cichemId(cichemId: String?): FinalStage

        fun dsstoxSubstanceId(dsstoxSubstanceId: String?): FinalStage

        fun mbcTargetedBattery(mbcTargetedBattery: Double?): FinalStage

        fun mbcAccP05(mbcAccP05: Double?): FinalStage

        fun mbcAc50P05(mbcAc50P05: Double?): FinalStage

        fun mbcTargetedBatteryAedSumcl50(mbcTargetedBatteryAedSumcl50: Double?): FinalStage

        fun mbcAccP05AedSumcl50(mbcAccP05AedSumcl50: Double?): FinalStage

        fun mbcAc50P05AedSumcl50(mbcAc50P05AedSumcl50: Double?): FinalStage

        fun mbcTargetedBatteryAedSumcl95(mbcTargetedBatteryAedSumcl95: Double?): FinalStage

        fun mbcAccP05AedSumcl95(mbcAccP05AedSumcl95: Double?): FinalStage

        fun mbcAc50P05AedSumcl95(mbcAc50P05AedSumcl95: Double?): FinalStage

        fun exportDate(exportDate: OffsetDateTime?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun build(): MinimumBioactivityResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var dsstoxSubstanceId: String? = null
        private var mbcTargetedBattery: Double? = null
        private var mbcAccP05: Double? = null
        private var mbcAc50P05: Double? = null
        private var mbcTargetedBatteryAedSumcl50: Double? = null
        private var mbcAccP05AedSumcl50: Double? = null
        private var mbcAc50P05AedSumcl50: Double? = null
        private var mbcTargetedBatteryAedSumcl95: Double? = null
        private var mbcAccP05AedSumcl95: Double? = null
        private var mbcAc50P05AedSumcl95: Double? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: MinimumBioactivityResponse) {
            id = from.id
            cichemId = from.cichemId
            dsstoxSubstanceId = from.dsstoxSubstanceId
            mbcTargetedBattery = from.mbcTargetedBattery
            mbcAccP05 = from.mbcAccP05
            mbcAc50P05 = from.mbcAc50P05
            mbcTargetedBatteryAedSumcl50 = from.mbcTargetedBatteryAedSumcl50
            mbcAccP05AedSumcl50 = from.mbcAccP05AedSumcl50
            mbcAc50P05AedSumcl50 = from.mbcAc50P05AedSumcl50
            mbcTargetedBatteryAedSumcl95 = from.mbcTargetedBatteryAedSumcl95
            mbcAccP05AedSumcl95 = from.mbcAccP05AedSumcl95
            mbcAc50P05AedSumcl95 = from.mbcAc50P05AedSumcl95
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String?): Builder = apply { this.cichemId = cichemId }

        override fun dsstoxSubstanceId(dsstoxSubstanceId: String?): Builder = apply {
            this.dsstoxSubstanceId = dsstoxSubstanceId
        }

        override fun mbcTargetedBattery(mbcTargetedBattery: Double?): Builder = apply {
            this.mbcTargetedBattery = mbcTargetedBattery
        }

        override fun mbcAccP05(mbcAccP05: Double?): Builder = apply { this.mbcAccP05 = mbcAccP05 }

        override fun mbcAc50P05(mbcAc50P05: Double?): Builder = apply {
            this.mbcAc50P05 = mbcAc50P05
        }

        override fun mbcTargetedBatteryAedSumcl50(mbcTargetedBatteryAedSumcl50: Double?): Builder =
            apply {
                this.mbcTargetedBatteryAedSumcl50 = mbcTargetedBatteryAedSumcl50
            }

        override fun mbcAccP05AedSumcl50(mbcAccP05AedSumcl50: Double?): Builder = apply {
            this.mbcAccP05AedSumcl50 = mbcAccP05AedSumcl50
        }

        override fun mbcAc50P05AedSumcl50(mbcAc50P05AedSumcl50: Double?): Builder = apply {
            this.mbcAc50P05AedSumcl50 = mbcAc50P05AedSumcl50
        }

        override fun mbcTargetedBatteryAedSumcl95(mbcTargetedBatteryAedSumcl95: Double?): Builder =
            apply {
                this.mbcTargetedBatteryAedSumcl95 = mbcTargetedBatteryAedSumcl95
            }

        override fun mbcAccP05AedSumcl95(mbcAccP05AedSumcl95: Double?): Builder = apply {
            this.mbcAccP05AedSumcl95 = mbcAccP05AedSumcl95
        }

        override fun mbcAc50P05AedSumcl95(mbcAc50P05AedSumcl95: Double?): Builder = apply {
            this.mbcAc50P05AedSumcl95 = mbcAc50P05AedSumcl95
        }

        override fun exportDate(exportDate: OffsetDateTime?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): MinimumBioactivityResponse =
            MinimumBioactivityResponse(
                id = id,
                cichemId = cichemId,
                dsstoxSubstanceId = dsstoxSubstanceId,
                mbcTargetedBattery = mbcTargetedBattery,
                mbcAccP05 = mbcAccP05,
                mbcAc50P05 = mbcAc50P05,
                mbcTargetedBatteryAedSumcl50 = mbcTargetedBatteryAedSumcl50,
                mbcAccP05AedSumcl50 = mbcAccP05AedSumcl50,
                mbcAc50P05AedSumcl50 = mbcAc50P05AedSumcl50,
                mbcTargetedBatteryAedSumcl95 = mbcTargetedBatteryAedSumcl95,
                mbcAccP05AedSumcl95 = mbcAccP05AedSumcl95,
                mbcAc50P05AedSumcl95 = mbcAc50P05AedSumcl95,
                exportDate = exportDate,
                dataVersion = dataVersion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is MinimumBioactivityResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                dsstoxSubstanceId == other.dsstoxSubstanceId &&
                mbcTargetedBattery == other.mbcTargetedBattery &&
                mbcAccP05 == other.mbcAccP05 &&
                mbcAc50P05 == other.mbcAc50P05 &&
                mbcTargetedBatteryAedSumcl50 == other.mbcTargetedBatteryAedSumcl50 &&
                mbcAccP05AedSumcl50 == other.mbcAccP05AedSumcl50 &&
                mbcAc50P05AedSumcl50 == other.mbcAc50P05AedSumcl50 &&
                mbcTargetedBatteryAedSumcl95 == other.mbcTargetedBatteryAedSumcl95 &&
                mbcAccP05AedSumcl95 == other.mbcAccP05AedSumcl95 &&
                mbcAc50P05AedSumcl95 == other.mbcAc50P05AedSumcl95 &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            dsstoxSubstanceId,
            mbcTargetedBattery,
            mbcAccP05,
            mbcAc50P05,
            mbcTargetedBatteryAedSumcl50,
            mbcAccP05AedSumcl50,
            mbcAc50P05AedSumcl50,
            mbcTargetedBatteryAedSumcl95,
            mbcAccP05AedSumcl95,
            mbcAc50P05AedSumcl95,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "MinimumBioactivityResponse{id=$id, cichemId=$cichemId, dsstoxSubstanceId=$dsstoxSubstanceId, mbcTargetedBattery=$mbcTargetedBattery, mbcAccP05=$mbcAccP05, mbcAc50P05=$mbcAc50P05, mbcTargetedBatteryAedSumcl50=$mbcTargetedBatteryAedSumcl50, mbcAccP05AedSumcl50=$mbcAccP05AedSumcl50, mbcAc50P05AedSumcl50=$mbcAc50P05AedSumcl50, mbcTargetedBatteryAedSumcl95=$mbcTargetedBatteryAedSumcl95, mbcAccP05AedSumcl95=$mbcAccP05AedSumcl95, mbcAc50P05AedSumcl95=$mbcAc50P05AedSumcl95, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<MinimumBioactivityResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
