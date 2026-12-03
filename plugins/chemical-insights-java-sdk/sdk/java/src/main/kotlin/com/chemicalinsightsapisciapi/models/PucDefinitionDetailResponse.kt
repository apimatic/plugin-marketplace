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

@Serializable(with = PucDefinitionDetailResponse.Serializer::class)
@KeepGeneratedSerializer
class PucDefinitionDetailResponse
private constructor(
    /** Table primary key */
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    /** Product use category kind (e.g., formulation, article, occupation) */
    @SerialName("pucKind") @get:JvmName("pucKind") val pucKind: String? = null,
    /** Product use category general category */
    @SerialName("generalCategory")
    @get:JvmName("generalCategory")
    val generalCategory: String? = null,
    /** Product Use category product family */
    @SerialName("productFamily") @get:JvmName("productFamily") val productFamily: String? = null,
    /** Product use category product type */
    @SerialName("productType") @get:JvmName("productType") val productType: String? = null,
    /** Product Use Category definition */
    @SerialName("pucDefinition") @get:JvmName("pucDefinition") val pucDefinition: String? = null,
    /** Short name for product use category */
    @SerialName("pucShort") @get:JvmName("pucShort") val pucShort: String? = null,
    /** Combined name for product use category */
    @SerialName("pucCombined") @get:JvmName("pucCombined") val pucCombined: String? = null,
    /** Date exported from database */
    @SerialName("exportDate")
    @get:JvmName("exportDate")
    val exportDate: @Contextual OffsetDateTime? = null,
    /** Database version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: Long?): FinalStage

        fun pucKind(pucKind: String?): FinalStage

        fun generalCategory(generalCategory: String?): FinalStage

        fun productFamily(productFamily: String?): FinalStage

        fun productType(productType: String?): FinalStage

        fun pucDefinition(pucDefinition: String?): FinalStage

        fun pucShort(pucShort: String?): FinalStage

        fun pucCombined(pucCombined: String?): FinalStage

        fun exportDate(exportDate: OffsetDateTime?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun build(): PucDefinitionDetailResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var pucKind: String? = null
        private var generalCategory: String? = null
        private var productFamily: String? = null
        private var productType: String? = null
        private var pucDefinition: String? = null
        private var pucShort: String? = null
        private var pucCombined: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: PucDefinitionDetailResponse) {
            id = from.id
            pucKind = from.pucKind
            generalCategory = from.generalCategory
            productFamily = from.productFamily
            productType = from.productType
            pucDefinition = from.pucDefinition
            pucShort = from.pucShort
            pucCombined = from.pucCombined
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun pucKind(pucKind: String?): Builder = apply { this.pucKind = pucKind }

        override fun generalCategory(generalCategory: String?): Builder = apply {
            this.generalCategory = generalCategory
        }

        override fun productFamily(productFamily: String?): Builder = apply {
            this.productFamily = productFamily
        }

        override fun productType(productType: String?): Builder = apply {
            this.productType = productType
        }

        override fun pucDefinition(pucDefinition: String?): Builder = apply {
            this.pucDefinition = pucDefinition
        }

        override fun pucShort(pucShort: String?): Builder = apply { this.pucShort = pucShort }

        override fun pucCombined(pucCombined: String?): Builder = apply {
            this.pucCombined = pucCombined
        }

        override fun exportDate(exportDate: OffsetDateTime?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): PucDefinitionDetailResponse =
            PucDefinitionDetailResponse(
                id = id,
                pucKind = pucKind,
                generalCategory = generalCategory,
                productFamily = productFamily,
                productType = productType,
                pucDefinition = pucDefinition,
                pucShort = pucShort,
                pucCombined = pucCombined,
                exportDate = exportDate,
                dataVersion = dataVersion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PucDefinitionDetailResponse &&
                id == other.id &&
                pucKind == other.pucKind &&
                generalCategory == other.generalCategory &&
                productFamily == other.productFamily &&
                productType == other.productType &&
                pucDefinition == other.pucDefinition &&
                pucShort == other.pucShort &&
                pucCombined == other.pucCombined &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            pucKind,
            generalCategory,
            productFamily,
            productType,
            pucDefinition,
            pucShort,
            pucCombined,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "PucDefinitionDetailResponse{id=$id, pucKind=$pucKind, generalCategory=$generalCategory, productFamily=$productFamily, productType=$productType, pucDefinition=$pucDefinition, pucShort=$pucShort, pucCombined=$pucCombined, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PucDefinitionDetailResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
