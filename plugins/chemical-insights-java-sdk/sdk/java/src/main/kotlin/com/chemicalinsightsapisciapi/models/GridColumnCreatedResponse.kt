package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Confirmation of a newly created grid column. */
@Serializable(with = GridColumnCreatedResponse.Serializer::class)
@KeepGeneratedSerializer
class GridColumnCreatedResponse
private constructor(
    /** Primary key of the created column. */
    @SerialName("gridColumnId") @get:JvmName("gridColumnId") val gridColumnId: Long? = null,
    /** Field name from the dataset mapped to this column. */
    @SerialName("fieldName") @get:JvmName("fieldName") val fieldName: String? = null,
    /** Display label shown in the grid column header. */
    @SerialName("headerName") @get:JvmName("headerName") val headerName: String? = null,
    /** Order in which the column appears in the grid. */
    @SerialName("displayOrder") @get:JvmName("displayOrder") val displayOrder: Int? = null,
    /** Indicates whether the column definition is active. */
    @SerialName("isActive") @get:JvmName("isActive") val isActive: Boolean? = null,
) : JsonSerializable {

    interface FinalStage {
        fun gridColumnId(gridColumnId: Long?): FinalStage

        fun fieldName(fieldName: String?): FinalStage

        fun headerName(headerName: String?): FinalStage

        fun displayOrder(displayOrder: Int?): FinalStage

        fun isActive(isActive: Boolean?): FinalStage

        fun build(): GridColumnCreatedResponse
    }

    private class Builder : FinalStage {
        private var gridColumnId: Long? = null
        private var fieldName: String? = null
        private var headerName: String? = null
        private var displayOrder: Int? = null
        private var isActive: Boolean? = null

        constructor()

        constructor(from: GridColumnCreatedResponse) {
            gridColumnId = from.gridColumnId
            fieldName = from.fieldName
            headerName = from.headerName
            displayOrder = from.displayOrder
            isActive = from.isActive
        }

        override fun gridColumnId(gridColumnId: Long?): Builder = apply {
            this.gridColumnId = gridColumnId
        }

        override fun fieldName(fieldName: String?): Builder = apply { this.fieldName = fieldName }

        override fun headerName(headerName: String?): Builder = apply {
            this.headerName = headerName
        }

        override fun displayOrder(displayOrder: Int?): Builder = apply {
            this.displayOrder = displayOrder
        }

        override fun isActive(isActive: Boolean?): Builder = apply { this.isActive = isActive }

        override fun build(): GridColumnCreatedResponse =
            GridColumnCreatedResponse(
                gridColumnId = gridColumnId,
                fieldName = fieldName,
                headerName = headerName,
                displayOrder = displayOrder,
                isActive = isActive,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GridColumnCreatedResponse &&
                gridColumnId == other.gridColumnId &&
                fieldName == other.fieldName &&
                headerName == other.headerName &&
                displayOrder == other.displayOrder &&
                isActive == other.isActive)

    override fun hashCode(): Int =
        Objects.hash(gridColumnId, fieldName, headerName, displayOrder, isActive)

    override fun toString(): String =
        "GridColumnCreatedResponse{gridColumnId=$gridColumnId, fieldName=$fieldName, headerName=$headerName, displayOrder=$displayOrder, isActive=$isActive}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<GridColumnCreatedResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
