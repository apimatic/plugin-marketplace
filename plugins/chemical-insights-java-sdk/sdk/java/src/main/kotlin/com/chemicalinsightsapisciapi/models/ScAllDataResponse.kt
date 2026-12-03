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
 * Single-concentration (sc) points joined to chemical/sample and endpoint; one row per sc1 point.
 */
@Serializable(with = ScAllDataResponse.Serializer::class)
@KeepGeneratedSerializer
class ScAllDataResponse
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
    @SerialName("acid") @get:JvmName("acid") val acid: Int? = null,
    @SerialName("conc") @get:JvmName("conc") val conc: Double? = null,
    @SerialName("bval") @get:JvmName("bval") val bval: Double? = null,
    @SerialName("pval") @get:JvmName("pval") val pval: Double? = null,
    @SerialName("resp") @get:JvmName("resp") val resp: Double? = null,
    @SerialName("bmad") @get:JvmName("bmad") val bmad: Double? = null,
    @SerialName("maxMed") @get:JvmName("maxMed") val maxMed: Double? = null,
    @SerialName("coff") @get:JvmName("coff") val coff: Double? = null,
    @SerialName("hitc") @get:JvmName("hitc") val hitc: Double? = null,
    @SerialName("tmpi") @get:JvmName("tmpi") val tmpi: Int? = null,
    @SerialName("chid") @get:JvmName("chid") val chid: Int? = null,
    @SerialName("spid") @get:JvmName("spid") val spid: String? = null,
    @SerialName("s0id") @get:JvmName("s0Id") val s0Id: Long? = null,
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

        fun acid(acid: Int?): FinalStage

        fun conc(conc: Double?): FinalStage

        fun bval(bval: Double?): FinalStage

        fun pval(pval: Double?): FinalStage

        fun resp(resp: Double?): FinalStage

        fun bmad(bmad: Double?): FinalStage

        fun maxMed(maxMed: Double?): FinalStage

        fun coff(coff: Double?): FinalStage

        fun hitc(hitc: Double?): FinalStage

        fun tmpi(tmpi: Int?): FinalStage

        fun chid(chid: Int?): FinalStage

        fun spid(spid: String?): FinalStage

        fun s0Id(s0Id: Long?): FinalStage

        fun s1Id(s1Id: Long?): FinalStage

        fun s2Id(s2Id: Long?): FinalStage

        fun exportDate(exportDate: OffsetDateTime?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun build(): ScAllDataResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var dsstoxSubstanceId: String? = null
        private var aeid: Long? = null
        private var assayComponentEndpointName: String? = null
        private var acid: Int? = null
        private var conc: Double? = null
        private var bval: Double? = null
        private var pval: Double? = null
        private var resp: Double? = null
        private var bmad: Double? = null
        private var maxMed: Double? = null
        private var coff: Double? = null
        private var hitc: Double? = null
        private var tmpi: Int? = null
        private var chid: Int? = null
        private var spid: String? = null
        private var s0Id: Long? = null
        private var s1Id: Long? = null
        private var s2Id: Long? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: ScAllDataResponse) {
            id = from.id
            cichemId = from.cichemId
            dsstoxSubstanceId = from.dsstoxSubstanceId
            aeid = from.aeid
            assayComponentEndpointName = from.assayComponentEndpointName
            acid = from.acid
            conc = from.conc
            bval = from.bval
            pval = from.pval
            resp = from.resp
            bmad = from.bmad
            maxMed = from.maxMed
            coff = from.coff
            hitc = from.hitc
            tmpi = from.tmpi
            chid = from.chid
            spid = from.spid
            s0Id = from.s0Id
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

        override fun acid(acid: Int?): Builder = apply { this.acid = acid }

        override fun conc(conc: Double?): Builder = apply { this.conc = conc }

        override fun bval(bval: Double?): Builder = apply { this.bval = bval }

        override fun pval(pval: Double?): Builder = apply { this.pval = pval }

        override fun resp(resp: Double?): Builder = apply { this.resp = resp }

        override fun bmad(bmad: Double?): Builder = apply { this.bmad = bmad }

        override fun maxMed(maxMed: Double?): Builder = apply { this.maxMed = maxMed }

        override fun coff(coff: Double?): Builder = apply { this.coff = coff }

        override fun hitc(hitc: Double?): Builder = apply { this.hitc = hitc }

        override fun tmpi(tmpi: Int?): Builder = apply { this.tmpi = tmpi }

        override fun chid(chid: Int?): Builder = apply { this.chid = chid }

        override fun spid(spid: String?): Builder = apply { this.spid = spid }

        override fun s0Id(s0Id: Long?): Builder = apply { this.s0Id = s0Id }

        override fun s1Id(s1Id: Long?): Builder = apply { this.s1Id = s1Id }

        override fun s2Id(s2Id: Long?): Builder = apply { this.s2Id = s2Id }

        override fun exportDate(exportDate: OffsetDateTime?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): ScAllDataResponse =
            ScAllDataResponse(
                id = id,
                cichemId = cichemId,
                dsstoxSubstanceId = dsstoxSubstanceId,
                aeid = aeid,
                assayComponentEndpointName = assayComponentEndpointName,
                acid = acid,
                conc = conc,
                bval = bval,
                pval = pval,
                resp = resp,
                bmad = bmad,
                maxMed = maxMed,
                coff = coff,
                hitc = hitc,
                tmpi = tmpi,
                chid = chid,
                spid = spid,
                s0Id = s0Id,
                s1Id = s1Id,
                s2Id = s2Id,
                exportDate = exportDate,
                dataVersion = dataVersion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ScAllDataResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                dsstoxSubstanceId == other.dsstoxSubstanceId &&
                aeid == other.aeid &&
                assayComponentEndpointName == other.assayComponentEndpointName &&
                acid == other.acid &&
                conc == other.conc &&
                bval == other.bval &&
                pval == other.pval &&
                resp == other.resp &&
                bmad == other.bmad &&
                maxMed == other.maxMed &&
                coff == other.coff &&
                hitc == other.hitc &&
                tmpi == other.tmpi &&
                chid == other.chid &&
                spid == other.spid &&
                s0Id == other.s0Id &&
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
            acid,
            conc,
            bval,
            pval,
            resp,
            bmad,
            maxMed,
            coff,
            hitc,
            tmpi,
            chid,
            spid,
            s0Id,
            s1Id,
            s2Id,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "ScAllDataResponse{id=$id, cichemId=$cichemId, dsstoxSubstanceId=$dsstoxSubstanceId, aeid=$aeid, assayComponentEndpointName=$assayComponentEndpointName, acid=$acid, conc=$conc, bval=$bval, pval=$pval, resp=$resp, bmad=$bmad, maxMed=$maxMed, coff=$coff, hitc=$hitc, tmpi=$tmpi, chid=$chid, spid=$spid, s0Id=$s0Id, s1Id=$s1Id, s2Id=$s2Id, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ScAllDataResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
