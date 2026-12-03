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

/** Composition of consumer products in CiExpo-Use */
@Serializable(with = ProductCompositionResponse.Serializer::class)
@KeepGeneratedSerializer
class ProductCompositionResponse
private constructor(
    /** Table primary key */
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    /** Chemical Insights Registry of Chemicals Identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    /** Product name as reported in source document */
    @SerialName("productName") @get:JvmName("productName") val productName: String? = null,
    /** Cleaned minimum weight fraction of chemical in product, where available */
    @SerialName("cleanMinWf") @get:JvmName("cleanMinWf") val cleanMinWf: Double? = null,
    /** Cleaned central weight fraction of chemical in product, where available */
    @SerialName("cleanCentralWf") @get:JvmName("cleanCentralWf") val cleanCentralWf: Double? = null,
    /** Cleaned maximum weight fraction of chemical in product, where available */
    @SerialName("cleanMaxWf") @get:JvmName("cleanMaxWf") val cleanMaxWf: Double? = null,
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
    /** Universal Product Code associated with product, where available */
    @SerialName("upc") @get:JvmName("upc") val upc: String? = null,
    /** Detailed description of product use category */
    @SerialName("pucDescription") @get:JvmName("pucDescription") val pucDescription: String? = null,
    /** Product component */
    @SerialName("component") @get:JvmName("component") val component: String? = null,
    /** Chemical function category, either OECD harmonized category or custom harmonized category */
    @SerialName("functionCategory")
    @get:JvmName("functionCategory")
    val functionCategory: String? = null,
    /** Detailed description of functional use category */
    @SerialName("functionCategoryDescription")
    @get:JvmName("functionCategoryDescription")
    val functionCategoryDescription: String? = null,
    /** Date exported from database */
    @SerialName("exportDate")
    @get:JvmName("exportDate")
    val exportDate: @Contextual OffsetDateTime? = null,
    /** Database version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String? = null,
    /** Short combined product use category name */
    @SerialName("combinedCategory")
    @get:JvmName("combinedCategory")
    val combinedCategory: String? = null,
    /** Product use category classification method */
    @SerialName("pucClassificationMethod")
    @get:JvmName("pucClassificationMethod")
    val pucClassificationMethod: String? = null,
    /** Short name for product use category */
    @SerialName("pucShort") @get:JvmName("pucShort") val pucShort: String? = null,
    /** Combined name for product use category */
    @SerialName("pucCombined") @get:JvmName("pucCombined") val pucCombined: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: Long?): FinalStage

        fun cichemId(cichemId: String?): FinalStage

        fun productName(productName: String?): FinalStage

        fun cleanMinWf(cleanMinWf: Double?): FinalStage

        fun cleanCentralWf(cleanCentralWf: Double?): FinalStage

        fun cleanMaxWf(cleanMaxWf: Double?): FinalStage

        fun pucKind(pucKind: String?): FinalStage

        fun generalCategory(generalCategory: String?): FinalStage

        fun productFamily(productFamily: String?): FinalStage

        fun productType(productType: String?): FinalStage

        fun upc(upc: String?): FinalStage

        fun pucDescription(pucDescription: String?): FinalStage

        fun component(component: String?): FinalStage

        fun functionCategory(functionCategory: String?): FinalStage

        fun functionCategoryDescription(functionCategoryDescription: String?): FinalStage

        fun exportDate(exportDate: OffsetDateTime?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun combinedCategory(combinedCategory: String?): FinalStage

        fun pucClassificationMethod(pucClassificationMethod: String?): FinalStage

        fun pucShort(pucShort: String?): FinalStage

        fun pucCombined(pucCombined: String?): FinalStage

        fun build(): ProductCompositionResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var productName: String? = null
        private var cleanMinWf: Double? = null
        private var cleanCentralWf: Double? = null
        private var cleanMaxWf: Double? = null
        private var pucKind: String? = null
        private var generalCategory: String? = null
        private var productFamily: String? = null
        private var productType: String? = null
        private var upc: String? = null
        private var pucDescription: String? = null
        private var component: String? = null
        private var functionCategory: String? = null
        private var functionCategoryDescription: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null
        private var combinedCategory: String? = null
        private var pucClassificationMethod: String? = null
        private var pucShort: String? = null
        private var pucCombined: String? = null

        constructor()

        constructor(from: ProductCompositionResponse) {
            id = from.id
            cichemId = from.cichemId
            productName = from.productName
            cleanMinWf = from.cleanMinWf
            cleanCentralWf = from.cleanCentralWf
            cleanMaxWf = from.cleanMaxWf
            pucKind = from.pucKind
            generalCategory = from.generalCategory
            productFamily = from.productFamily
            productType = from.productType
            upc = from.upc
            pucDescription = from.pucDescription
            component = from.component
            functionCategory = from.functionCategory
            functionCategoryDescription = from.functionCategoryDescription
            exportDate = from.exportDate
            dataVersion = from.dataVersion
            combinedCategory = from.combinedCategory
            pucClassificationMethod = from.pucClassificationMethod
            pucShort = from.pucShort
            pucCombined = from.pucCombined
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String?): Builder = apply { this.cichemId = cichemId }

        override fun productName(productName: String?): Builder = apply {
            this.productName = productName
        }

        override fun cleanMinWf(cleanMinWf: Double?): Builder = apply {
            this.cleanMinWf = cleanMinWf
        }

        override fun cleanCentralWf(cleanCentralWf: Double?): Builder = apply {
            this.cleanCentralWf = cleanCentralWf
        }

        override fun cleanMaxWf(cleanMaxWf: Double?): Builder = apply {
            this.cleanMaxWf = cleanMaxWf
        }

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

        override fun upc(upc: String?): Builder = apply { this.upc = upc }

        override fun pucDescription(pucDescription: String?): Builder = apply {
            this.pucDescription = pucDescription
        }

        override fun component(component: String?): Builder = apply { this.component = component }

        override fun functionCategory(functionCategory: String?): Builder = apply {
            this.functionCategory = functionCategory
        }

        override fun functionCategoryDescription(functionCategoryDescription: String?): Builder =
            apply {
                this.functionCategoryDescription = functionCategoryDescription
            }

        override fun exportDate(exportDate: OffsetDateTime?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun combinedCategory(combinedCategory: String?): Builder = apply {
            this.combinedCategory = combinedCategory
        }

        override fun pucClassificationMethod(pucClassificationMethod: String?): Builder = apply {
            this.pucClassificationMethod = pucClassificationMethod
        }

        override fun pucShort(pucShort: String?): Builder = apply { this.pucShort = pucShort }

        override fun pucCombined(pucCombined: String?): Builder = apply {
            this.pucCombined = pucCombined
        }

        override fun build(): ProductCompositionResponse =
            ProductCompositionResponse(
                id = id,
                cichemId = cichemId,
                productName = productName,
                cleanMinWf = cleanMinWf,
                cleanCentralWf = cleanCentralWf,
                cleanMaxWf = cleanMaxWf,
                pucKind = pucKind,
                generalCategory = generalCategory,
                productFamily = productFamily,
                productType = productType,
                upc = upc,
                pucDescription = pucDescription,
                component = component,
                functionCategory = functionCategory,
                functionCategoryDescription = functionCategoryDescription,
                exportDate = exportDate,
                dataVersion = dataVersion,
                combinedCategory = combinedCategory,
                pucClassificationMethod = pucClassificationMethod,
                pucShort = pucShort,
                pucCombined = pucCombined,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ProductCompositionResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                productName == other.productName &&
                cleanMinWf == other.cleanMinWf &&
                cleanCentralWf == other.cleanCentralWf &&
                cleanMaxWf == other.cleanMaxWf &&
                pucKind == other.pucKind &&
                generalCategory == other.generalCategory &&
                productFamily == other.productFamily &&
                productType == other.productType &&
                upc == other.upc &&
                pucDescription == other.pucDescription &&
                component == other.component &&
                functionCategory == other.functionCategory &&
                functionCategoryDescription == other.functionCategoryDescription &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion &&
                combinedCategory == other.combinedCategory &&
                pucClassificationMethod == other.pucClassificationMethod &&
                pucShort == other.pucShort &&
                pucCombined == other.pucCombined)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            productName,
            cleanMinWf,
            cleanCentralWf,
            cleanMaxWf,
            pucKind,
            generalCategory,
            productFamily,
            productType,
            upc,
            pucDescription,
            component,
            functionCategory,
            functionCategoryDescription,
            exportDate,
            dataVersion,
            combinedCategory,
            pucClassificationMethod,
            pucShort,
            pucCombined,
        )

    override fun toString(): String =
        "ProductCompositionResponse{id=$id, cichemId=$cichemId, productName=$productName, cleanMinWf=$cleanMinWf, cleanCentralWf=$cleanCentralWf, cleanMaxWf=$cleanMaxWf, pucKind=$pucKind, generalCategory=$generalCategory, productFamily=$productFamily, productType=$productType, upc=$upc, pucDescription=$pucDescription, component=$component, functionCategory=$functionCategory, functionCategoryDescription=$functionCategoryDescription, exportDate=$exportDate, dataVersion=$dataVersion, combinedCategory=$combinedCategory, pucClassificationMethod=$pucClassificationMethod, pucShort=$pucShort, pucCombined=$pucCombined}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ProductCompositionResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
