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
 * Per mc endpoint bioactivity with sc representative overlay, AEDs, cytotox and assay annotations.
 */
@Serializable(with = BioactivitySummaryResponse.Serializer::class)
@KeepGeneratedSerializer
class BioactivitySummaryResponse
private constructor(
    /** Surrogate bigint row key for this materialized view (ROW_NUMBER) */
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    /** CIChem checksum chemical identifier used to join to CIRI chemical records */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    /** DSSTox substance identifier (DTXSID) for the tested chemical */
    @SerialName("dsstoxSubstanceId")
    @get:JvmName("dsstoxSubstanceId")
    val dsstoxSubstanceId: String? = null,
    /** invitrodb assay endpoint id (aeid) */
    @SerialName("aeid") @get:JvmName("aeid") val aeid: Long? = null,
    /** Name of the assay component endpoint (aeid) */
    @SerialName("assayComponentEndpointName")
    @get:JvmName("assayComponentEndpointName")
    val assayComponentEndpointName: String? = null,
    /** Winning tcplfit2 curve-fit model name (e.g. hill, gnls, cnst) */
    @SerialName("modl") @get:JvmName("modl") val modl: String? = null,
    /** tcpl fit category code describing the curve-fit outcome and shape */
    @SerialName("fitc") @get:JvmName("fitc") val fitc: Int? = null,
    /** Derived fit-category rank (0/1/2) from fitc codes, used to order curve quality */
    @SerialName("fitcOrdr") @get:JvmName("fitcOrdr") val fitcOrdr: Int? = null,
    /** Activity probability from the mc5 hitcall model (mc5 actp) */
    @SerialName("actp") @get:JvmName("actp") val actp: Double? = null,
    /** tcplfit2 winning-model type/directionality indicator (mc5 model_type) */
    @SerialName("modelType") @get:JvmName("modelType") val modelType: Int? = null,
    /** Efficacy cutoff in response units used to call activity (mc) */
    @SerialName("coff") @get:JvmName("coff") val coff: Double? = null,
    /** Continuous hitcall (0-1 probability the mc series is active) from tcpl mc5 */
    @SerialName("hitc") @get:JvmName("hitc") val hitc: Double? = null,
    /** Active call flag: true when continuous hitcall hitc >= 0.9 */
    @SerialName("actc") @get:JvmName("actc") val actc: Boolean? = null,
    /** Baseline median absolute deviation, the noise estimate for the endpoint (mc) */
    @SerialName("bmad") @get:JvmName("bmad") val bmad: Double? = null,
    /** Maximum median response observed across tested concentrations (mc) */
    @SerialName("maxMed") @get:JvmName("maxMed") val maxMed: Double? = null,
    /** Single-conc efficacy cutoff in response units */
    @SerialName("coffSc") @get:JvmName("coffSc") val coffSc: Double? = null,
    /** Single-conc hitcall (active/inactive) for the sc representative point */
    @SerialName("hitcSc") @get:JvmName("hitcSc") val hitcSc: Double? = null,
    /** Baseline median absolute deviation for the single-conc data */
    @SerialName("bmadSc") @get:JvmName("bmadSc") val bmadSc: Double? = null,
    /** Maximum median response in the single-conc data */
    @SerialName("maxMedSc") @get:JvmName("maxMedSc") val maxMedSc: Double? = null,
    /** Single-conc test concentration for the sc representative point (uM) */
    @SerialName("concSc") @get:JvmName("concSc") val concSc: Double? = null,
    /**
     * tcplfit2 scale parameter a; response-scale term whose meaning depends on the winning model
     */
    @SerialName("a") @get:JvmName("a") val a: Double? = null,
    /** Concentration at 10 percent of maximal response (uM) */
    @SerialName("ac10") @get:JvmName("ac10") val ac10: Double? = null,
    /** Concentration at 1 baseline SD (bmad) above baseline (uM) */
    @SerialName("ac1sd") @get:JvmName("ac1Sd") val ac1Sd: Double? = null,
    /** Concentration at 20 percent of maximal response (uM) */
    @SerialName("ac20") @get:JvmName("ac20") val ac20: Double? = null,
    /** Concentration at 5 percent of maximal response (uM) */
    @SerialName("ac5") @get:JvmName("ac5") val ac5: Double? = null,
    /** Half-maximal activity concentration, AC50 (uM) */
    @SerialName("ac50") @get:JvmName("ac50") val ac50: Double? = null,
    /** Loss-side half-maximal concentration for the gain-loss model (uM) */
    @SerialName("ac50Loss") @get:JvmName("ac50Loss") val ac50Loss: Double? = null,
    /** Activity concentration at cutoff, ACC: where the curve crosses the cutoff (uM) */
    @SerialName("acc") @get:JvmName("acc") val acc: Double? = null,
    /** tcplfit2 concentration-scale parameter b; meaning depends on the winning model */
    @SerialName("b") @get:JvmName("b") val b: Double? = null,
    /** Benchmark dose concentration producing the benchmark response BMR (uM) */
    @SerialName("bmd") @get:JvmName("bmd") val bmd: Double? = null,
    /** Lower confidence bound on the benchmark dose (uM) */
    @SerialName("bmdl") @get:JvmName("bmdl") val bmdl: Double? = null,
    /** Upper confidence bound on the benchmark dose (uM) */
    @SerialName("bmdu") @get:JvmName("bmdu") val bmdu: Double? = null,
    /** Benchmark response level used to derive the BMD (response units) */
    @SerialName("bmr") @get:JvmName("bmr") val bmr: Double? = null,
    /** Akaike weight of the constant model vs winning model (continuous hitcall component) */
    @SerialName("caikwt") @get:JvmName("caikwt") val caikwt: Double? = null,
    /** Fitted error term: scale of the Student-t error distribution (log scale) */
    @SerialName("er") @get:JvmName("er") val er: Double? = null,
    /** Gain AC50 parameter: concentration at half-maximal gain response (uM) */
    @SerialName("ga") @get:JvmName("ga") val ga: Double? = null,
    /** Continuous hitcall (0-1 active probability) from mc5_param; >=0.9 treated as active */
    @SerialName("hitcall") @get:JvmName("hitcall") val hitcall: Double? = null,
    /** Loss AC50 parameter for the gain-loss (gnls) model (concentration, uM) */
    @SerialName("la") @get:JvmName("la") val la: Double? = null,
    /** Lowest observed effect concentration (uM) */
    @SerialName("loec") @get:JvmName("loec") val loec: Double? = null,
    /** Maximum log-likelihood of the winning model fit */
    @SerialName("mll") @get:JvmName("mll") val mll: Double? = null,
    /** Gain power / slope (Hill coefficient) parameter of the winning model */
    @SerialName("p") @get:JvmName("p") val p: Double? = null,
    /** Loss power / slope parameter for the gain-loss (gnls) model */
    @SerialName("q") @get:JvmName("q") val q: Double? = null,
    /** Root mean square error of the winning model fit */
    @SerialName("rmse") @get:JvmName("rmse") val rmse: Double? = null,
    /** Modeled top: maximal response of the winning curve in response units */
    @SerialName("top") @get:JvmName("top") val top: Double? = null,
    /** Ratio of modeled top to the efficacy cutoff (dimensionless efficacy) */
    @SerialName("topOverCutoff") @get:JvmName("topOverCutoff") val topOverCutoff: Double? = null,
    /** Top parameter (tp): theoretical maximal modeled response of the winning curve */
    @SerialName("tp") @get:JvmName("tp") val tp: Double? = null,
    /** Efficacy scaled to cutoff, abs(max_med/coff) when active (dimensionless) */
    @SerialName("scaledTop") @get:JvmName("scaledTop") val scaledTop: Double? = null,
    /** invitrodb mc6 flag method ids raised on the fit (comma-separated list) */
    @SerialName("flag") @get:JvmName("flag") val flag: String? = null,
    /** Count of mc6 fit flags raised for the mc series */
    @SerialName("nflg") @get:JvmName("nflg") val nflg: Long? = null,
    /** High-confidence active: hitc>=0.9 and few mc6 flags (nflg<4 or null) and fitc<>36 */
    @SerialName("highConfActive")
    @get:JvmName("highConfActive")
    val highConfActive: Boolean? = null,
    /** True when this row is the representative mc sample for the aeid/substance */
    @SerialName("representativeSample")
    @get:JvmName("representativeSample")
    val representativeSample: Boolean? = null,
    /** Cytotoxicity burst median concentration (uM) */
    @SerialName("cytotoxMedianUm")
    @get:JvmName("cytotoxMedianUm")
    val cytotoxMedianUm: Double? = null,
    /** Lower bound of the cytotoxicity burst concentration (uM) */
    @SerialName("cytotoxLowerBoundUm")
    @get:JvmName("cytotoxLowerBoundUm")
    val cytotoxLowerBoundUm: Double? = null,
    /** AED from AC50 via sum-of-clearances HTTK at 50th-percentile Css (mg/kg/day) */
    @SerialName("aedAc50Sumcl50") @get:JvmName("aedAc50Sumcl50") val aedAc50Sumcl50: Double? = null,
    /** AED from AC50 via sum-of-clearances HTTK at 95th-percentile Css (mg/kg/day) */
    @SerialName("aedAc50Sumcl95") @get:JvmName("aedAc50Sumcl95") val aedAc50Sumcl95: Double? = null,
    /** AED from ACC via sum-of-clearances HTTK at 50th-percentile Css (mg/kg/day) */
    @SerialName("aedAccSumcl50") @get:JvmName("aedAccSumcl50") val aedAccSumcl50: Double? = null,
    /** AED from ACC via sum-of-clearances HTTK at 95th-percentile Css (mg/kg/day) */
    @SerialName("aedAccSumcl95") @get:JvmName("aedAccSumcl95") val aedAccSumcl95: Double? = null,
    /** AED from BMD via sum-of-clearances HTTK at 50th-percentile Css (mg/kg/day) */
    @SerialName("aedBmdSumcl50") @get:JvmName("aedBmdSumcl50") val aedBmdSumcl50: Double? = null,
    /** AED from BMD via sum-of-clearances HTTK at 95th-percentile Css (mg/kg/day) */
    @SerialName("aedBmdSumcl95") @get:JvmName("aedBmdSumcl95") val aedBmdSumcl95: Double? = null,
    /** Units of the AED values (mg/kg/day) */
    @SerialName("aedValUnit") @get:JvmName("aedValUnit") val aedValUnit: String? = null,
    /** HTTK toxicokinetic model used to derive Css and AEDs */
    @SerialName("httkModel") @get:JvmName("httkModel") val httkModel: String? = null,
    /** invitrodb release version of the source bioactivity data (e.g. 4.3) */
    @SerialName("invitrodbVersion")
    @get:JvmName("invitrodbVersion")
    val invitrodbVersion: String? = null,
    /** R httk package version used for the AED calculations */
    @SerialName("httkVersion") @get:JvmName("httkVersion") val httkVersion: String? = null,
    /** AED of the cytotox lower-bound burst using 50th-percentile Css (mg/kg/day) */
    @SerialName("cytotoxLowerCss50")
    @get:JvmName("cytotoxLowerCss50")
    val cytotoxLowerCss50: Double? = null,
    /** AED of the cytotox median burst using 50th-percentile Css (mg/kg/day) */
    @SerialName("cytotoxMedianCss50")
    @get:JvmName("cytotoxMedianCss50")
    val cytotoxMedianCss50: Double? = null,
    /** AED of the cytotox lower-bound burst using 95th-percentile Css (mg/kg/day) */
    @SerialName("cytotoxLowerCss95")
    @get:JvmName("cytotoxLowerCss95")
    val cytotoxLowerCss95: Double? = null,
    /** AED of the cytotox median burst using 95th-percentile Css (mg/kg/day) */
    @SerialName("cytotoxMedianCss95")
    @get:JvmName("cytotoxMedianCss95")
    val cytotoxMedianCss95: Double? = null,
    /** Human-readable assay name */
    @SerialName("assayName") @get:JvmName("assayName") val assayName: String? = null,
    /** Assay description text */
    @SerialName("assayDesc") @get:JvmName("assayDesc") val assayDesc: String? = null,
    /** Assay readout timepoint in hours */
    @SerialName("timepointHr") @get:JvmName("timepointHr") val timepointHr: Double? = null,
    /** Source organism of the assay biological system */
    @SerialName("organism") @get:JvmName("organism") val organism: String? = null,
    /** Tissue of origin for the assay system */
    @SerialName("tissue") @get:JvmName("tissue") val tissue: String? = null,
    /** Cell format of the assay (e.g. cell line, primary cells, cell-free) */
    @SerialName("cellFormat") @get:JvmName("cellFormat") val cellFormat: String? = null,
    /** Short name of the cell line or cell type used */
    @SerialName("cellShortName") @get:JvmName("cellShortName") val cellShortName: String? = null,
    /** Assay source or vendor name (e.g. ATG, NVS, BSK) */
    @SerialName("assaySourceName")
    @get:JvmName("assaySourceName")
    val assaySourceName: String? = null,
    /** Intended target family of the assay (e.g. nuclear receptor) */
    @SerialName("intendedTargetFamily")
    @get:JvmName("intendedTargetFamily")
    val intendedTargetFamily: String? = null,
    /** Assay collections (lists) containing this endpoint (semicolon list) */
    @SerialName("assayListNames") @get:JvmName("assayListNames") val assayListNames: String? = null,
    /** Official gene symbols for the assay targets (semicolon list) */
    @SerialName("officialSymbolCollapsed")
    @get:JvmName("officialSymbolCollapsed")
    val officialSymbolCollapsed: String? = null,
    /** Raw median cytotoxicity concentration before global-MAD adjustment (uM) */
    @SerialName("cytotoxMedianRaw")
    @get:JvmName("cytotoxMedianRaw")
    val cytotoxMedianRaw: Double? = null,
    /** Median absolute deviation of the cytotoxicity concentrations (log10 scale) */
    @SerialName("cytotoxMad") @get:JvmName("cytotoxMad") val cytotoxMad: Double? = null,
    /** Global median absolute deviation floor applied to the cytotox estimate */
    @SerialName("globalMad") @get:JvmName("globalMad") val globalMad: Double? = null,
    /** Log10 of the median cytotoxicity burst concentration */
    @SerialName("cytotoxMedianLog")
    @get:JvmName("cytotoxMedianLog")
    val cytotoxMedianLog: Double? = null,
    /** Number of cytotoxicity/burst assays tested for the chemical */
    @SerialName("cytotoxNtested") @get:JvmName("cytotoxNtested") val cytotoxNtested: Double? = null,
    /** Number of cytotoxicity/burst assays called active for the chemical */
    @SerialName("cytotoxNhit") @get:JvmName("cytotoxNhit") val cytotoxNhit: Double? = null,
    /** Log10 of the lower-bound cytotoxicity burst concentration */
    @SerialName("cytotoxLowerBoundLog")
    @get:JvmName("cytotoxLowerBoundLog")
    val cytotoxLowerBoundLog: Double? = null,
    /** invitrodb internal chemical id (chid) */
    @SerialName("chid") @get:JvmName("chid") val chid: Int? = null,
    /** invitrodb sample id (spid) for the tested chemical sample */
    @SerialName("spid") @get:JvmName("spid") val spid: String? = null,
    /** invitrodb level-5 series id (m5id) for the multi-conc hitcall record */
    @SerialName("m5id") @get:JvmName("m5Id") val m5Id: Long? = null,
    /** invitrodb level-4 series id (m4id) for the multi-conc concentration-response series */
    @SerialName("m4id") @get:JvmName("m4Id") val m4Id: Long? = null,
    /** invitrodb single-conc level-2 (hitcall) series id (s2id) */
    @SerialName("s2id") @get:JvmName("s2Id") val s2Id: Long? = null,
    /** invitrodb single-conc level-1 (normalized) series id (s1id) */
    @SerialName("s1id") @get:JvmName("s1Id") val s1Id: Long? = null,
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

        fun aeid(aeid: Long?): FinalStage

        fun assayComponentEndpointName(assayComponentEndpointName: String?): FinalStage

        fun modl(modl: String?): FinalStage

        fun fitc(fitc: Int?): FinalStage

        fun fitcOrdr(fitcOrdr: Int?): FinalStage

        fun actp(actp: Double?): FinalStage

        fun modelType(modelType: Int?): FinalStage

        fun coff(coff: Double?): FinalStage

        fun hitc(hitc: Double?): FinalStage

        fun actc(actc: Boolean?): FinalStage

        fun bmad(bmad: Double?): FinalStage

        fun maxMed(maxMed: Double?): FinalStage

        fun coffSc(coffSc: Double?): FinalStage

        fun hitcSc(hitcSc: Double?): FinalStage

        fun bmadSc(bmadSc: Double?): FinalStage

        fun maxMedSc(maxMedSc: Double?): FinalStage

        fun concSc(concSc: Double?): FinalStage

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

        fun scaledTop(scaledTop: Double?): FinalStage

        fun flag(flag: String?): FinalStage

        fun nflg(nflg: Long?): FinalStage

        fun highConfActive(highConfActive: Boolean?): FinalStage

        fun representativeSample(representativeSample: Boolean?): FinalStage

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

        fun assayName(assayName: String?): FinalStage

        fun assayDesc(assayDesc: String?): FinalStage

        fun timepointHr(timepointHr: Double?): FinalStage

        fun organism(organism: String?): FinalStage

        fun tissue(tissue: String?): FinalStage

        fun cellFormat(cellFormat: String?): FinalStage

        fun cellShortName(cellShortName: String?): FinalStage

        fun assaySourceName(assaySourceName: String?): FinalStage

        fun intendedTargetFamily(intendedTargetFamily: String?): FinalStage

        fun assayListNames(assayListNames: String?): FinalStage

        fun officialSymbolCollapsed(officialSymbolCollapsed: String?): FinalStage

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

        fun s2Id(s2Id: Long?): FinalStage

        fun s1Id(s1Id: Long?): FinalStage

        fun exportDate(exportDate: OffsetDateTime?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun build(): BioactivitySummaryResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var dsstoxSubstanceId: String? = null
        private var aeid: Long? = null
        private var assayComponentEndpointName: String? = null
        private var modl: String? = null
        private var fitc: Int? = null
        private var fitcOrdr: Int? = null
        private var actp: Double? = null
        private var modelType: Int? = null
        private var coff: Double? = null
        private var hitc: Double? = null
        private var actc: Boolean? = null
        private var bmad: Double? = null
        private var maxMed: Double? = null
        private var coffSc: Double? = null
        private var hitcSc: Double? = null
        private var bmadSc: Double? = null
        private var maxMedSc: Double? = null
        private var concSc: Double? = null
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
        private var scaledTop: Double? = null
        private var flag: String? = null
        private var nflg: Long? = null
        private var highConfActive: Boolean? = null
        private var representativeSample: Boolean? = null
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
        private var assayName: String? = null
        private var assayDesc: String? = null
        private var timepointHr: Double? = null
        private var organism: String? = null
        private var tissue: String? = null
        private var cellFormat: String? = null
        private var cellShortName: String? = null
        private var assaySourceName: String? = null
        private var intendedTargetFamily: String? = null
        private var assayListNames: String? = null
        private var officialSymbolCollapsed: String? = null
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
        private var s2Id: Long? = null
        private var s1Id: Long? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: BioactivitySummaryResponse) {
            id = from.id
            cichemId = from.cichemId
            dsstoxSubstanceId = from.dsstoxSubstanceId
            aeid = from.aeid
            assayComponentEndpointName = from.assayComponentEndpointName
            modl = from.modl
            fitc = from.fitc
            fitcOrdr = from.fitcOrdr
            actp = from.actp
            modelType = from.modelType
            coff = from.coff
            hitc = from.hitc
            actc = from.actc
            bmad = from.bmad
            maxMed = from.maxMed
            coffSc = from.coffSc
            hitcSc = from.hitcSc
            bmadSc = from.bmadSc
            maxMedSc = from.maxMedSc
            concSc = from.concSc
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
            scaledTop = from.scaledTop
            flag = from.flag
            nflg = from.nflg
            highConfActive = from.highConfActive
            representativeSample = from.representativeSample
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
            assayName = from.assayName
            assayDesc = from.assayDesc
            timepointHr = from.timepointHr
            organism = from.organism
            tissue = from.tissue
            cellFormat = from.cellFormat
            cellShortName = from.cellShortName
            assaySourceName = from.assaySourceName
            intendedTargetFamily = from.intendedTargetFamily
            assayListNames = from.assayListNames
            officialSymbolCollapsed = from.officialSymbolCollapsed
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
            s2Id = from.s2Id
            s1Id = from.s1Id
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

        override fun fitc(fitc: Int?): Builder = apply { this.fitc = fitc }

        override fun fitcOrdr(fitcOrdr: Int?): Builder = apply { this.fitcOrdr = fitcOrdr }

        override fun actp(actp: Double?): Builder = apply { this.actp = actp }

        override fun modelType(modelType: Int?): Builder = apply { this.modelType = modelType }

        override fun coff(coff: Double?): Builder = apply { this.coff = coff }

        override fun hitc(hitc: Double?): Builder = apply { this.hitc = hitc }

        override fun actc(actc: Boolean?): Builder = apply { this.actc = actc }

        override fun bmad(bmad: Double?): Builder = apply { this.bmad = bmad }

        override fun maxMed(maxMed: Double?): Builder = apply { this.maxMed = maxMed }

        override fun coffSc(coffSc: Double?): Builder = apply { this.coffSc = coffSc }

        override fun hitcSc(hitcSc: Double?): Builder = apply { this.hitcSc = hitcSc }

        override fun bmadSc(bmadSc: Double?): Builder = apply { this.bmadSc = bmadSc }

        override fun maxMedSc(maxMedSc: Double?): Builder = apply { this.maxMedSc = maxMedSc }

        override fun concSc(concSc: Double?): Builder = apply { this.concSc = concSc }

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

        override fun scaledTop(scaledTop: Double?): Builder = apply { this.scaledTop = scaledTop }

        override fun flag(flag: String?): Builder = apply { this.flag = flag }

        override fun nflg(nflg: Long?): Builder = apply { this.nflg = nflg }

        override fun highConfActive(highConfActive: Boolean?): Builder = apply {
            this.highConfActive = highConfActive
        }

        override fun representativeSample(representativeSample: Boolean?): Builder = apply {
            this.representativeSample = representativeSample
        }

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

        override fun assayName(assayName: String?): Builder = apply { this.assayName = assayName }

        override fun assayDesc(assayDesc: String?): Builder = apply { this.assayDesc = assayDesc }

        override fun timepointHr(timepointHr: Double?): Builder = apply {
            this.timepointHr = timepointHr
        }

        override fun organism(organism: String?): Builder = apply { this.organism = organism }

        override fun tissue(tissue: String?): Builder = apply { this.tissue = tissue }

        override fun cellFormat(cellFormat: String?): Builder = apply {
            this.cellFormat = cellFormat
        }

        override fun cellShortName(cellShortName: String?): Builder = apply {
            this.cellShortName = cellShortName
        }

        override fun assaySourceName(assaySourceName: String?): Builder = apply {
            this.assaySourceName = assaySourceName
        }

        override fun intendedTargetFamily(intendedTargetFamily: String?): Builder = apply {
            this.intendedTargetFamily = intendedTargetFamily
        }

        override fun assayListNames(assayListNames: String?): Builder = apply {
            this.assayListNames = assayListNames
        }

        override fun officialSymbolCollapsed(officialSymbolCollapsed: String?): Builder = apply {
            this.officialSymbolCollapsed = officialSymbolCollapsed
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

        override fun s2Id(s2Id: Long?): Builder = apply { this.s2Id = s2Id }

        override fun s1Id(s1Id: Long?): Builder = apply { this.s1Id = s1Id }

        override fun exportDate(exportDate: OffsetDateTime?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): BioactivitySummaryResponse =
            BioactivitySummaryResponse(
                id = id,
                cichemId = cichemId,
                dsstoxSubstanceId = dsstoxSubstanceId,
                aeid = aeid,
                assayComponentEndpointName = assayComponentEndpointName,
                modl = modl,
                fitc = fitc,
                fitcOrdr = fitcOrdr,
                actp = actp,
                modelType = modelType,
                coff = coff,
                hitc = hitc,
                actc = actc,
                bmad = bmad,
                maxMed = maxMed,
                coffSc = coffSc,
                hitcSc = hitcSc,
                bmadSc = bmadSc,
                maxMedSc = maxMedSc,
                concSc = concSc,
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
                scaledTop = scaledTop,
                flag = flag,
                nflg = nflg,
                highConfActive = highConfActive,
                representativeSample = representativeSample,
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
                assayName = assayName,
                assayDesc = assayDesc,
                timepointHr = timepointHr,
                organism = organism,
                tissue = tissue,
                cellFormat = cellFormat,
                cellShortName = cellShortName,
                assaySourceName = assaySourceName,
                intendedTargetFamily = intendedTargetFamily,
                assayListNames = assayListNames,
                officialSymbolCollapsed = officialSymbolCollapsed,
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
                s2Id = s2Id,
                s1Id = s1Id,
                exportDate = exportDate,
                dataVersion = dataVersion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BioactivitySummaryResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                dsstoxSubstanceId == other.dsstoxSubstanceId &&
                aeid == other.aeid &&
                assayComponentEndpointName == other.assayComponentEndpointName &&
                modl == other.modl &&
                fitc == other.fitc &&
                fitcOrdr == other.fitcOrdr &&
                actp == other.actp &&
                modelType == other.modelType &&
                coff == other.coff &&
                hitc == other.hitc &&
                actc == other.actc &&
                bmad == other.bmad &&
                maxMed == other.maxMed &&
                coffSc == other.coffSc &&
                hitcSc == other.hitcSc &&
                bmadSc == other.bmadSc &&
                maxMedSc == other.maxMedSc &&
                concSc == other.concSc &&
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
                scaledTop == other.scaledTop &&
                flag == other.flag &&
                nflg == other.nflg &&
                highConfActive == other.highConfActive &&
                representativeSample == other.representativeSample &&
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
                assayName == other.assayName &&
                assayDesc == other.assayDesc &&
                timepointHr == other.timepointHr &&
                organism == other.organism &&
                tissue == other.tissue &&
                cellFormat == other.cellFormat &&
                cellShortName == other.cellShortName &&
                assaySourceName == other.assaySourceName &&
                intendedTargetFamily == other.intendedTargetFamily &&
                assayListNames == other.assayListNames &&
                officialSymbolCollapsed == other.officialSymbolCollapsed &&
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
                s2Id == other.s2Id &&
                s1Id == other.s1Id &&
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
            fitc,
            fitcOrdr,
            actp,
            modelType,
            coff,
            hitc,
            actc,
            bmad,
            maxMed,
            coffSc,
            hitcSc,
            bmadSc,
            maxMedSc,
            concSc,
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
            scaledTop,
            flag,
            nflg,
            highConfActive,
            representativeSample,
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
            assayName,
            assayDesc,
            timepointHr,
            organism,
            tissue,
            cellFormat,
            cellShortName,
            assaySourceName,
            intendedTargetFamily,
            assayListNames,
            officialSymbolCollapsed,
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
            s2Id,
            s1Id,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "BioactivitySummaryResponse{id=$id, cichemId=$cichemId, dsstoxSubstanceId=$dsstoxSubstanceId, aeid=$aeid, assayComponentEndpointName=$assayComponentEndpointName, modl=$modl, fitc=$fitc, fitcOrdr=$fitcOrdr, actp=$actp, modelType=$modelType, coff=$coff, hitc=$hitc, actc=$actc, bmad=$bmad, maxMed=$maxMed, coffSc=$coffSc, hitcSc=$hitcSc, bmadSc=$bmadSc, maxMedSc=$maxMedSc, concSc=$concSc, a=$a, ac10=$ac10, ac1Sd=$ac1Sd, ac20=$ac20, ac5=$ac5, ac50=$ac50, ac50Loss=$ac50Loss, acc=$acc, b=$b, bmd=$bmd, bmdl=$bmdl, bmdu=$bmdu, bmr=$bmr, caikwt=$caikwt, er=$er, ga=$ga, hitcall=$hitcall, la=$la, loec=$loec, mll=$mll, p=$p, q=$q, rmse=$rmse, top=$top, topOverCutoff=$topOverCutoff, tp=$tp, scaledTop=$scaledTop, flag=$flag, nflg=$nflg, highConfActive=$highConfActive, representativeSample=$representativeSample, cytotoxMedianUm=$cytotoxMedianUm, cytotoxLowerBoundUm=$cytotoxLowerBoundUm, aedAc50Sumcl50=$aedAc50Sumcl50, aedAc50Sumcl95=$aedAc50Sumcl95, aedAccSumcl50=$aedAccSumcl50, aedAccSumcl95=$aedAccSumcl95, aedBmdSumcl50=$aedBmdSumcl50, aedBmdSumcl95=$aedBmdSumcl95, aedValUnit=$aedValUnit, httkModel=$httkModel, invitrodbVersion=$invitrodbVersion, httkVersion=$httkVersion, cytotoxLowerCss50=$cytotoxLowerCss50, cytotoxMedianCss50=$cytotoxMedianCss50, cytotoxLowerCss95=$cytotoxLowerCss95, cytotoxMedianCss95=$cytotoxMedianCss95, assayName=$assayName, assayDesc=$assayDesc, timepointHr=$timepointHr, organism=$organism, tissue=$tissue, cellFormat=$cellFormat, cellShortName=$cellShortName, assaySourceName=$assaySourceName, intendedTargetFamily=$intendedTargetFamily, assayListNames=$assayListNames, officialSymbolCollapsed=$officialSymbolCollapsed, cytotoxMedianRaw=$cytotoxMedianRaw, cytotoxMad=$cytotoxMad, globalMad=$globalMad, cytotoxMedianLog=$cytotoxMedianLog, cytotoxNtested=$cytotoxNtested, cytotoxNhit=$cytotoxNhit, cytotoxLowerBoundLog=$cytotoxLowerBoundLog, chid=$chid, spid=$spid, m5Id=$m5Id, m4Id=$m4Id, s2Id=$s2Id, s1Id=$s1Id, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<BioactivitySummaryResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
