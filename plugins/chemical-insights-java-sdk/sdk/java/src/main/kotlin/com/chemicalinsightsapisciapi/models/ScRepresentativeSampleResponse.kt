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

/** Representative sc sample per (aeid, substance): consensus hitcall at lowest tested conc. */
@Serializable(with = ScRepresentativeSampleResponse.Serializer::class)
@KeepGeneratedSerializer
class ScRepresentativeSampleResponse
private constructor(
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    @SerialName("dsstoxSubstanceId")
    @get:JvmName("dsstoxSubstanceId")
    val dsstoxSubstanceId: String? = null,
    @SerialName("aeid") @get:JvmName("aeid") val aeid: Long? = null,
    @SerialName("assayComponentEndpointName")
    @get:JvmName("assayComponentEndpointName")
    val assayComponentEndpointName: String? = null,
    @SerialName("conc") @get:JvmName("conc") val conc: Double? = null,
    @SerialName("resp") @get:JvmName("resp") val resp: Double? = null,
    @SerialName("bmad") @get:JvmName("bmad") val bmad: Double? = null,
    @SerialName("maxMed") @get:JvmName("maxMed") val maxMed: Double? = null,
    @SerialName("coff") @get:JvmName("coff") val coff: Double? = null,
    @SerialName("hitc") @get:JvmName("hitc") val hitc: Double? = null,
    @SerialName("spid") @get:JvmName("spid") val spid: String? = null,
    @SerialName("chid") @get:JvmName("chid") val chid: Int? = null,
    @SerialName("s1id") @get:JvmName("s1Id") val s1Id: Long? = null,
    @SerialName("s2id") @get:JvmName("s2Id") val s2Id: Long? = null,
    @SerialName("exportDate")
    @get:JvmName("exportDate")
    val exportDate: @Contextual OffsetDateTime? = null,
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: Long?): FinalStage

        fun cichemId(cichemId: String?): FinalStage

        fun dsstoxSubstanceId(dsstoxSubstanceId: String?): FinalStage

        fun aeid(aeid: Long?): FinalStage

        fun assayComponentEndpointName(assayComponentEndpointName: String?): FinalStage

        fun conc(conc: Double?): FinalStage

        fun resp(resp: Double?): FinalStage

        fun bmad(bmad: Double?): FinalStage

        fun maxMed(maxMed: Double?): FinalStage

        fun coff(coff: Double?): FinalStage

        fun hitc(hitc: Double?): FinalStage

        fun spid(spid: String?): FinalStage

        fun chid(chid: Int?): FinalStage

        fun s1Id(s1Id: Long?): FinalStage

        fun s2Id(s2Id: Long?): FinalStage

        fun exportDate(exportDate: OffsetDateTime?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun build(): ScRepresentativeSampleResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var dsstoxSubstanceId: String? = null
        private var aeid: Long? = null
        private var assayComponentEndpointName: String? = null
        private var conc: Double? = null
        private var resp: Double? = null
        private var bmad: Double? = null
        private var maxMed: Double? = null
        private var coff: Double? = null
        private var hitc: Double? = null
        private var spid: String? = null
        private var chid: Int? = null
        private var s1Id: Long? = null
        private var s2Id: Long? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: ScRepresentativeSampleResponse) {
            id = from.id
            cichemId = from.cichemId
            dsstoxSubstanceId = from.dsstoxSubstanceId
            aeid = from.aeid
            assayComponentEndpointName = from.assayComponentEndpointName
            conc = from.conc
            resp = from.resp
            bmad = from.bmad
            maxMed = from.maxMed
            coff = from.coff
            hitc = from.hitc
            spid = from.spid
            chid = from.chid
            s1Id = from.s1Id
            s2Id = from.s2Id
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String?): Builder = apply { this.cichemId = cichemId }

        override fun dsstoxSubstanceId(dsstoxSubstanceId: String?): Builder = apply {
            this.dsstoxSubstanceId = dsstoxSubstanceId
        }

        override fun aeid(aeid: Long?): Builder = apply { this.aeid = aeid }

        override fun assayComponentEndpointName(assayComponentEndpointName: String?): Builder =
            apply {
                this.assayComponentEndpointName = assayComponentEndpointName
            }

        override fun conc(conc: Double?): Builder = apply { this.conc = conc }

        override fun resp(resp: Double?): Builder = apply { this.resp = resp }

        override fun bmad(bmad: Double?): Builder = apply { this.bmad = bmad }

        override fun maxMed(maxMed: Double?): Builder = apply { this.maxMed = maxMed }

        override fun coff(coff: Double?): Builder = apply { this.coff = coff }

        override fun hitc(hitc: Double?): Builder = apply { this.hitc = hitc }

        override fun spid(spid: String?): Builder = apply { this.spid = spid }

        override fun chid(chid: Int?): Builder = apply { this.chid = chid }

        override fun s1Id(s1Id: Long?): Builder = apply { this.s1Id = s1Id }

        override fun s2Id(s2Id: Long?): Builder = apply { this.s2Id = s2Id }

        override fun exportDate(exportDate: OffsetDateTime?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): ScRepresentativeSampleResponse =
            ScRepresentativeSampleResponse(
                id = id,
                cichemId = cichemId,
                dsstoxSubstanceId = dsstoxSubstanceId,
                aeid = aeid,
                assayComponentEndpointName = assayComponentEndpointName,
                conc = conc,
                resp = resp,
                bmad = bmad,
                maxMed = maxMed,
                coff = coff,
                hitc = hitc,
                spid = spid,
                chid = chid,
                s1Id = s1Id,
                s2Id = s2Id,
                exportDate = exportDate,
                dataVersion = dataVersion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ScRepresentativeSampleResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                dsstoxSubstanceId == other.dsstoxSubstanceId &&
                aeid == other.aeid &&
                assayComponentEndpointName == other.assayComponentEndpointName &&
                conc == other.conc &&
                resp == other.resp &&
                bmad == other.bmad &&
                maxMed == other.maxMed &&
                coff == other.coff &&
                hitc == other.hitc &&
                spid == other.spid &&
                chid == other.chid &&
                s1Id == other.s1Id &&
                s2Id == other.s2Id &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            dsstoxSubstanceId,
            aeid,
            assayComponentEndpointName,
            conc,
            resp,
            bmad,
            maxMed,
            coff,
            hitc,
            spid,
            chid,
            s1Id,
            s2Id,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "ScRepresentativeSampleResponse{id=$id, cichemId=$cichemId, dsstoxSubstanceId=$dsstoxSubstanceId, aeid=$aeid, assayComponentEndpointName=$assayComponentEndpointName, conc=$conc, resp=$resp, bmad=$bmad, maxMed=$maxMed, coff=$coff, hitc=$hitc, spid=$spid, chid=$chid, s1Id=$s1Id, s2Id=$s2Id, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ScRepresentativeSampleResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
