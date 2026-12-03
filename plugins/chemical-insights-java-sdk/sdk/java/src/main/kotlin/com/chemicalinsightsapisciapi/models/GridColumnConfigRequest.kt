package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Request body for creating a new column definition for a UI grid. */
@Serializable(with = GridColumnConfigRequest.Serializer::class)
@KeepGeneratedSerializer
class GridColumnConfigRequest
private constructor(
    /** Field name from the dataset mapped to this column. Must be unique within the grid. */
    @SerialName("fieldName") @get:JvmName("fieldName") val fieldName: String? = null,
    /** Display label shown in the grid column header. */
    @SerialName("headerName") @get:JvmName("headerName") val headerName: String? = null,
    /** Order in which the column appears. Must be unique within the grid. */
    @SerialName("displayOrder") @get:JvmName("displayOrder") val displayOrder: Int? = null,
    /**
     * Logical data type: string, text, number, integer, decimal, boolean, date, datetime, enum, or
     * link.
     */
    @SerialName("dataType") @get:JvmName("dataType") val dataType: String? = null,
    /** Indicates whether the column is visible by default. Defaults to true. */
    @SerialName("visibleDefault")
    @get:JvmName("visibleDefault")
    val visibleDefault: Boolean? = null,
    /** Indicates whether sorting is enabled. Defaults to true. */
    @SerialName("sortable") @get:JvmName("sortable") val sortable: Boolean? = null,
    /** Indicates whether column resizing is allowed. Defaults to true. */
    @SerialName("resizable") @get:JvmName("resizable") val resizable: Boolean? = null,
    /** Indicates whether filtering is enabled. Defaults to true. */
    @SerialName("filterable") @get:JvmName("filterable") val filterable: Boolean? = null,
    /** Type of filter to apply: text, number, date, set, boolean, or none. */
    @SerialName("filterType") @get:JvmName("filterType") val filterType: String? = null,
    /** Fixed column width in pixels. If provided, flex must be null and value must be > 0. */
    @SerialName("width") @get:JvmName("width") val width: Int? = null,
    /** Minimum column width in pixels. Must be > 0 when provided. */
    @SerialName("minWidth") @get:JvmName("minWidth") val minWidth: Int? = null,
    /** Maximum column width in pixels. Must be > 0 and >= minWidth when provided. */
    @SerialName("maxWidth") @get:JvmName("maxWidth") val maxWidth: Int? = null,
    /** Flex grow value. Required when width is null. Must be > 0. */
    @SerialName("flex") @get:JvmName("flex") val flex: Int? = null,
    /** Column pin position: left or right. Null means unpinned. */
    @SerialName("pinned") @get:JvmName("pinned") val pinned: String? = null,
    /** Indicates whether cells in this column are editable. Defaults to false. */
    @SerialName("editable") @get:JvmName("editable") val editable: Boolean? = null,
    /** Indicates whether cell text should wrap. Defaults to false. */
    @SerialName("wrapText") @get:JvmName("wrapText") val wrapText: Boolean? = null,
    /** Indicates whether row height auto-adjusts based on content. Defaults to false. */
    @SerialName("autoHeight") @get:JvmName("autoHeight") val autoHeight: Boolean? = null,
    /** Indicates whether this column participates in row grouping. Defaults to false. */
    @SerialName("rowGroup") @get:JvmName("rowGroup") val rowGroup: Boolean? = null,
    /**
     * Zero-based grouping order. Required when rowGroup is true. Must be null when rowGroup is
     * false.
     */
    @SerialName("rowGroupIndex") @get:JvmName("rowGroupIndex") val rowGroupIndex: Int? = null,
    /** Default sort direction: asc or desc. Null means no default sort. */
    @SerialName("sortDefaultDirection")
    @get:JvmName("sortDefaultDirection")
    val sortDefaultDirection: String? = null,
    /** Priority of default sorting when multiple columns are sorted. Must be >= 0 when provided. */
    @SerialName("sortDefaultOrder")
    @get:JvmName("sortDefaultOrder")
    val sortDefaultOrder: Int? = null,
    /** Field used for tooltip content. */
    @SerialName("tooltipField") @get:JvmName("tooltipField") val tooltipField: String? = null,
    /** Tooltip text displayed on the column header. */
    @SerialName("headerTooltip") @get:JvmName("headerTooltip") val headerTooltip: String? = null,
    /** Label used when exporting this column. */
    @SerialName("exportLabel") @get:JvmName("exportLabel") val exportLabel: String? = null,
    /** Indicates whether the column definition is active. Defaults to true. */
    @SerialName("isActive") @get:JvmName("isActive") val isActive: Boolean? = null,
) : JsonSerializable {

    interface FinalStage {
        fun fieldName(fieldName: String?): FinalStage

        fun headerName(headerName: String?): FinalStage

        fun displayOrder(displayOrder: Int?): FinalStage

        fun dataType(dataType: String?): FinalStage

        fun visibleDefault(visibleDefault: Boolean?): FinalStage

        fun sortable(sortable: Boolean?): FinalStage

        fun resizable(resizable: Boolean?): FinalStage

        fun filterable(filterable: Boolean?): FinalStage

        fun filterType(filterType: String?): FinalStage

        fun width(width: Int?): FinalStage

        fun minWidth(minWidth: Int?): FinalStage

        fun maxWidth(maxWidth: Int?): FinalStage

        fun flex(flex: Int?): FinalStage

        fun pinned(pinned: String?): FinalStage

        fun editable(editable: Boolean?): FinalStage

        fun wrapText(wrapText: Boolean?): FinalStage

        fun autoHeight(autoHeight: Boolean?): FinalStage

        fun rowGroup(rowGroup: Boolean?): FinalStage

        fun rowGroupIndex(rowGroupIndex: Int?): FinalStage

        fun sortDefaultDirection(sortDefaultDirection: String?): FinalStage

        fun sortDefaultOrder(sortDefaultOrder: Int?): FinalStage

        fun tooltipField(tooltipField: String?): FinalStage

        fun headerTooltip(headerTooltip: String?): FinalStage

        fun exportLabel(exportLabel: String?): FinalStage

        fun isActive(isActive: Boolean?): FinalStage

        fun build(): GridColumnConfigRequest
    }

    private class Builder : FinalStage {
        private var fieldName: String? = null
        private var headerName: String? = null
        private var displayOrder: Int? = null
        private var dataType: String? = null
        private var visibleDefault: Boolean? = null
        private var sortable: Boolean? = null
        private var resizable: Boolean? = null
        private var filterable: Boolean? = null
        private var filterType: String? = null
        private var width: Int? = null
        private var minWidth: Int? = null
        private var maxWidth: Int? = null
        private var flex: Int? = null
        private var pinned: String? = null
        private var editable: Boolean? = null
        private var wrapText: Boolean? = null
        private var autoHeight: Boolean? = null
        private var rowGroup: Boolean? = null
        private var rowGroupIndex: Int? = null
        private var sortDefaultDirection: String? = null
        private var sortDefaultOrder: Int? = null
        private var tooltipField: String? = null
        private var headerTooltip: String? = null
        private var exportLabel: String? = null
        private var isActive: Boolean? = null

        constructor()

        constructor(from: GridColumnConfigRequest) {
            fieldName = from.fieldName
            headerName = from.headerName
            displayOrder = from.displayOrder
            dataType = from.dataType
            visibleDefault = from.visibleDefault
            sortable = from.sortable
            resizable = from.resizable
            filterable = from.filterable
            filterType = from.filterType
            width = from.width
            minWidth = from.minWidth
            maxWidth = from.maxWidth
            flex = from.flex
            pinned = from.pinned
            editable = from.editable
            wrapText = from.wrapText
            autoHeight = from.autoHeight
            rowGroup = from.rowGroup
            rowGroupIndex = from.rowGroupIndex
            sortDefaultDirection = from.sortDefaultDirection
            sortDefaultOrder = from.sortDefaultOrder
            tooltipField = from.tooltipField
            headerTooltip = from.headerTooltip
            exportLabel = from.exportLabel
            isActive = from.isActive
        }

        override fun fieldName(fieldName: String?): Builder = apply { this.fieldName = fieldName }

        override fun headerName(headerName: String?): Builder = apply {
            this.headerName = headerName
        }

        override fun displayOrder(displayOrder: Int?): Builder = apply {
            this.displayOrder = displayOrder
        }

        override fun dataType(dataType: String?): Builder = apply { this.dataType = dataType }

        override fun visibleDefault(visibleDefault: Boolean?): Builder = apply {
            this.visibleDefault = visibleDefault
        }

        override fun sortable(sortable: Boolean?): Builder = apply { this.sortable = sortable }

        override fun resizable(resizable: Boolean?): Builder = apply { this.resizable = resizable }

        override fun filterable(filterable: Boolean?): Builder = apply {
            this.filterable = filterable
        }

        override fun filterType(filterType: String?): Builder = apply {
            this.filterType = filterType
        }

        override fun width(width: Int?): Builder = apply { this.width = width }

        override fun minWidth(minWidth: Int?): Builder = apply { this.minWidth = minWidth }

        override fun maxWidth(maxWidth: Int?): Builder = apply { this.maxWidth = maxWidth }

        override fun flex(flex: Int?): Builder = apply { this.flex = flex }

        override fun pinned(pinned: String?): Builder = apply { this.pinned = pinned }

        override fun editable(editable: Boolean?): Builder = apply { this.editable = editable }

        override fun wrapText(wrapText: Boolean?): Builder = apply { this.wrapText = wrapText }

        override fun autoHeight(autoHeight: Boolean?): Builder = apply {
            this.autoHeight = autoHeight
        }

        override fun rowGroup(rowGroup: Boolean?): Builder = apply { this.rowGroup = rowGroup }

        override fun rowGroupIndex(rowGroupIndex: Int?): Builder = apply {
            this.rowGroupIndex = rowGroupIndex
        }

        override fun sortDefaultDirection(sortDefaultDirection: String?): Builder = apply {
            this.sortDefaultDirection = sortDefaultDirection
        }

        override fun sortDefaultOrder(sortDefaultOrder: Int?): Builder = apply {
            this.sortDefaultOrder = sortDefaultOrder
        }

        override fun tooltipField(tooltipField: String?): Builder = apply {
            this.tooltipField = tooltipField
        }

        override fun headerTooltip(headerTooltip: String?): Builder = apply {
            this.headerTooltip = headerTooltip
        }

        override fun exportLabel(exportLabel: String?): Builder = apply {
            this.exportLabel = exportLabel
        }

        override fun isActive(isActive: Boolean?): Builder = apply { this.isActive = isActive }

        override fun build(): GridColumnConfigRequest =
            GridColumnConfigRequest(
                fieldName = fieldName,
                headerName = headerName,
                displayOrder = displayOrder,
                dataType = dataType,
                visibleDefault = visibleDefault,
                sortable = sortable,
                resizable = resizable,
                filterable = filterable,
                filterType = filterType,
                width = width,
                minWidth = minWidth,
                maxWidth = maxWidth,
                flex = flex,
                pinned = pinned,
                editable = editable,
                wrapText = wrapText,
                autoHeight = autoHeight,
                rowGroup = rowGroup,
                rowGroupIndex = rowGroupIndex,
                sortDefaultDirection = sortDefaultDirection,
                sortDefaultOrder = sortDefaultOrder,
                tooltipField = tooltipField,
                headerTooltip = headerTooltip,
                exportLabel = exportLabel,
                isActive = isActive,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GridColumnConfigRequest &&
                fieldName == other.fieldName &&
                headerName == other.headerName &&
                displayOrder == other.displayOrder &&
                dataType == other.dataType &&
                visibleDefault == other.visibleDefault &&
                sortable == other.sortable &&
                resizable == other.resizable &&
                filterable == other.filterable &&
                filterType == other.filterType &&
                width == other.width &&
                minWidth == other.minWidth &&
                maxWidth == other.maxWidth &&
                flex == other.flex &&
                pinned == other.pinned &&
                editable == other.editable &&
                wrapText == other.wrapText &&
                autoHeight == other.autoHeight &&
                rowGroup == other.rowGroup &&
                rowGroupIndex == other.rowGroupIndex &&
                sortDefaultDirection == other.sortDefaultDirection &&
                sortDefaultOrder == other.sortDefaultOrder &&
                tooltipField == other.tooltipField &&
                headerTooltip == other.headerTooltip &&
                exportLabel == other.exportLabel &&
                isActive == other.isActive)

    override fun hashCode(): Int =
        Objects.hash(
            fieldName,
            headerName,
            displayOrder,
            dataType,
            visibleDefault,
            sortable,
            resizable,
            filterable,
            filterType,
            width,
            minWidth,
            maxWidth,
            flex,
            pinned,
            editable,
            wrapText,
            autoHeight,
            rowGroup,
            rowGroupIndex,
            sortDefaultDirection,
            sortDefaultOrder,
            tooltipField,
            headerTooltip,
            exportLabel,
            isActive,
        )

    override fun toString(): String =
        "GridColumnConfigRequest{fieldName=$fieldName, headerName=$headerName, displayOrder=$displayOrder, dataType=$dataType, visibleDefault=$visibleDefault, sortable=$sortable, resizable=$resizable, filterable=$filterable, filterType=$filterType, width=$width, minWidth=$minWidth, maxWidth=$maxWidth, flex=$flex, pinned=$pinned, editable=$editable, wrapText=$wrapText, autoHeight=$autoHeight, rowGroup=$rowGroup, rowGroupIndex=$rowGroupIndex, sortDefaultDirection=$sortDefaultDirection, sortDefaultOrder=$sortDefaultOrder, tooltipField=$tooltipField, headerTooltip=$headerTooltip, exportLabel=$exportLabel, isActive=$isActive}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<GridColumnConfigRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
