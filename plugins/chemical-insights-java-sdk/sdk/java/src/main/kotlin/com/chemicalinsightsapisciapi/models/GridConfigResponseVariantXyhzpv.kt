package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Nested detail grid configuration when detailGridKey is set. Null for standard grids. Loaded one
 * level deep only.
 */
@Serializable(with = GridConfigResponseVariantXyhzpv.Serializer::class)
@KeepGeneratedSerializer
class GridConfigResponseVariantXyhzpv
private constructor(
    /** Primary key for the grid. */
    @SerialName("gridId") @get:JvmName("gridId") val gridId: Long? = null,
    /** Unique logical identifier for the grid used by frontend and APIs. */
    @SerialName("gridKey") @get:JvmName("gridKey") val gridKey: String? = null,
    /** Human-readable name of the grid. */
    @SerialName("gridName") @get:JvmName("gridName") val gridName: String? = null,
    /** Optional description of the grid purpose. */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /** Reference key identifying the data source or dataset contract. */
    @SerialName("datasetKey") @get:JvmName("datasetKey") val datasetKey: String? = null,
    /** Version number of the grid definition. */
    @SerialName("versionNo") @get:JvmName("versionNo") val versionNo: Int? = null,
    /** Lifecycle status of the grid definition: DRAFT, PUBLISHED, or RETIRED. */
    @SerialName("status") @get:JvmName("status") val status: String? = null,
    /** Indicates whether the grid definition is active. */
    @SerialName("isActive") @get:JvmName("isActive") val isActive: Boolean? = null,
    /** Indicates whether pagination is enabled. */
    @SerialName("paginationEnabled")
    @get:JvmName("paginationEnabled")
    val paginationEnabled: Boolean? = null,
    /** Default number of rows per page. */
    @SerialName("pageSizeDefault") @get:JvmName("pageSizeDefault") val pageSizeDefault: Int? = null,
    /** Maximum allowed number of rows per page. */
    @SerialName("pageSizeMax") @get:JvmName("pageSizeMax") val pageSizeMax: Int? = null,
    /** Row selection behavior (single, multiple, none). */
    @SerialName("rowSelectionMode")
    @get:JvmName("rowSelectionMode")
    val rowSelectionMode: String? = null,
    /** Indicates if default sorting is applied. */
    @SerialName("defaultSortEnabled")
    @get:JvmName("defaultSortEnabled")
    val defaultSortEnabled: Boolean? = null,
    /** Specifies row grouping display behavior (singleColumn, multipleColumns, groupRows). */
    @SerialName("groupDisplayType")
    @get:JvmName("groupDisplayType")
    val groupDisplayType: String? = null,
    /**
     * Optional grid_key of the detail grid used in a master-detail layout. Null for standard grids.
     */
    @SerialName("detailGridKey") @get:JvmName("detailGridKey") val detailGridKey: String? = null,
    /**
     * Nested detail grid configuration when detailGridKey is set. Null for standard grids. Loaded
     * one level deep only.
     */
    @SerialName("detailGrid")
    @get:JvmName("detailGrid")
    val detailGrid: GridConfigResponseVariantXyhzpv? = null,
    @SerialName("columns")
    @get:JvmName("columns")
    val columns: List<GridColumnConfigResponse>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun gridId(gridId: Long?): FinalStage

        fun gridKey(gridKey: String?): FinalStage

        fun gridName(gridName: String?): FinalStage

        fun description(description: String?): FinalStage

        fun datasetKey(datasetKey: String?): FinalStage

        fun versionNo(versionNo: Int?): FinalStage

        fun status(status: String?): FinalStage

        fun isActive(isActive: Boolean?): FinalStage

        fun paginationEnabled(paginationEnabled: Boolean?): FinalStage

        fun pageSizeDefault(pageSizeDefault: Int?): FinalStage

        fun pageSizeMax(pageSizeMax: Int?): FinalStage

        fun rowSelectionMode(rowSelectionMode: String?): FinalStage

        fun defaultSortEnabled(defaultSortEnabled: Boolean?): FinalStage

        fun groupDisplayType(groupDisplayType: String?): FinalStage

        fun detailGridKey(detailGridKey: String?): FinalStage

        fun detailGrid(detailGrid: GridConfigResponseVariantXyhzpv?): FinalStage

        fun columns(columns: List<GridColumnConfigResponse>?): FinalStage

        fun build(): GridConfigResponseVariantXyhzpv
    }

    private class Builder : FinalStage {
        private var gridId: Long? = null
        private var gridKey: String? = null
        private var gridName: String? = null
        private var description: String? = null
        private var datasetKey: String? = null
        private var versionNo: Int? = null
        private var status: String? = null
        private var isActive: Boolean? = null
        private var paginationEnabled: Boolean? = null
        private var pageSizeDefault: Int? = null
        private var pageSizeMax: Int? = null
        private var rowSelectionMode: String? = null
        private var defaultSortEnabled: Boolean? = null
        private var groupDisplayType: String? = null
        private var detailGridKey: String? = null
        private var detailGrid: GridConfigResponseVariantXyhzpv? = null
        private var columns: List<GridColumnConfigResponse>? = null

        constructor()

        constructor(from: GridConfigResponseVariantXyhzpv) {
            gridId = from.gridId
            gridKey = from.gridKey
            gridName = from.gridName
            description = from.description
            datasetKey = from.datasetKey
            versionNo = from.versionNo
            status = from.status
            isActive = from.isActive
            paginationEnabled = from.paginationEnabled
            pageSizeDefault = from.pageSizeDefault
            pageSizeMax = from.pageSizeMax
            rowSelectionMode = from.rowSelectionMode
            defaultSortEnabled = from.defaultSortEnabled
            groupDisplayType = from.groupDisplayType
            detailGridKey = from.detailGridKey
            detailGrid = from.detailGrid
            columns = from.columns
        }

        override fun gridId(gridId: Long?): Builder = apply { this.gridId = gridId }

        override fun gridKey(gridKey: String?): Builder = apply { this.gridKey = gridKey }

        override fun gridName(gridName: String?): Builder = apply { this.gridName = gridName }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun datasetKey(datasetKey: String?): Builder = apply {
            this.datasetKey = datasetKey
        }

        override fun versionNo(versionNo: Int?): Builder = apply { this.versionNo = versionNo }

        override fun status(status: String?): Builder = apply { this.status = status }

        override fun isActive(isActive: Boolean?): Builder = apply { this.isActive = isActive }

        override fun paginationEnabled(paginationEnabled: Boolean?): Builder = apply {
            this.paginationEnabled = paginationEnabled
        }

        override fun pageSizeDefault(pageSizeDefault: Int?): Builder = apply {
            this.pageSizeDefault = pageSizeDefault
        }

        override fun pageSizeMax(pageSizeMax: Int?): Builder = apply {
            this.pageSizeMax = pageSizeMax
        }

        override fun rowSelectionMode(rowSelectionMode: String?): Builder = apply {
            this.rowSelectionMode = rowSelectionMode
        }

        override fun defaultSortEnabled(defaultSortEnabled: Boolean?): Builder = apply {
            this.defaultSortEnabled = defaultSortEnabled
        }

        override fun groupDisplayType(groupDisplayType: String?): Builder = apply {
            this.groupDisplayType = groupDisplayType
        }

        override fun detailGridKey(detailGridKey: String?): Builder = apply {
            this.detailGridKey = detailGridKey
        }

        override fun detailGrid(detailGrid: GridConfigResponseVariantXyhzpv?): Builder = apply {
            this.detailGrid = detailGrid
        }

        override fun columns(columns: List<GridColumnConfigResponse>?): Builder = apply {
            this.columns = columns
        }

        override fun build(): GridConfigResponseVariantXyhzpv =
            GridConfigResponseVariantXyhzpv(
                gridId = gridId,
                gridKey = gridKey,
                gridName = gridName,
                description = description,
                datasetKey = datasetKey,
                versionNo = versionNo,
                status = status,
                isActive = isActive,
                paginationEnabled = paginationEnabled,
                pageSizeDefault = pageSizeDefault,
                pageSizeMax = pageSizeMax,
                rowSelectionMode = rowSelectionMode,
                defaultSortEnabled = defaultSortEnabled,
                groupDisplayType = groupDisplayType,
                detailGridKey = detailGridKey,
                detailGrid = detailGrid,
                columns = columns?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GridConfigResponseVariantXyhzpv &&
                gridId == other.gridId &&
                gridKey == other.gridKey &&
                gridName == other.gridName &&
                description == other.description &&
                datasetKey == other.datasetKey &&
                versionNo == other.versionNo &&
                status == other.status &&
                isActive == other.isActive &&
                paginationEnabled == other.paginationEnabled &&
                pageSizeDefault == other.pageSizeDefault &&
                pageSizeMax == other.pageSizeMax &&
                rowSelectionMode == other.rowSelectionMode &&
                defaultSortEnabled == other.defaultSortEnabled &&
                groupDisplayType == other.groupDisplayType &&
                detailGridKey == other.detailGridKey &&
                detailGrid == other.detailGrid &&
                columns == other.columns)

    override fun hashCode(): Int =
        Objects.hash(
            gridId,
            gridKey,
            gridName,
            description,
            datasetKey,
            versionNo,
            status,
            isActive,
            paginationEnabled,
            pageSizeDefault,
            pageSizeMax,
            rowSelectionMode,
            defaultSortEnabled,
            groupDisplayType,
            detailGridKey,
            detailGrid,
            columns,
        )

    override fun toString(): String =
        "GridConfigResponseVariantXyhzpv{gridId=$gridId, gridKey=$gridKey, gridName=$gridName, description=$description, datasetKey=$datasetKey, versionNo=$versionNo, status=$status, isActive=$isActive, paginationEnabled=$paginationEnabled, pageSizeDefault=$pageSizeDefault, pageSizeMax=$pageSizeMax, rowSelectionMode=$rowSelectionMode, defaultSortEnabled=$defaultSortEnabled, groupDisplayType=$groupDisplayType, detailGridKey=$detailGridKey, detailGrid=$detailGrid, columns=$columns}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<GridConfigResponseVariantXyhzpv>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
