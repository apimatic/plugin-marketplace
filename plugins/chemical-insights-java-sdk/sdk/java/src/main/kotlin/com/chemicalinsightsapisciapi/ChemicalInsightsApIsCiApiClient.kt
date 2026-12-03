package com.chemicalinsightsapisciapi

import com.chemicalinsightsapisciapi.api.ChemicalDetails
import com.chemicalinsightsapisciapi.api.ChemicalImage
import com.chemicalinsightsapisciapi.api.ChemicalProperties
import com.chemicalinsightsapisciapi.api.ChemicalSearch
import com.chemicalinsightsapisciapi.api.CollectionChemicals
import com.chemicalinsightsapisciapi.api.Emission
import com.chemicalinsightsapisciapi.api.ExposureCacheInfrastructure
import com.chemicalinsightsapisciapi.api.ExposureCdrConsumerData
import com.chemicalinsightsapisciapi.api.ExposureCdrConsumerSummary
import com.chemicalinsightsapisciapi.api.ExposureCdrIndustrialData
import com.chemicalinsightsapisciapi.api.ExposureCdrIndustrialSummary
import com.chemicalinsightsapisciapi.api.ExposureExposureInferences
import com.chemicalinsightsapisciapi.api.ExposureFunctionalUse
import com.chemicalinsightsapisciapi.api.ExposureIntakeExposurePathways
import com.chemicalinsightsapisciapi.api.ExposureIntakeSummary
import com.chemicalinsightsapisciapi.api.ExposureListPresence
import com.chemicalinsightsapisciapi.api.ExposureMedia
import com.chemicalinsightsapisciapi.api.ExposureProductCategories
import com.chemicalinsightsapisciapi.api.ExposureProductComposition
import com.chemicalinsightsapisciapi.api.ExposureUseCollections
import com.chemicalinsightsapisciapi.api.ExposureUseFunctionCategoryDefinitions
import com.chemicalinsightsapisciapi.api.ExposureUseListPresenceKeywordDefinitions
import com.chemicalinsightsapisciapi.api.ExposureUsePucDefinitions
import com.chemicalinsightsapisciapi.api.ExposureUseSummary
import com.chemicalinsightsapisciapi.api.GridConfig
import com.chemicalinsightsapisciapi.api.HazardCarcinogenicClassification
import com.chemicalinsightsapisciapi.api.HazardModelsExecutiveSummary
import com.chemicalinsightsapisciapi.api.HazardSkinSensitization
import com.chemicalinsightsapisciapi.api.HazardTargetedAssaysAssayAnnotation
import com.chemicalinsightsapisciapi.api.HazardTargetedAssaysAssayLists
import com.chemicalinsightsapisciapi.api.HazardTargetedAssaysBioactivity
import com.chemicalinsightsapisciapi.api.HazardTargetedAssaysMcAllData
import com.chemicalinsightsapisciapi.api.HazardTargetedAssaysMcBioactivitySummary
import com.chemicalinsightsapisciapi.api.HazardTargetedAssaysMcBioactivitySummaryByAssayList
import com.chemicalinsightsapisciapi.api.HazardTargetedAssaysMcRepresentativeSample
import com.chemicalinsightsapisciapi.api.HazardTargetedAssaysMinimumBioactivity
import com.chemicalinsightsapisciapi.api.HazardTargetedAssaysScAllData
import com.chemicalinsightsapisciapi.api.HazardTargetedAssaysScBioactivitySummary
import com.chemicalinsightsapisciapi.api.HazardTargetedAssaysScBioactivitySummaryByAssayList
import com.chemicalinsightsapisciapi.api.HazardTargetedAssaysScRepresentativeSample
import com.chemicalinsightsapisciapi.api.HelpContent
import com.chemicalinsightsapisciapi.api.HtppCategorySummary
import com.chemicalinsightsapisciapi.api.Httk
import com.chemicalinsightsapisciapi.api.IdentifierTypes
import com.chemicalinsightsapisciapi.api.Invitrotk
import com.chemicalinsightsapisciapi.api.Invivo
import com.chemicalinsightsapisciapi.api.Ivive
import com.chemicalinsightsapisciapi.api.LinkSpecs
import com.chemicalinsightsapisciapi.api.PredictedEmission
import com.chemicalinsightsapisciapi.api.ProductionUse
import com.chemicalinsightsapisciapi.api.QcLevels
import com.chemicalinsightsapisciapi.api.Tk
import com.chemicalinsightsapisciapi.core.HeadersFactory
import com.chemicalinsightsapisciapi.core.QueryParameterFactory
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.TemplateParameterFactory
import com.chemicalinsightsapisciapi.core.UriFactory
import com.chemicalinsightsapisciapi.core.http.ConfiguredHttpClient
import com.chemicalinsightsapisciapi.core.http.HttpClient
import com.chemicalinsightsapisciapi.core.retry.RetryConfiguration
import java.time.Clock
import java.time.Duration

/** The CI API provides programmtic access to public data through a set of endpoints. */
class ChemicalInsightsApIsCiApiClient private constructor(configuration: ClientConfiguration) :
    AutoCloseable {

    private val rawClient: RawClient
    private val server: Server

    init {
        val uriFactory = UriFactory(TemplateParameterFactory(), QueryParameterFactory())
        val configuredHttpClient =
            ConfiguredHttpClient.create(
                configuration.httpClient,
                configuration.okHttpClient,
                configuration.idleTimeout,
                configuration.retry.timeout,
            )
        rawClient =
            RawClient(
                configuredHttpClient,
                uriFactory,
                HeadersFactory(),
                configuration.retry,
                configuration.clock,
            )
        server = Server(configuration.serverConfiguration)
    }

    /** Read-only chemical details lookup operations */
    @get:JvmName("chemicalDetails")
    val chemicalDetails: ChemicalDetails by lazy { ChemicalDetails(rawClient, server) }

    /** Chemical structure image rendering from SMILES */
    @get:JvmName("chemicalImage")
    val chemicalImage: ChemicalImage by lazy { ChemicalImage(rawClient, server) }

    /** Chemical property records for a single cichem_id. */
    @get:JvmName("chemicalProperties")
    val chemicalProperties: ChemicalProperties by lazy { ChemicalProperties(rawClient, server) }

    /** Read-only chemical search by modified search value */
    @get:JvmName("chemicalSearch")
    val chemicalSearch: ChemicalSearch by lazy { ChemicalSearch(rawClient, server) }

    /** Read-only collection to chemical link lookup operations */
    @get:JvmName("collectionChemicals")
    val collectionChemicals: CollectionChemicals by lazy { CollectionChemicals(rawClient, server) }

    /** Chemical emission data by compartment and activity */
    @get:JvmName("emission") val emission: Emission by lazy { Emission(rawClient, server) }

    /** EPA CDR Consumer and Commercial use data */
    @get:JvmName("exposureCdrConsumerData")
    val exposureCdrConsumerData: ExposureCdrConsumerData by lazy {
        ExposureCdrConsumerData(rawClient, server)
    }

    /** Summary of commercial or consumer use categories in EPA CDR */
    @get:JvmName("exposureCdrConsumerSummary")
    val exposureCdrConsumerSummary: ExposureCdrConsumerSummary by lazy {
        ExposureCdrConsumerSummary(rawClient, server)
    }

    /** EPA CDR Industrial use data */
    @get:JvmName("exposureCdrIndustrialData")
    val exposureCdrIndustrialData: ExposureCdrIndustrialData by lazy {
        ExposureCdrIndustrialData(rawClient, server)
    }

    /**
     * Summary of industrial use North American Industry Classification System categories in EPA CDR
     */
    @get:JvmName("exposureCdrIndustrialSummary")
    val exposureCdrIndustrialSummary: ExposureCdrIndustrialSummary by lazy {
        ExposureCdrIndustrialSummary(rawClient, server)
    }

    /** Exposure card cache snapshot and refresh status */
    @get:JvmName("exposureCacheInfrastructure")
    val exposureCacheInfrastructure: ExposureCacheInfrastructure by lazy {
        ExposureCacheInfrastructure(rawClient, server)
    }

    /** Exposures inferred from biomonitoring */
    @get:JvmName("exposureExposureInferences")
    val exposureExposureInferences: ExposureExposureInferences by lazy {
        ExposureExposureInferences(rawClient, server)
    }

    /** Exposure - Collected and Predicted Data on Functional Use. */
    @get:JvmName("exposureFunctionalUse")
    val exposureFunctionalUse: ExposureFunctionalUse by lazy {
        ExposureFunctionalUse(rawClient, server)
    }

    /** Predicted exposure pathway probabilities from the SEEM framework for chemicals */
    @get:JvmName("exposureIntakeExposurePathways")
    val exposureIntakeExposurePathways: ExposureIntakeExposurePathways by lazy {
        ExposureIntakeExposurePathways(rawClient, server)
    }

    /**
     * Exposure intake data combining prediction and inference data for Total demographic using
     * SEEM3-Consensus method
     */
    @get:JvmName("exposureIntakeSummary")
    val exposureIntakeSummary: ExposureIntakeSummary by lazy {
        ExposureIntakeSummary(rawClient, server)
    }

    /** List presence data for chemicals in CiExpo-Use */
    @get:JvmName("exposureListPresence")
    val exposureListPresence: ExposureListPresence by lazy {
        ExposureListPresence(rawClient, server)
    }

    /** Query harmonized media occurrence data from sample summaries and study detections */
    @get:JvmName("exposureMedia")
    val exposureMedia: ExposureMedia by lazy { ExposureMedia(rawClient, server) }

    /** Summary of product category occurrence in CiExpo-Use */
    @get:JvmName("exposureProductCategories")
    val exposureProductCategories: ExposureProductCategories by lazy {
        ExposureProductCategories(rawClient, server)
    }

    /** Composition of consumer products in CiExpo-Use */
    @get:JvmName("exposureProductComposition")
    val exposureProductComposition: ExposureProductComposition by lazy {
        ExposureProductComposition(rawClient, server)
    }

    /** Function category definitions */
    @get:JvmName("exposureUseFunctionCategoryDefinitions")
    val exposureUseFunctionCategoryDefinitions: ExposureUseFunctionCategoryDefinitions by lazy {
        ExposureUseFunctionCategoryDefinitions(rawClient, server)
    }

    /** List Presence Keyword definitions */
    @get:JvmName("exposureUseListPresenceKeywordDefinitions")
    val exposureUseListPresenceKeywordDefinitions:
        ExposureUseListPresenceKeywordDefinitions by lazy {
        ExposureUseListPresenceKeywordDefinitions(rawClient, server)
    }

    /** Product Use Category definitions */
    @get:JvmName("exposureUsePucDefinitions")
    val exposureUsePucDefinitions: ExposureUsePucDefinitions by lazy {
        ExposureUsePucDefinitions(rawClient, server)
    }

    /** Exposure data collections definitions */
    @get:JvmName("exposureUseCollections")
    val exposureUseCollections: ExposureUseCollections by lazy {
        ExposureUseCollections(rawClient, server)
    }

    /** Executive summary statistics aggregating exposure-use data across multiple sources */
    @get:JvmName("exposureUseSummary")
    val exposureUseSummary: ExposureUseSummary by lazy { ExposureUseSummary(rawClient, server) }

    /** Read and write access to UI grid configuration (grid metadata and column definitions). */
    @get:JvmName("gridConfig") val gridConfig: GridConfig by lazy { GridConfig(rawClient, server) }

    /** HTPP (High-Throughput Phenotypic Profiling) category-level profiling data */
    @get:JvmName("htppCategorySummary")
    val htppCategorySummary: HtppCategorySummary by lazy { HtppCategorySummary(rawClient, server) }

    @get:JvmName("hazardCarcinogenicClassification")
    val hazardCarcinogenicClassification: HazardCarcinogenicClassification by lazy {
        HazardCarcinogenicClassification(rawClient, server)
    }

    @get:JvmName("hazardSkinSensitization")
    val hazardSkinSensitization: HazardSkinSensitization by lazy {
        HazardSkinSensitization(rawClient, server)
    }

    /** Per-endpoint (aeid) assay-design annotations: assay/source/target/gene metadata. */
    @get:JvmName("hazardTargetedAssaysAssayAnnotation")
    val hazardTargetedAssaysAssayAnnotation: HazardTargetedAssaysAssayAnnotation by lazy {
        HazardTargetedAssaysAssayAnnotation(rawClient, server)
    }

    /** Curated assay lists with member endpoints (aeid) and endpoint counts. */
    @get:JvmName("hazardTargetedAssaysAssayLists")
    val hazardTargetedAssaysAssayLists: HazardTargetedAssaysAssayLists by lazy {
        HazardTargetedAssaysAssayLists(rawClient, server)
    }

    /**
     * Per mc endpoint bioactivity with sc representative overlay, AEDs, cytotox and assay
     * annotations.
     */
    @get:JvmName("hazardTargetedAssaysBioactivity")
    val hazardTargetedAssaysBioactivity: HazardTargetedAssaysBioactivity by lazy {
        HazardTargetedAssaysBioactivity(rawClient, server)
    }

    /**
     * Multi-concentration (mc) level-5 data joined to annotations, cytotox and AEDs; one row per
     * mc5 sample/endpoint.
     */
    @get:JvmName("hazardTargetedAssaysMcAllData")
    val hazardTargetedAssaysMcAllData: HazardTargetedAssaysMcAllData by lazy {
        HazardTargetedAssaysMcAllData(rawClient, server)
    }

    /** Per-substance mc summary: tested/active endpoint counts, % active, AC50 range/median. */
    @get:JvmName("hazardTargetedAssaysMcBioactivitySummary")
    val hazardTargetedAssaysMcBioactivitySummary: HazardTargetedAssaysMcBioactivitySummary by lazy {
        HazardTargetedAssaysMcBioactivitySummary(rawClient, server)
    }

    /**
     * Per-substance x assay-list mc summary: tested/active counts, % active, % screened, AC50
     * range/median.
     */
    @get:JvmName("hazardTargetedAssaysMcBioactivitySummaryByAssayList")
    val hazardTargetedAssaysMcBioactivitySummaryByAssayList:
        HazardTargetedAssaysMcBioactivitySummaryByAssayList by lazy {
        HazardTargetedAssaysMcBioactivitySummaryByAssayList(rawClient, server)
    }

    /** Representative mc sample per (aeid, substance): consensus active/inactive, single row. */
    @get:JvmName("hazardTargetedAssaysMcRepresentativeSample")
    val hazardTargetedAssaysMcRepresentativeSample:
        HazardTargetedAssaysMcRepresentativeSample by lazy {
        HazardTargetedAssaysMcRepresentativeSample(rawClient, server)
    }

    /** Minimum bioactive concentrations (MBC) and MBC-derived AEDs per substance. */
    @get:JvmName("hazardTargetedAssaysMinimumBioactivity")
    val hazardTargetedAssaysMinimumBioactivity: HazardTargetedAssaysMinimumBioactivity by lazy {
        HazardTargetedAssaysMinimumBioactivity(rawClient, server)
    }

    /**
     * Single-concentration (sc) points joined to chemical/sample and endpoint; one row per sc1
     * point.
     */
    @get:JvmName("hazardTargetedAssaysScAllData")
    val hazardTargetedAssaysScAllData: HazardTargetedAssaysScAllData by lazy {
        HazardTargetedAssaysScAllData(rawClient, server)
    }

    /** Per-substance sc summary: tested/active endpoint counts and % active. */
    @get:JvmName("hazardTargetedAssaysScBioactivitySummary")
    val hazardTargetedAssaysScBioactivitySummary: HazardTargetedAssaysScBioactivitySummary by lazy {
        HazardTargetedAssaysScBioactivitySummary(rawClient, server)
    }

    /** Per-substance x assay-list sc summary: tested/active counts, % active, % screened. */
    @get:JvmName("hazardTargetedAssaysScBioactivitySummaryByAssayList")
    val hazardTargetedAssaysScBioactivitySummaryByAssayList:
        HazardTargetedAssaysScBioactivitySummaryByAssayList by lazy {
        HazardTargetedAssaysScBioactivitySummaryByAssayList(rawClient, server)
    }

    /** Representative sc sample per (aeid, substance): consensus hitcall at lowest tested conc. */
    @get:JvmName("hazardTargetedAssaysScRepresentativeSample")
    val hazardTargetedAssaysScRepresentativeSample:
        HazardTargetedAssaysScRepresentativeSample by lazy {
        HazardTargetedAssaysScRepresentativeSample(rawClient, server)
    }

    /**
     * Executive summary of hazard model data availability and result classification across
     * bioactivity-based and structure-based models for a chemical
     */
    @get:JvmName("hazardModelsExecutiveSummary")
    val hazardModelsExecutiveSummary: HazardModelsExecutiveSummary by lazy {
        HazardModelsExecutiveSummary(rawClient, server)
    }

    /**
     * Read access to UI help content configuration used by the Navigator frontend for tooltips and
     * panel help text.
     */
    @get:JvmName("helpContent")
    val helpContent: HelpContent by lazy { HelpContent(rawClient, server) }

    /**
     * Toxicokinetic parameters predicted using HTTK models, including chemical half-life and total
     * clearance.
     */
    @get:JvmName("httk") val httk: Httk by lazy { Httk(rawClient, server) }

    /** Read-only identifier type list operation */
    @get:JvmName("identifierTypes")
    val identifierTypes: IdentifierTypes by lazy { IdentifierTypes(rawClient, server) }

    /**
     * In vitro measurements of toxicokinetic properties, including chemical-specific intrinsic
     * hepatic clearance (Clint) and fraction unbound in plasma (fup), measured in vitro or
     * predicted with a QSPR model.
     */
    @get:JvmName("invitrotk") val invitrotk: Invitrotk by lazy { Invitrotk(rawClient, server) }

    /**
     * In vivo experimental measurements of toxicokinetic properties, mostly from animal studies,
     * with human data used by default when available.
     */
    @get:JvmName("invivo") val invivo: Invivo by lazy { Invivo(rawClient, server) }

    /**
     * IVIVE factors predicted with HTTK, typically steady-state plasma concentration (Css) as a
     * function of unit exposure, used to convert in vitro bioactive concentrations into
     * administered equivalent doses.
     */
    @get:JvmName("ivive") val ivive: Ivive by lazy { Ivive(rawClient, server) }

    /**
     * Read access to UI link specifications used by the Navigator frontend for building dynamic
     * links.
     */
    @get:JvmName("linkSpecs") val linkSpecs: LinkSpecs by lazy { LinkSpecs(rawClient, server) }

    /** Predicted chemical emission data by compartment and activity */
    @get:JvmName("predictedEmission")
    val predictedEmission: PredictedEmission by lazy { PredictedEmission(rawClient, server) }

    /** Chemical production and use volume data with min/central/max ranges */
    @get:JvmName("productionUse")
    val productionUse: ProductionUse by lazy { ProductionUse(rawClient, server) }

    /** Read-only access to QC level reference data. */
    @get:JvmName("qcLevels") val qcLevels: QcLevels by lazy { QcLevels(rawClient, server) }

    /** Toxicokinetics (TK) executive summary data availability across multiple tables */
    @get:JvmName("tk") val tk: Tk by lazy { Tk(rawClient, server) }

    @get:JvmName("async")
    val async: ChemicalInsightsApIsCiApiAsyncClient by lazy {
        ChemicalInsightsApIsCiApiAsyncClient(this, rawClient, server)
    }

    override fun close(): Unit = rawClient.close()

    class Builder {
        private val configuration = ClientConfiguration.builder()

        fun serverConfiguration(serverConfiguration: ServerConfiguration): Builder = apply {
            configuration.serverConfiguration(serverConfiguration)
        }

        fun httpClient(httpClient: HttpClient): Builder = apply {
            configuration.httpClient(httpClient)
        }

        fun httpClient(httpClient: okhttp3.OkHttpClient): Builder = apply {
            configuration.httpClient(httpClient)
        }

        fun clock(clock: Clock): Builder = apply { configuration.clock(clock) }

        fun retry(retry: RetryConfiguration): Builder = apply { configuration.retry(retry) }

        fun idleTimeout(idleTimeout: Duration): Builder = apply {
            configuration.idleTimeout(idleTimeout)
        }

        fun build(): ChemicalInsightsApIsCiApiClient =
            ChemicalInsightsApIsCiApiClient(configuration.build())
    }

    companion object {
        @JvmStatic fun builder(): Builder = Builder()
    }
}
