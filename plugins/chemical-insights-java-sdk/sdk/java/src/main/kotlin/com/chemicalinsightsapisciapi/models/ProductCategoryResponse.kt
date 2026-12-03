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

/** Summary of product category occurrence in CiExpo-Use */
@Serializable(with = ProductCategoryResponse.Serializer::class)
@KeepGeneratedSerializer
class ProductCategoryResponse
private constructor(
    /** Table primary key */
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    /** Chemical Insights Chemical Identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    /** EPA DSSTox Substance Identifier */
    @SerialName("dtxsid") @get:JvmName("dtxsid") val dtxsid: String? = null,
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
    /** Number of products */
    @SerialName("numProducts") @get:JvmName("numProducts") val numProducts: Int? = null,
    /** Number of Products Auto-assigned */
    @SerialName("numProdsAuto") @get:JvmName("numProdsAuto") val numProdsAuto: Int? = null,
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

        fun cichemId(cichemId: String?): FinalStage

        fun dtxsid(dtxsid: String?): FinalStage

        fun pucKind(pucKind: String?): FinalStage

        fun generalCategory(generalCategory: String?): FinalStage

        fun productFamily(productFamily: String?): FinalStage

        fun productType(productType: String?): FinalStage

        fun numProducts(numProducts: Int?): FinalStage

        fun numProdsAuto(numProdsAuto: Int?): FinalStage

        fun pucShort(pucShort: String?): FinalStage

        fun pucCombined(pucCombined: String?): FinalStage

        fun exportDate(exportDate: OffsetDateTime?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun build(): ProductCategoryResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var dtxsid: String? = null
        private var pucKind: String? = null
        private var generalCategory: String? = null
        private var productFamily: String? = null
        private var productType: String? = null
        private var numProducts: Int? = null
        private var numProdsAuto: Int? = null
        private var pucShort: String? = null
        private var pucCombined: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: ProductCategoryResponse) {
            id = from.id
            cichemId = from.cichemId
            dtxsid = from.dtxsid
            pucKind = from.pucKind
            generalCategory = from.generalCategory
            productFamily = from.productFamily
            productType = from.productType
            numProducts = from.numProducts
            numProdsAuto = from.numProdsAuto
            pucShort = from.pucShort
            pucCombined = from.pucCombined
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String?): Builder = apply { this.cichemId = cichemId }

        override fun dtxsid(dtxsid: String?): Builder = apply { this.dtxsid = dtxsid }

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

        override fun numProducts(numProducts: Int?): Builder = apply {
            this.numProducts = numProducts
        }

        override fun numProdsAuto(numProdsAuto: Int?): Builder = apply {
            this.numProdsAuto = numProdsAuto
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

        override fun build(): ProductCategoryResponse =
            ProductCategoryResponse(
                id = id,
                cichemId = cichemId,
                dtxsid = dtxsid,
                pucKind = pucKind,
                generalCategory = generalCategory,
                productFamily = productFamily,
                productType = productType,
                numProducts = numProducts,
                numProdsAuto = numProdsAuto,
                pucShort = pucShort,
                pucCombined = pucCombined,
                exportDate = exportDate,
                dataVersion = dataVersion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ProductCategoryResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                dtxsid == other.dtxsid &&
                pucKind == other.pucKind &&
                generalCategory == other.generalCategory &&
                productFamily == other.productFamily &&
                productType == other.productType &&
                numProducts == other.numProducts &&
                numProdsAuto == other.numProdsAuto &&
                pucShort == other.pucShort &&
                pucCombined == other.pucCombined &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            dtxsid,
            pucKind,
            generalCategory,
            productFamily,
            productType,
            numProducts,
            numProdsAuto,
            pucShort,
            pucCombined,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "ProductCategoryResponse{id=$id, cichemId=$cichemId, dtxsid=$dtxsid, pucKind=$pucKind, generalCategory=$generalCategory, productFamily=$productFamily, productType=$productType, numProducts=$numProducts, numProdsAuto=$numProdsAuto, pucShort=$pucShort, pucCombined=$pucCombined, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ProductCategoryResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
