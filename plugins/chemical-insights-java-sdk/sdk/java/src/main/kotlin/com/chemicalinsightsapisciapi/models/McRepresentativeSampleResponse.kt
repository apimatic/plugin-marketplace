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

/** Representative mc sample per (aeid, substance): consensus active/inactive, single row. */
@Serializable(with = McRepresentativeSampleResponse.Serializer::class)
@KeepGeneratedSerializer
class McRepresentativeSampleResponse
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
    @SerialName("modl") @get:JvmName("modl") val modl: String? = null,
    @SerialName("hitc") @get:JvmName("hitc") val hitc: Double? = null,
    @SerialName("actc") @get:JvmName("actc") val actc: Boolean? = null,
    @SerialName("fitc") @get:JvmName("fitc") val fitc: Int? = null,
    @SerialName("fitcOrdr") @get:JvmName("fitcOrdr") val fitcOrdr: Int? = null,
    @SerialName("coff") @get:JvmName("coff") val coff: Double? = null,
    @SerialName("actp") @get:JvmName("actp") val actp: Double? = null,
    @SerialName("modelType") @get:JvmName("modelType") val modelType: Int? = null,
    @SerialName("bmad") @get:JvmName("bmad") val bmad: Double? = null,
    @SerialName("maxMed") @get:JvmName("maxMed") val maxMed: Double? = null,
    @SerialName("scaledTop") @get:JvmName("scaledTop") val scaledTop: Double? = null,
    @SerialName("highConfActive")
    @get:JvmName("highConfActive")
    val highConfActive: Boolean? = null,
    @SerialName("a") @get:JvmName("a") val a: Double? = null,
    @SerialName("ac10") @get:JvmName("ac10") val ac10: Double? = null,
    @SerialName("ac1sd") @get:JvmName("ac1Sd") val ac1Sd: Double? = null,
    @SerialName("ac20") @get:JvmName("ac20") val ac20: Double? = null,
    @SerialName("ac5") @get:JvmName("ac5") val ac5: Double? = null,
    @SerialName("ac50") @get:JvmName("ac50") val ac50: Double? = null,
    @SerialName("ac50Loss") @get:JvmName("ac50Loss") val ac50Loss: Double? = null,
    @SerialName("acc") @get:JvmName("acc") val acc: Double? = null,
    @SerialName("b") @get:JvmName("b") val b: Double? = null,
    @SerialName("bmd") @get:JvmName("bmd") val bmd: Double? = null,
    @SerialName("bmdl") @get:JvmName("bmdl") val bmdl: Double? = null,
    @SerialName("bmdu") @get:JvmName("bmdu") val bmdu: Double? = null,
    @SerialName("bmr") @get:JvmName("bmr") val bmr: Double? = null,
    @SerialName("caikwt") @get:JvmName("caikwt") val caikwt: Double? = null,
    @SerialName("er") @get:JvmName("er") val er: Double? = null,
    @SerialName("ga") @get:JvmName("ga") val ga: Double? = null,
    @SerialName("hitcall") @get:JvmName("hitcall") val hitcall: Double? = null,
    @SerialName("la") @get:JvmName("la") val la: Double? = null,
    @SerialName("loec") @get:JvmName("loec") val loec: Double? = null,
    @SerialName("mll") @get:JvmName("mll") val mll: Double? = null,
    @SerialName("p") @get:JvmName("p") val p: Double? = null,
    @SerialName("q") @get:JvmName("q") val q: Double? = null,
    @SerialName("rmse") @get:JvmName("rmse") val rmse: Double? = null,
    @SerialName("top") @get:JvmName("top") val top: Double? = null,
    @SerialName("topOverCutoff") @get:JvmName("topOverCutoff") val topOverCutoff: Double? = null,
    @SerialName("tp") @get:JvmName("tp") val tp: Double? = null,
    @SerialName("flag") @get:JvmName("flag") val flag: String? = null,
    @SerialName("nflg") @get:JvmName("nflg") val nflg: Long? = null,
    @SerialName("cytotoxMedianUm")
    @get:JvmName("cytotoxMedianUm")
    val cytotoxMedianUm: Double? = null,
    @SerialName("cytotoxLowerBoundUm")
    @get:JvmName("cytotoxLowerBoundUm")
    val cytotoxLowerBoundUm: Double? = null,
    @SerialName("aedAc50Sumcl50") @get:JvmName("aedAc50Sumcl50") val aedAc50Sumcl50: Double? = null,
    @SerialName("aedAc50Sumcl95") @get:JvmName("aedAc50Sumcl95") val aedAc50Sumcl95: Double? = null,
    @SerialName("aedAccSumcl50") @get:JvmName("aedAccSumcl50") val aedAccSumcl50: Double? = null,
    @SerialName("aedAccSumcl95") @get:JvmName("aedAccSumcl95") val aedAccSumcl95: Double? = null,
    @SerialName("aedBmdSumcl50") @get:JvmName("aedBmdSumcl50") val aedBmdSumcl50: Double? = null,
    @SerialName("aedBmdSumcl95") @get:JvmName("aedBmdSumcl95") val aedBmdSumcl95: Double? = null,
    @SerialName("aedValUnit") @get:JvmName("aedValUnit") val aedValUnit: String? = null,
    @SerialName("httkModel") @get:JvmName("httkModel") val httkModel: String? = null,
    @SerialName("invitrodbVersion")
    @get:JvmName("invitrodbVersion")
    val invitrodbVersion: String? = null,
    @SerialName("httkVersion") @get:JvmName("httkVersion") val httkVersion: String? = null,
    @SerialName("cytotoxLowerCss50")
    @get:JvmName("cytotoxLowerCss50")
    val cytotoxLowerCss50: Double? = null,
    @SerialName("cytotoxMedianCss50")
    @get:JvmName("cytotoxMedianCss50")
    val cytotoxMedianCss50: Double? = null,
    @SerialName("cytotoxLowerCss95")
    @get:JvmName("cytotoxLowerCss95")
    val cytotoxLowerCss95: Double? = null,
    @SerialName("cytotoxMedianCss95")
    @get:JvmName("cytotoxMedianCss95")
    val cytotoxMedianCss95: Double? = null,
    @SerialName("cytotoxMedianRaw")
    @get:JvmName("cytotoxMedianRaw")
    val cytotoxMedianRaw: Double? = null,
    @SerialName("cytotoxMad") @get:JvmName("cytotoxMad") val cytotoxMad: Double? = null,
    @SerialName("globalMad") @get:JvmName("globalMad") val globalMad: Double? = null,
    @SerialName("cytotoxMedianLog")
    @get:JvmName("cytotoxMedianLog")
    val cytotoxMedianLog: Double? = null,
    @SerialName("cytotoxNtested") @get:JvmName("cytotoxNtested") val cytotoxNtested: Double? = null,
    @SerialName("cytotoxNhit") @get:JvmName("cytotoxNhit") val cytotoxNhit: Double? = null,
    @SerialName("cytotoxLowerBoundLog")
    @get:JvmName("cytotoxLowerBoundLog")
    val cytotoxLowerBoundLog: Double? = null,
    @SerialName("chid") @get:JvmName("chid") val chid: Int? = null,
    @SerialName("spid") @get:JvmName("spid") val spid: String? = null,
    @SerialName("m5id") @get:JvmName("m5Id") val m5Id: Long? = null,
    @SerialName("m4id") @get:JvmName("m4Id") val m4Id: Long? = null,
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

        fun modl(modl: String?): FinalStage

        fun hitc(hitc: Double?): FinalStage

        fun actc(actc: Boolean?): FinalStage

        fun fitc(fitc: Int?): FinalStage

        fun fitcOrdr(fitcOrdr: Int?): FinalStage

        fun coff(coff: Double?): FinalStage

        fun actp(actp: Double?): FinalStage

        fun modelType(modelType: Int?): FinalStage

        fun bmad(bmad: Double?): FinalStage

        fun maxMed(maxMed: Double?): FinalStage

        fun scaledTop(scaledTop: Double?): FinalStage

        fun highConfActive(highConfActive: Boolean?): FinalStage

        fun a(a: Double?): FinalStage

        fun ac10(ac10: Double?): FinalStage

        fun ac1Sd(ac1Sd: Double?): FinalStage

        fun ac20(ac20: Double?): FinalStage

        fun ac5(ac5: Double?): FinalStage

        fun ac50(ac50: Double?): FinalStage

        fun ac50Loss(ac50Loss: Double?): FinalStage

        fun acc(acc: Double?): FinalStage

        fun b(b: Double?): FinalStage

        fun bmd(bmd: Double?): FinalStage

        fun bmdl(bmdl: Double?): FinalStage

        fun bmdu(bmdu: Double?): FinalStage

        fun bmr(bmr: Double?): FinalStage

        fun caikwt(caikwt: Double?): FinalStage

        fun er(er: Double?): FinalStage

        fun ga(ga: Double?): FinalStage

        fun hitcall(hitcall: Double?): FinalStage

        fun la(la: Double?): FinalStage

        fun loec(loec: Double?): FinalStage

        fun mll(mll: Double?): FinalStage

        fun p(p: Double?): FinalStage

        fun q(q: Double?): FinalStage

        fun rmse(rmse: Double?): FinalStage

        fun top(top: Double?): FinalStage

        fun topOverCutoff(topOverCutoff: Double?): FinalStage

        fun tp(tp: Double?): FinalStage

        fun flag(flag: String?): FinalStage

        fun nflg(nflg: Long?): FinalStage

        fun cytotoxMedianUm(cytotoxMedianUm: Double?): FinalStage

        fun cytotoxLowerBoundUm(cytotoxLowerBoundUm: Double?): FinalStage

        fun aedAc50Sumcl50(aedAc50Sumcl50: Double?): FinalStage

        fun aedAc50Sumcl95(aedAc50Sumcl95: Double?): FinalStage

        fun aedAccSumcl50(aedAccSumcl50: Double?): FinalStage

        fun aedAccSumcl95(aedAccSumcl95: Double?): FinalStage

        fun aedBmdSumcl50(aedBmdSumcl50: Double?): FinalStage

        fun aedBmdSumcl95(aedBmdSumcl95: Double?): FinalStage

        fun aedValUnit(aedValUnit: String?): FinalStage

        fun httkModel(httkModel: String?): FinalStage

        fun invitrodbVersion(invitrodbVersion: String?): FinalStage

        fun httkVersion(httkVersion: String?): FinalStage

        fun cytotoxLowerCss50(cytotoxLowerCss50: Double?): FinalStage

        fun cytotoxMedianCss50(cytotoxMedianCss50: Double?): FinalStage

        fun cytotoxLowerCss95(cytotoxLowerCss95: Double?): FinalStage

        fun cytotoxMedianCss95(cytotoxMedianCss95: Double?): FinalStage

        fun cytotoxMedianRaw(cytotoxMedianRaw: Double?): FinalStage

        fun cytotoxMad(cytotoxMad: Double?): FinalStage

        fun globalMad(globalMad: Double?): FinalStage

        fun cytotoxMedianLog(cytotoxMedianLog: Double?): FinalStage

        fun cytotoxNtested(cytotoxNtested: Double?): FinalStage

        fun cytotoxNhit(cytotoxNhit: Double?): FinalStage

        fun cytotoxLowerBoundLog(cytotoxLowerBoundLog: Double?): FinalStage

        fun chid(chid: Int?): FinalStage

        fun spid(spid: String?): FinalStage

        fun m5Id(m5Id: Long?): FinalStage

        fun m4Id(m4Id: Long?): FinalStage

        fun exportDate(exportDate: OffsetDateTime?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun build(): McRepresentativeSampleResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var dsstoxSubstanceId: String? = null
        private var aeid: Long? = null
        private var assayComponentEndpointName: String? = null
        private var modl: String? = null
        private var hitc: Double? = null
        private var actc: Boolean? = null
        private var fitc: Int? = null
        private var fitcOrdr: Int? = null
        private var coff: Double? = null
        private var actp: Double? = null
        private var modelType: Int? = null
        private var bmad: Double? = null
        private var maxMed: Double? = null
        private var scaledTop: Double? = null
        private var highConfActive: Boolean? = null
        private var a: Double? = null
        private var ac10: Double? = null
        private var ac1Sd: Double? = null
        private var ac20: Double? = null
        private var ac5: Double? = null
        private var ac50: Double? = null
        private var ac50Loss: Double? = null
        private var acc: Double? = null
        private var b: Double? = null
        private var bmd: Double? = null
        private var bmdl: Double? = null
        private var bmdu: Double? = null
        private var bmr: Double? = null
        private var caikwt: Double? = null
        private var er: Double? = null
        private var ga: Double? = null
        private var hitcall: Double? = null
        private var la: Double? = null
        private var loec: Double? = null
        private var mll: Double? = null
        private var p: Double? = null
        private var q: Double? = null
        private var rmse: Double? = null
        private var top: Double? = null
        private var topOverCutoff: Double? = null
        private var tp: Double? = null
        private var flag: String? = null
        private var nflg: Long? = null
        private var cytotoxMedianUm: Double? = null
        private var cytotoxLowerBoundUm: Double? = null
        private var aedAc50Sumcl50: Double? = null
        private var aedAc50Sumcl95: Double? = null
        private var aedAccSumcl50: Double? = null
        private var aedAccSumcl95: Double? = null
        private var aedBmdSumcl50: Double? = null
        private var aedBmdSumcl95: Double? = null
        private var aedValUnit: String? = null
        private var httkModel: String? = null
        private var invitrodbVersion: String? = null
        private var httkVersion: String? = null
        private var cytotoxLowerCss50: Double? = null
        private var cytotoxMedianCss50: Double? = null
        private var cytotoxLowerCss95: Double? = null
        private var cytotoxMedianCss95: Double? = null
        private var cytotoxMedianRaw: Double? = null
        private var cytotoxMad: Double? = null
        private var globalMad: Double? = null
        private var cytotoxMedianLog: Double? = null
        private var cytotoxNtested: Double? = null
        private var cytotoxNhit: Double? = null
        private var cytotoxLowerBoundLog: Double? = null
        private var chid: Int? = null
        private var spid: String? = null
        private var m5Id: Long? = null
        private var m4Id: Long? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: McRepresentativeSampleResponse) {
            id = from.id
            cichemId = from.cichemId
            dsstoxSubstanceId = from.dsstoxSubstanceId
            aeid = from.aeid
            assayComponentEndpointName = from.assayComponentEndpointName
            modl = from.modl
            hitc = from.hitc
            actc = from.actc
            fitc = from.fitc
            fitcOrdr = from.fitcOrdr
            coff = from.coff
            actp = from.actp
            modelType = from.modelType
            bmad = from.bmad
            maxMed = from.maxMed
            scaledTop = from.scaledTop
            highConfActive = from.highConfActive
            a = from.a
            ac10 = from.ac10
            ac1Sd = from.ac1Sd
            ac20 = from.ac20
            ac5 = from.ac5
            ac50 = from.ac50
            ac50Loss = from.ac50Loss
            acc = from.acc
            b = from.b
            bmd = from.bmd
            bmdl = from.bmdl
            bmdu = from.bmdu
            bmr = from.bmr
            caikwt = from.caikwt
            er = from.er
            ga = from.ga
            hitcall = from.hitcall
            la = from.la
            loec = from.loec
            mll = from.mll
            p = from.p
            q = from.q
            rmse = from.rmse
            top = from.top
            topOverCutoff = from.topOverCutoff
            tp = from.tp
            flag = from.flag
            nflg = from.nflg
            cytotoxMedianUm = from.cytotoxMedianUm
            cytotoxLowerBoundUm = from.cytotoxLowerBoundUm
            aedAc50Sumcl50 = from.aedAc50Sumcl50
            aedAc50Sumcl95 = from.aedAc50Sumcl95
            aedAccSumcl50 = from.aedAccSumcl50
            aedAccSumcl95 = from.aedAccSumcl95
            aedBmdSumcl50 = from.aedBmdSumcl50
            aedBmdSumcl95 = from.aedBmdSumcl95
            aedValUnit = from.aedValUnit
            httkModel = from.httkModel
            invitrodbVersion = from.invitrodbVersion
            httkVersion = from.httkVersion
            cytotoxLowerCss50 = from.cytotoxLowerCss50
            cytotoxMedianCss50 = from.cytotoxMedianCss50
            cytotoxLowerCss95 = from.cytotoxLowerCss95
            cytotoxMedianCss95 = from.cytotoxMedianCss95
            cytotoxMedianRaw = from.cytotoxMedianRaw
            cytotoxMad = from.cytotoxMad
            globalMad = from.globalMad
            cytotoxMedianLog = from.cytotoxMedianLog
            cytotoxNtested = from.cytotoxNtested
            cytotoxNhit = from.cytotoxNhit
            cytotoxLowerBoundLog = from.cytotoxLowerBoundLog
            chid = from.chid
            spid = from.spid
            m5Id = from.m5Id
            m4Id = from.m4Id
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

        override fun modl(modl: String?): Builder = apply { this.modl = modl }

        override fun hitc(hitc: Double?): Builder = apply { this.hitc = hitc }

        override fun actc(actc: Boolean?): Builder = apply { this.actc = actc }

        override fun fitc(fitc: Int?): Builder = apply { this.fitc = fitc }

        override fun fitcOrdr(fitcOrdr: Int?): Builder = apply { this.fitcOrdr = fitcOrdr }

        override fun coff(coff: Double?): Builder = apply { this.coff = coff }

        override fun actp(actp: Double?): Builder = apply { this.actp = actp }

        override fun modelType(modelType: Int?): Builder = apply { this.modelType = modelType }

        override fun bmad(bmad: Double?): Builder = apply { this.bmad = bmad }

        override fun maxMed(maxMed: Double?): Builder = apply { this.maxMed = maxMed }

        override fun scaledTop(scaledTop: Double?): Builder = apply { this.scaledTop = scaledTop }

        override fun highConfActive(highConfActive: Boolean?): Builder = apply {
            this.highConfActive = highConfActive
        }

        override fun a(a: Double?): Builder = apply { this.a = a }

        override fun ac10(ac10: Double?): Builder = apply { this.ac10 = ac10 }

        override fun ac1Sd(ac1Sd: Double?): Builder = apply { this.ac1Sd = ac1Sd }

        override fun ac20(ac20: Double?): Builder = apply { this.ac20 = ac20 }

        override fun ac5(ac5: Double?): Builder = apply { this.ac5 = ac5 }

        override fun ac50(ac50: Double?): Builder = apply { this.ac50 = ac50 }

        override fun ac50Loss(ac50Loss: Double?): Builder = apply { this.ac50Loss = ac50Loss }

        override fun acc(acc: Double?): Builder = apply { this.acc = acc }

        override fun b(b: Double?): Builder = apply { this.b = b }

        override fun bmd(bmd: Double?): Builder = apply { this.bmd = bmd }

        override fun bmdl(bmdl: Double?): Builder = apply { this.bmdl = bmdl }

        override fun bmdu(bmdu: Double?): Builder = apply { this.bmdu = bmdu }

        override fun bmr(bmr: Double?): Builder = apply { this.bmr = bmr }

        override fun caikwt(caikwt: Double?): Builder = apply { this.caikwt = caikwt }

        override fun er(er: Double?): Builder = apply { this.er = er }

        override fun ga(ga: Double?): Builder = apply { this.ga = ga }

        override fun hitcall(hitcall: Double?): Builder = apply { this.hitcall = hitcall }

        override fun la(la: Double?): Builder = apply { this.la = la }

        override fun loec(loec: Double?): Builder = apply { this.loec = loec }

        override fun mll(mll: Double?): Builder = apply { this.mll = mll }

        override fun p(p: Double?): Builder = apply { this.p = p }

        override fun q(q: Double?): Builder = apply { this.q = q }

        override fun rmse(rmse: Double?): Builder = apply { this.rmse = rmse }

        override fun top(top: Double?): Builder = apply { this.top = top }

        override fun topOverCutoff(topOverCutoff: Double?): Builder = apply {
            this.topOverCutoff = topOverCutoff
        }

        override fun tp(tp: Double?): Builder = apply { this.tp = tp }

        override fun flag(flag: String?): Builder = apply { this.flag = flag }

        override fun nflg(nflg: Long?): Builder = apply { this.nflg = nflg }

        override fun cytotoxMedianUm(cytotoxMedianUm: Double?): Builder = apply {
            this.cytotoxMedianUm = cytotoxMedianUm
        }

        override fun cytotoxLowerBoundUm(cytotoxLowerBoundUm: Double?): Builder = apply {
            this.cytotoxLowerBoundUm = cytotoxLowerBoundUm
        }

        override fun aedAc50Sumcl50(aedAc50Sumcl50: Double?): Builder = apply {
            this.aedAc50Sumcl50 = aedAc50Sumcl50
        }

        override fun aedAc50Sumcl95(aedAc50Sumcl95: Double?): Builder = apply {
            this.aedAc50Sumcl95 = aedAc50Sumcl95
        }

        override fun aedAccSumcl50(aedAccSumcl50: Double?): Builder = apply {
            this.aedAccSumcl50 = aedAccSumcl50
        }

        override fun aedAccSumcl95(aedAccSumcl95: Double?): Builder = apply {
            this.aedAccSumcl95 = aedAccSumcl95
        }

        override fun aedBmdSumcl50(aedBmdSumcl50: Double?): Builder = apply {
            this.aedBmdSumcl50 = aedBmdSumcl50
        }

        override fun aedBmdSumcl95(aedBmdSumcl95: Double?): Builder = apply {
            this.aedBmdSumcl95 = aedBmdSumcl95
        }

        override fun aedValUnit(aedValUnit: String?): Builder = apply {
            this.aedValUnit = aedValUnit
        }

        override fun httkModel(httkModel: String?): Builder = apply { this.httkModel = httkModel }

        override fun invitrodbVersion(invitrodbVersion: String?): Builder = apply {
            this.invitrodbVersion = invitrodbVersion
        }

        override fun httkVersion(httkVersion: String?): Builder = apply {
            this.httkVersion = httkVersion
        }

        override fun cytotoxLowerCss50(cytotoxLowerCss50: Double?): Builder = apply {
            this.cytotoxLowerCss50 = cytotoxLowerCss50
        }

        override fun cytotoxMedianCss50(cytotoxMedianCss50: Double?): Builder = apply {
            this.cytotoxMedianCss50 = cytotoxMedianCss50
        }

        override fun cytotoxLowerCss95(cytotoxLowerCss95: Double?): Builder = apply {
            this.cytotoxLowerCss95 = cytotoxLowerCss95
        }

        override fun cytotoxMedianCss95(cytotoxMedianCss95: Double?): Builder = apply {
            this.cytotoxMedianCss95 = cytotoxMedianCss95
        }

        override fun cytotoxMedianRaw(cytotoxMedianRaw: Double?): Builder = apply {
            this.cytotoxMedianRaw = cytotoxMedianRaw
        }

        override fun cytotoxMad(cytotoxMad: Double?): Builder = apply {
            this.cytotoxMad = cytotoxMad
        }

        override fun globalMad(globalMad: Double?): Builder = apply { this.globalMad = globalMad }

        override fun cytotoxMedianLog(cytotoxMedianLog: Double?): Builder = apply {
            this.cytotoxMedianLog = cytotoxMedianLog
        }

        override fun cytotoxNtested(cytotoxNtested: Double?): Builder = apply {
            this.cytotoxNtested = cytotoxNtested
        }

        override fun cytotoxNhit(cytotoxNhit: Double?): Builder = apply {
            this.cytotoxNhit = cytotoxNhit
        }

        override fun cytotoxLowerBoundLog(cytotoxLowerBoundLog: Double?): Builder = apply {
            this.cytotoxLowerBoundLog = cytotoxLowerBoundLog
        }

        override fun chid(chid: Int?): Builder = apply { this.chid = chid }

        override fun spid(spid: String?): Builder = apply { this.spid = spid }

        override fun m5Id(m5Id: Long?): Builder = apply { this.m5Id = m5Id }

        override fun m4Id(m4Id: Long?): Builder = apply { this.m4Id = m4Id }

        override fun exportDate(exportDate: OffsetDateTime?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): McRepresentativeSampleResponse =
            McRepresentativeSampleResponse(
                id = id,
                cichemId = cichemId,
                dsstoxSubstanceId = dsstoxSubstanceId,
                aeid = aeid,
                assayComponentEndpointName = assayComponentEndpointName,
                modl = modl,
                hitc = hitc,
                actc = actc,
                fitc = fitc,
                fitcOrdr = fitcOrdr,
                coff = coff,
                actp = actp,
                modelType = modelType,
                bmad = bmad,
                maxMed = maxMed,
                scaledTop = scaledTop,
                highConfActive = highConfActive,
                a = a,
                ac10 = ac10,
                ac1Sd = ac1Sd,
                ac20 = ac20,
                ac5 = ac5,
                ac50 = ac50,
                ac50Loss = ac50Loss,
                acc = acc,
                b = b,
                bmd = bmd,
                bmdl = bmdl,
                bmdu = bmdu,
                bmr = bmr,
                caikwt = caikwt,
                er = er,
                ga = ga,
                hitcall = hitcall,
                la = la,
                loec = loec,
                mll = mll,
                p = p,
                q = q,
                rmse = rmse,
                top = top,
                topOverCutoff = topOverCutoff,
                tp = tp,
                flag = flag,
                nflg = nflg,
                cytotoxMedianUm = cytotoxMedianUm,
                cytotoxLowerBoundUm = cytotoxLowerBoundUm,
                aedAc50Sumcl50 = aedAc50Sumcl50,
                aedAc50Sumcl95 = aedAc50Sumcl95,
                aedAccSumcl50 = aedAccSumcl50,
                aedAccSumcl95 = aedAccSumcl95,
                aedBmdSumcl50 = aedBmdSumcl50,
                aedBmdSumcl95 = aedBmdSumcl95,
                aedValUnit = aedValUnit,
                httkModel = httkModel,
                invitrodbVersion = invitrodbVersion,
                httkVersion = httkVersion,
                cytotoxLowerCss50 = cytotoxLowerCss50,
                cytotoxMedianCss50 = cytotoxMedianCss50,
                cytotoxLowerCss95 = cytotoxLowerCss95,
                cytotoxMedianCss95 = cytotoxMedianCss95,
                cytotoxMedianRaw = cytotoxMedianRaw,
                cytotoxMad = cytotoxMad,
                globalMad = globalMad,
                cytotoxMedianLog = cytotoxMedianLog,
                cytotoxNtested = cytotoxNtested,
                cytotoxNhit = cytotoxNhit,
                cytotoxLowerBoundLog = cytotoxLowerBoundLog,
                chid = chid,
                spid = spid,
                m5Id = m5Id,
                m4Id = m4Id,
                exportDate = exportDate,
                dataVersion = dataVersion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is McRepresentativeSampleResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                dsstoxSubstanceId == other.dsstoxSubstanceId &&
                aeid == other.aeid &&
                assayComponentEndpointName == other.assayComponentEndpointName &&
                modl == other.modl &&
                hitc == other.hitc &&
                actc == other.actc &&
                fitc == other.fitc &&
                fitcOrdr == other.fitcOrdr &&
                coff == other.coff &&
                actp == other.actp &&
                modelType == other.modelType &&
                bmad == other.bmad &&
                maxMed == other.maxMed &&
                scaledTop == other.scaledTop &&
                highConfActive == other.highConfActive &&
                a == other.a &&
                ac10 == other.ac10 &&
                ac1Sd == other.ac1Sd &&
                ac20 == other.ac20 &&
                ac5 == other.ac5 &&
                ac50 == other.ac50 &&
                ac50Loss == other.ac50Loss &&
                acc == other.acc &&
                b == other.b &&
                bmd == other.bmd &&
                bmdl == other.bmdl &&
                bmdu == other.bmdu &&
                bmr == other.bmr &&
                caikwt == other.caikwt &&
                er == other.er &&
                ga == other.ga &&
                hitcall == other.hitcall &&
                la == other.la &&
                loec == other.loec &&
                mll == other.mll &&
                p == other.p &&
                q == other.q &&
                rmse == other.rmse &&
                top == other.top &&
                topOverCutoff == other.topOverCutoff &&
                tp == other.tp &&
                flag == other.flag &&
                nflg == other.nflg &&
                cytotoxMedianUm == other.cytotoxMedianUm &&
                cytotoxLowerBoundUm == other.cytotoxLowerBoundUm &&
                aedAc50Sumcl50 == other.aedAc50Sumcl50 &&
                aedAc50Sumcl95 == other.aedAc50Sumcl95 &&
                aedAccSumcl50 == other.aedAccSumcl50 &&
                aedAccSumcl95 == other.aedAccSumcl95 &&
                aedBmdSumcl50 == other.aedBmdSumcl50 &&
                aedBmdSumcl95 == other.aedBmdSumcl95 &&
                aedValUnit == other.aedValUnit &&
                httkModel == other.httkModel &&
                invitrodbVersion == other.invitrodbVersion &&
                httkVersion == other.httkVersion &&
                cytotoxLowerCss50 == other.cytotoxLowerCss50 &&
                cytotoxMedianCss50 == other.cytotoxMedianCss50 &&
                cytotoxLowerCss95 == other.cytotoxLowerCss95 &&
                cytotoxMedianCss95 == other.cytotoxMedianCss95 &&
                cytotoxMedianRaw == other.cytotoxMedianRaw &&
                cytotoxMad == other.cytotoxMad &&
                globalMad == other.globalMad &&
                cytotoxMedianLog == other.cytotoxMedianLog &&
                cytotoxNtested == other.cytotoxNtested &&
                cytotoxNhit == other.cytotoxNhit &&
                cytotoxLowerBoundLog == other.cytotoxLowerBoundLog &&
                chid == other.chid &&
                spid == other.spid &&
                m5Id == other.m5Id &&
                m4Id == other.m4Id &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            dsstoxSubstanceId,
            aeid,
            assayComponentEndpointName,
            modl,
            hitc,
            actc,
            fitc,
            fitcOrdr,
            coff,
            actp,
            modelType,
            bmad,
            maxMed,
            scaledTop,
            highConfActive,
            a,
            ac10,
            ac1Sd,
            ac20,
            ac5,
            ac50,
            ac50Loss,
            acc,
            b,
            bmd,
            bmdl,
            bmdu,
            bmr,
            caikwt,
            er,
            ga,
            hitcall,
            la,
            loec,
            mll,
            p,
            q,
            rmse,
            top,
            topOverCutoff,
            tp,
            flag,
            nflg,
            cytotoxMedianUm,
            cytotoxLowerBoundUm,
            aedAc50Sumcl50,
            aedAc50Sumcl95,
            aedAccSumcl50,
            aedAccSumcl95,
            aedBmdSumcl50,
            aedBmdSumcl95,
            aedValUnit,
            httkModel,
            invitrodbVersion,
            httkVersion,
            cytotoxLowerCss50,
            cytotoxMedianCss50,
            cytotoxLowerCss95,
            cytotoxMedianCss95,
            cytotoxMedianRaw,
            cytotoxMad,
            globalMad,
            cytotoxMedianLog,
            cytotoxNtested,
            cytotoxNhit,
            cytotoxLowerBoundLog,
            chid,
            spid,
            m5Id,
            m4Id,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "McRepresentativeSampleResponse{id=$id, cichemId=$cichemId, dsstoxSubstanceId=$dsstoxSubstanceId, aeid=$aeid, assayComponentEndpointName=$assayComponentEndpointName, modl=$modl, hitc=$hitc, actc=$actc, fitc=$fitc, fitcOrdr=$fitcOrdr, coff=$coff, actp=$actp, modelType=$modelType, bmad=$bmad, maxMed=$maxMed, scaledTop=$scaledTop, highConfActive=$highConfActive, a=$a, ac10=$ac10, ac1Sd=$ac1Sd, ac20=$ac20, ac5=$ac5, ac50=$ac50, ac50Loss=$ac50Loss, acc=$acc, b=$b, bmd=$bmd, bmdl=$bmdl, bmdu=$bmdu, bmr=$bmr, caikwt=$caikwt, er=$er, ga=$ga, hitcall=$hitcall, la=$la, loec=$loec, mll=$mll, p=$p, q=$q, rmse=$rmse, top=$top, topOverCutoff=$topOverCutoff, tp=$tp, flag=$flag, nflg=$nflg, cytotoxMedianUm=$cytotoxMedianUm, cytotoxLowerBoundUm=$cytotoxLowerBoundUm, aedAc50Sumcl50=$aedAc50Sumcl50, aedAc50Sumcl95=$aedAc50Sumcl95, aedAccSumcl50=$aedAccSumcl50, aedAccSumcl95=$aedAccSumcl95, aedBmdSumcl50=$aedBmdSumcl50, aedBmdSumcl95=$aedBmdSumcl95, aedValUnit=$aedValUnit, httkModel=$httkModel, invitrodbVersion=$invitrodbVersion, httkVersion=$httkVersion, cytotoxLowerCss50=$cytotoxLowerCss50, cytotoxMedianCss50=$cytotoxMedianCss50, cytotoxLowerCss95=$cytotoxLowerCss95, cytotoxMedianCss95=$cytotoxMedianCss95, cytotoxMedianRaw=$cytotoxMedianRaw, cytotoxMad=$cytotoxMad, globalMad=$globalMad, cytotoxMedianLog=$cytotoxMedianLog, cytotoxNtested=$cytotoxNtested, cytotoxNhit=$cytotoxNhit, cytotoxLowerBoundLog=$cytotoxLowerBoundLog, chid=$chid, spid=$spid, m5Id=$m5Id, m4Id=$m4Id, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<McRepresentativeSampleResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
