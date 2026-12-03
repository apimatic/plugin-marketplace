package com.chemicalinsightsapisciapi

import com.chemicalinsightsapisciapi.api.async.AsyncChemicalDetails
import com.chemicalinsightsapisciapi.api.async.AsyncChemicalImage
import com.chemicalinsightsapisciapi.api.async.AsyncChemicalProperties
import com.chemicalinsightsapisciapi.api.async.AsyncChemicalSearch
import com.chemicalinsightsapisciapi.api.async.AsyncCollectionChemicals
import com.chemicalinsightsapisciapi.api.async.AsyncEmission
import com.chemicalinsightsapisciapi.api.async.AsyncExposureCacheInfrastructure
import com.chemicalinsightsapisciapi.api.async.AsyncExposureCdrConsumerData
import com.chemicalinsightsapisciapi.api.async.AsyncExposureCdrConsumerSummary
import com.chemicalinsightsapisciapi.api.async.AsyncExposureCdrIndustrialData
import com.chemicalinsightsapisciapi.api.async.AsyncExposureCdrIndustrialSummary
import com.chemicalinsightsapisciapi.api.async.AsyncExposureExposureInferences
import com.chemicalinsightsapisciapi.api.async.AsyncExposureFunctionalUse
import com.chemicalinsightsapisciapi.api.async.AsyncExposureIntakeExposurePathways
import com.chemicalinsightsapisciapi.api.async.AsyncExposureIntakeSummary
import com.chemicalinsightsapisciapi.api.async.AsyncExposureListPresence
import com.chemicalinsightsapisciapi.api.async.AsyncExposureMedia
import com.chemicalinsightsapisciapi.api.async.AsyncExposureProductCategories
import com.chemicalinsightsapisciapi.api.async.AsyncExposureProductComposition
import com.chemicalinsightsapisciapi.api.async.AsyncExposureUseCollections
import com.chemicalinsightsapisciapi.api.async.AsyncExposureUseFunctionCategoryDefinitions
import com.chemicalinsightsapisciapi.api.async.AsyncExposureUseListPresenceKeywordDefinitions
import com.chemicalinsightsapisciapi.api.async.AsyncExposureUsePucDefinitions
import com.chemicalinsightsapisciapi.api.async.AsyncExposureUseSummary
import com.chemicalinsightsapisciapi.api.async.AsyncGridConfig
import com.chemicalinsightsapisciapi.api.async.AsyncHazardCarcinogenicClassification
import com.chemicalinsightsapisciapi.api.async.AsyncHazardModelsExecutiveSummary
import com.chemicalinsightsapisciapi.api.async.AsyncHazardSkinSensitization
import com.chemicalinsightsapisciapi.api.async.AsyncHazardTargetedAssaysAssayAnnotation
import com.chemicalinsightsapisciapi.api.async.AsyncHazardTargetedAssaysAssayLists
import com.chemicalinsightsapisciapi.api.async.AsyncHazardTargetedAssaysBioactivity
import com.chemicalinsightsapisciapi.api.async.AsyncHazardTargetedAssaysMcAllData
import com.chemicalinsightsapisciapi.api.async.AsyncHazardTargetedAssaysMcBioactivitySummary
import com.chemicalinsightsapisciapi.api.async.AsyncHazardTargetedAssaysMcBioactivitySummaryByAssayList
import com.chemicalinsightsapisciapi.api.async.AsyncHazardTargetedAssaysMcRepresentativeSample
import com.chemicalinsightsapisciapi.api.async.AsyncHazardTargetedAssaysMinimumBioactivity
import com.chemicalinsightsapisciapi.api.async.AsyncHazardTargetedAssaysScAllData
import com.chemicalinsightsapisciapi.api.async.AsyncHazardTargetedAssaysScBioactivitySummary
import com.chemicalinsightsapisciapi.api.async.AsyncHazardTargetedAssaysScBioactivitySummaryByAssayList
import com.chemicalinsightsapisciapi.api.async.AsyncHazardTargetedAssaysScRepresentativeSample
import com.chemicalinsightsapisciapi.api.async.AsyncHelpContent
import com.chemicalinsightsapisciapi.api.async.AsyncHtppCategorySummary
import com.chemicalinsightsapisciapi.api.async.AsyncHttk
import com.chemicalinsightsapisciapi.api.async.AsyncIdentifierTypes
import com.chemicalinsightsapisciapi.api.async.AsyncInvitrotk
import com.chemicalinsightsapisciapi.api.async.AsyncInvivo
import com.chemicalinsightsapisciapi.api.async.AsyncIvive
import com.chemicalinsightsapisciapi.api.async.AsyncLinkSpecs
import com.chemicalinsightsapisciapi.api.async.AsyncPredictedEmission
import com.chemicalinsightsapisciapi.api.async.AsyncProductionUse
import com.chemicalinsightsapisciapi.api.async.AsyncQcLevels
import com.chemicalinsightsapisciapi.api.async.AsyncTk
import com.chemicalinsightsapisciapi.core.RawClient

/** The CI API provides programmtic access to public data through a set of endpoints. */
class ChemicalInsightsApIsCiApiAsyncClient
internal constructor(
    private val client: ChemicalInsightsApIsCiApiClient,
    private val rawClient: RawClient,
    private val server: Server,
) {

    /** Read-only chemical details lookup operations */
    @get:JvmName("chemicalDetails")
    val chemicalDetails: AsyncChemicalDetails by lazy { AsyncChemicalDetails(rawClient, server) }

    /** Chemical structure image rendering from SMILES */
    @get:JvmName("chemicalImage")
    val chemicalImage: AsyncChemicalImage by lazy { AsyncChemicalImage(rawClient, server) }

    /** Chemical property records for a single cichem_id. */
    @get:JvmName("chemicalProperties")
    val chemicalProperties: AsyncChemicalProperties by lazy {
        AsyncChemicalProperties(rawClient, server)
    }

    /** Read-only chemical search by modified search value */
    @get:JvmName("chemicalSearch")
    val chemicalSearch: AsyncChemicalSearch by lazy { AsyncChemicalSearch(rawClient, server) }

    /** Read-only collection to chemical link lookup operations */
    @get:JvmName("collectionChemicals")
    val collectionChemicals: AsyncCollectionChemicals by lazy {
        AsyncCollectionChemicals(rawClient, server)
    }

    /** Chemical emission data by compartment and activity */
    @get:JvmName("emission")
    val emission: AsyncEmission by lazy { AsyncEmission(rawClient, server) }

    /** EPA CDR Consumer and Commercial use data */
    @get:JvmName("exposureCdrConsumerData")
    val exposureCdrConsumerData: AsyncExposureCdrConsumerData by lazy {
        AsyncExposureCdrConsumerData(rawClient, server)
    }

    /** Summary of commercial or consumer use categories in EPA CDR */
    @get:JvmName("exposureCdrConsumerSummary")
    val exposureCdrConsumerSummary: AsyncExposureCdrConsumerSummary by lazy {
        AsyncExposureCdrConsumerSummary(rawClient, server)
    }

    /** EPA CDR Industrial use data */
    @get:JvmName("exposureCdrIndustrialData")
    val exposureCdrIndustrialData: AsyncExposureCdrIndustrialData by lazy {
        AsyncExposureCdrIndustrialData(rawClient, server)
    }

    /**
     * Summary of industrial use North American Industry Classification System categories in EPA CDR
     */
    @get:JvmName("exposureCdrIndustrialSummary")
    val exposureCdrIndustrialSummary: AsyncExposureCdrIndustrialSummary by lazy {
        AsyncExposureCdrIndustrialSummary(rawClient, server)
    }

    /** Exposure card cache snapshot and refresh status */
    @get:JvmName("exposureCacheInfrastructure")
    val exposureCacheInfrastructure: AsyncExposureCacheInfrastructure by lazy {
        AsyncExposureCacheInfrastructure(rawClient, server)
    }

    /** Exposures inferred from biomonitoring */
    @get:JvmName("exposureExposureInferences")
    val exposureExposureInferences: AsyncExposureExposureInferences by lazy {
        AsyncExposureExposureInferences(rawClient, server)
    }

    /** Exposure - Collected and Predicted Data on Functional Use. */
    @get:JvmName("exposureFunctionalUse")
    val exposureFunctionalUse: AsyncExposureFunctionalUse by lazy {
        AsyncExposureFunctionalUse(rawClient, server)
    }

    /** Predicted exposure pathway probabilities from the SEEM framework for chemicals */
    @get:JvmName("exposureIntakeExposurePathways")
    val exposureIntakeExposurePathways: AsyncExposureIntakeExposurePathways by lazy {
        AsyncExposureIntakeExposurePathways(rawClient, server)
    }

    /**
     * Exposure intake data combining prediction and inference data for Total demographic using
     * SEEM3-Consensus method
     */
    @get:JvmName("exposureIntakeSummary")
    val exposureIntakeSummary: AsyncExposureIntakeSummary by lazy {
        AsyncExposureIntakeSummary(rawClient, server)
    }

    /** List presence data for chemicals in CiExpo-Use */
    @get:JvmName("exposureListPresence")
    val exposureListPresence: AsyncExposureListPresence by lazy {
        AsyncExposureListPresence(rawClient, server)
    }

    /** Query harmonized media occurrence data from sample summaries and study detections */
    @get:JvmName("exposureMedia")
    val exposureMedia: AsyncExposureMedia by lazy { AsyncExposureMedia(rawClient, server) }

    /** Summary of product category occurrence in CiExpo-Use */
    @get:JvmName("exposureProductCategories")
    val exposureProductCategories: AsyncExposureProductCategories by lazy {
        AsyncExposureProductCategories(rawClient, server)
    }

    /** Composition of consumer products in CiExpo-Use */
    @get:JvmName("exposureProductComposition")
    val exposureProductComposition: AsyncExposureProductComposition by lazy {
        AsyncExposureProductComposition(rawClient, server)
    }

    /** Function category definitions */
    @get:JvmName("exposureUseFunctionCategoryDefinitions")
    val exposureUseFunctionCategoryDefinitions:
        AsyncExposureUseFunctionCategoryDefinitions by lazy {
        AsyncExposureUseFunctionCategoryDefinitions(rawClient, server)
    }

    /** List Presence Keyword definitions */
    @get:JvmName("exposureUseListPresenceKeywordDefinitions")
    val exposureUseListPresenceKeywordDefinitions:
        AsyncExposureUseListPresenceKeywordDefinitions by lazy {
        AsyncExposureUseListPresenceKeywordDefinitions(rawClient, server)
    }

    /** Product Use Category definitions */
    @get:JvmName("exposureUsePucDefinitions")
    val exposureUsePucDefinitions: AsyncExposureUsePucDefinitions by lazy {
        AsyncExposureUsePucDefinitions(rawClient, server)
    }

    /** Exposure data collections definitions */
    @get:JvmName("exposureUseCollections")
    val exposureUseCollections: AsyncExposureUseCollections by lazy {
        AsyncExposureUseCollections(rawClient, server)
    }

    /** Executive summary statistics aggregating exposure-use data across multiple sources */
    @get:JvmName("exposureUseSummary")
    val exposureUseSummary: AsyncExposureUseSummary by lazy {
        AsyncExposureUseSummary(rawClient, server)
    }

    /** Read and write access to UI grid configuration (grid metadata and column definitions). */
    @get:JvmName("gridConfig")
    val gridConfig: AsyncGridConfig by lazy { AsyncGridConfig(rawClient, server) }

    /** HTPP (High-Throughput Phenotypic Profiling) category-level profiling data */
    @get:JvmName("htppCategorySummary")
    val htppCategorySummary: AsyncHtppCategorySummary by lazy {
        AsyncHtppCategorySummary(rawClient, server)
    }

    @get:JvmName("hazardCarcinogenicClassification")
    val hazardCarcinogenicClassification: AsyncHazardCarcinogenicClassification by lazy {
        AsyncHazardCarcinogenicClassification(rawClient, server)
    }

    @get:JvmName("hazardSkinSensitization")
    val hazardSkinSensitization: AsyncHazardSkinSensitization by lazy {
        AsyncHazardSkinSensitization(rawClient, server)
    }

    /** Per-endpoint (aeid) assay-design annotations: assay/source/target/gene metadata. */
    @get:JvmName("hazardTargetedAssaysAssayAnnotation")
    val hazardTargetedAssaysAssayAnnotation: AsyncHazardTargetedAssaysAssayAnnotation by lazy {
        AsyncHazardTargetedAssaysAssayAnnotation(rawClient, server)
    }

    /** Curated assay lists with member endpoints (aeid) and endpoint counts. */
    @get:JvmName("hazardTargetedAssaysAssayLists")
    val hazardTargetedAssaysAssayLists: AsyncHazardTargetedAssaysAssayLists by lazy {
        AsyncHazardTargetedAssaysAssayLists(rawClient, server)
    }

    /**
     * Per mc endpoint bioactivity with sc representative overlay, AEDs, cytotox and assay
     * annotations.
     */
    @get:JvmName("hazardTargetedAssaysBioactivity")
    val hazardTargetedAssaysBioactivity: AsyncHazardTargetedAssaysBioactivity by lazy {
        AsyncHazardTargetedAssaysBioactivity(rawClient, server)
    }

    /**
     * Multi-concentration (mc) level-5 data joined to annotations, cytotox and AEDs; one row per
     * mc5 sample/endpoint.
     */
    @get:JvmName("hazardTargetedAssaysMcAllData")
    val hazardTargetedAssaysMcAllData: AsyncHazardTargetedAssaysMcAllData by lazy {
        AsyncHazardTargetedAssaysMcAllData(rawClient, server)
    }

    /** Per-substance mc summary: tested/active endpoint counts, % active, AC50 range/median. */
    @get:JvmName("hazardTargetedAssaysMcBioactivitySummary")
    val hazardTargetedAssaysMcBioactivitySummary:
        AsyncHazardTargetedAssaysMcBioactivitySummary by lazy {
        AsyncHazardTargetedAssaysMcBioactivitySummary(rawClient, server)
    }

    /**
     * Per-substance x assay-list mc summary: tested/active counts, % active, % screened, AC50
     * range/median.
     */
    @get:JvmName("hazardTargetedAssaysMcBioactivitySummaryByAssayList")
    val hazardTargetedAssaysMcBioactivitySummaryByAssayList:
        AsyncHazardTargetedAssaysMcBioactivitySummaryByAssayList by lazy {
        AsyncHazardTargetedAssaysMcBioactivitySummaryByAssayList(rawClient, server)
    }

    /** Representative mc sample per (aeid, substance): consensus active/inactive, single row. */
    @get:JvmName("hazardTargetedAssaysMcRepresentativeSample")
    val hazardTargetedAssaysMcRepresentativeSample:
        AsyncHazardTargetedAssaysMcRepresentativeSample by lazy {
        AsyncHazardTargetedAssaysMcRepresentativeSample(rawClient, server)
    }

    /** Minimum bioactive concentrations (MBC) and MBC-derived AEDs per substance. */
    @get:JvmName("hazardTargetedAssaysMinimumBioactivity")
    val hazardTargetedAssaysMinimumBioactivity:
        AsyncHazardTargetedAssaysMinimumBioactivity by lazy {
        AsyncHazardTargetedAssaysMinimumBioactivity(rawClient, server)
    }

    /**
     * Single-concentration (sc) points joined to chemical/sample and endpoint; one row per sc1
     * point.
     */
    @get:JvmName("hazardTargetedAssaysScAllData")
    val hazardTargetedAssaysScAllData: AsyncHazardTargetedAssaysScAllData by lazy {
        AsyncHazardTargetedAssaysScAllData(rawClient, server)
    }

    /** Per-substance sc summary: tested/active endpoint counts and % active. */
    @get:JvmName("hazardTargetedAssaysScBioactivitySummary")
    val hazardTargetedAssaysScBioactivitySummary:
        AsyncHazardTargetedAssaysScBioactivitySummary by lazy {
        AsyncHazardTargetedAssaysScBioactivitySummary(rawClient, server)
    }

    /** Per-substance x assay-list sc summary: tested/active counts, % active, % screened. */
    @get:JvmName("hazardTargetedAssaysScBioactivitySummaryByAssayList")
    val hazardTargetedAssaysScBioactivitySummaryByAssayList:
        AsyncHazardTargetedAssaysScBioactivitySummaryByAssayList by lazy {
        AsyncHazardTargetedAssaysScBioactivitySummaryByAssayList(rawClient, server)
    }

    /** Representative sc sample per (aeid, substance): consensus hitcall at lowest tested conc. */
    @get:JvmName("hazardTargetedAssaysScRepresentativeSample")
    val hazardTargetedAssaysScRepresentativeSample:
        AsyncHazardTargetedAssaysScRepresentativeSample by lazy {
        AsyncHazardTargetedAssaysScRepresentativeSample(rawClient, server)
    }

    /**
     * Executive summary of hazard model data availability and result classification across
     * bioactivity-based and structure-based models for a chemical
     */
    @get:JvmName("hazardModelsExecutiveSummary")
    val hazardModelsExecutiveSummary: AsyncHazardModelsExecutiveSummary by lazy {
        AsyncHazardModelsExecutiveSummary(rawClient, server)
    }

    /**
     * Read access to UI help content configuration used by the Navigator frontend for tooltips and
     * panel help text.
     */
    @get:JvmName("helpContent")
    val helpContent: AsyncHelpContent by lazy { AsyncHelpContent(rawClient, server) }

    /**
     * Toxicokinetic parameters predicted using HTTK models, including chemical half-life and total
     * clearance.
     */
    @get:JvmName("httk") val httk: AsyncHttk by lazy { AsyncHttk(rawClient, server) }

    /** Read-only identifier type list operation */
    @get:JvmName("identifierTypes")
    val identifierTypes: AsyncIdentifierTypes by lazy { AsyncIdentifierTypes(rawClient, server) }

    /**
     * In vitro measurements of toxicokinetic properties, including chemical-specific intrinsic
     * hepatic clearance (Clint) and fraction unbound in plasma (fup), measured in vitro or
     * predicted with a QSPR model.
     */
    @get:JvmName("invitrotk")
    val invitrotk: AsyncInvitrotk by lazy { AsyncInvitrotk(rawClient, server) }

    /**
     * In vivo experimental measurements of toxicokinetic properties, mostly from animal studies,
     * with human data used by default when available.
     */
    @get:JvmName("invivo") val invivo: AsyncInvivo by lazy { AsyncInvivo(rawClient, server) }

    /**
     * IVIVE factors predicted with HTTK, typically steady-state plasma concentration (Css) as a
     * function of unit exposure, used to convert in vitro bioactive concentrations into
     * administered equivalent doses.
     */
    @get:JvmName("ivive") val ivive: AsyncIvive by lazy { AsyncIvive(rawClient, server) }

    /**
     * Read access to UI link specifications used by the Navigator frontend for building dynamic
     * links.
     */
    @get:JvmName("linkSpecs")
    val linkSpecs: AsyncLinkSpecs by lazy { AsyncLinkSpecs(rawClient, server) }

    /** Predicted chemical emission data by compartment and activity */
    @get:JvmName("predictedEmission")
    val predictedEmission: AsyncPredictedEmission by lazy {
        AsyncPredictedEmission(rawClient, server)
    }

    /** Chemical production and use volume data with min/central/max ranges */
    @get:JvmName("productionUse")
    val productionUse: AsyncProductionUse by lazy { AsyncProductionUse(rawClient, server) }

    /** Read-only access to QC level reference data. */
    @get:JvmName("qcLevels")
    val qcLevels: AsyncQcLevels by lazy { AsyncQcLevels(rawClient, server) }

    /** Toxicokinetics (TK) executive summary data availability across multiple tables */
    @get:JvmName("tk") val tk: AsyncTk by lazy { AsyncTk(rawClient, server) }

    fun sync(): ChemicalInsightsApIsCiApiClient = client
}
