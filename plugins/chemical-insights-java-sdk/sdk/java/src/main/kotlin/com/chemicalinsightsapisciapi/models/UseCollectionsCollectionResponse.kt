package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Exposure data collection definition (collection projection - grouped unique collections) */
@Serializable(with = UseCollectionsCollectionResponse.Serializer::class)
@KeepGeneratedSerializer
class UseCollectionsCollectionResponse
private constructor(
    /** Collection identifier */
    @SerialName("collectionId") @get:JvmName("collectionId") val collectionId: String? = null,
    /** Collection type */
    @SerialName("collectionType") @get:JvmName("collectionType") val collectionType: String? = null,
    /** Collection title */
    @SerialName("collectionTitle")
    @get:JvmName("collectionTitle")
    val collectionTitle: String? = null,
    /** Collection subtitle */
    @SerialName("collectionSubtitle")
    @get:JvmName("collectionSubtitle")
    val collectionSubtitle: String? = null,
    /** Value of category defining collection in original table */
    @SerialName("originalCategoryValue")
    @get:JvmName("originalCategoryValue")
    val originalCategoryValue: String? = null,
    /** Category defining collection in original table */
    @SerialName("originalCategoryName")
    @get:JvmName("originalCategoryName")
    val originalCategoryName: String? = null,
    /** Table from which category defining collection was derived */
    @SerialName("originalCategoryTable")
    @get:JvmName("originalCategoryTable")
    val originalCategoryTable: String? = null,
    /** Total chemicals in the grouped collection result */
    @SerialName("totalChemicals") @get:JvmName("totalChemicals") val totalChemicals: Long? = null,
) : JsonSerializable {

    interface FinalStage {
        fun collectionId(collectionId: String?): FinalStage

        fun collectionType(collectionType: String?): FinalStage

        fun collectionTitle(collectionTitle: String?): FinalStage

        fun collectionSubtitle(collectionSubtitle: String?): FinalStage

        fun originalCategoryValue(originalCategoryValue: String?): FinalStage

        fun originalCategoryName(originalCategoryName: String?): FinalStage

        fun originalCategoryTable(originalCategoryTable: String?): FinalStage

        fun totalChemicals(totalChemicals: Long?): FinalStage

        fun build(): UseCollectionsCollectionResponse
    }

    private class Builder : FinalStage {
        private var collectionId: String? = null
        private var collectionType: String? = null
        private var collectionTitle: String? = null
        private var collectionSubtitle: String? = null
        private var originalCategoryValue: String? = null
        private var originalCategoryName: String? = null
        private var originalCategoryTable: String? = null
        private var totalChemicals: Long? = null

        constructor()

        constructor(from: UseCollectionsCollectionResponse) {
            collectionId = from.collectionId
            collectionType = from.collectionType
            collectionTitle = from.collectionTitle
            collectionSubtitle = from.collectionSubtitle
            originalCategoryValue = from.originalCategoryValue
            originalCategoryName = from.originalCategoryName
            originalCategoryTable = from.originalCategoryTable
            totalChemicals = from.totalChemicals
        }

        override fun collectionId(collectionId: String?): Builder = apply {
            this.collectionId = collectionId
        }

        override fun collectionType(collectionType: String?): Builder = apply {
            this.collectionType = collectionType
        }

        override fun collectionTitle(collectionTitle: String?): Builder = apply {
            this.collectionTitle = collectionTitle
        }

        override fun collectionSubtitle(collectionSubtitle: String?): Builder = apply {
            this.collectionSubtitle = collectionSubtitle
        }

        override fun originalCategoryValue(originalCategoryValue: String?): Builder = apply {
            this.originalCategoryValue = originalCategoryValue
        }

        override fun originalCategoryName(originalCategoryName: String?): Builder = apply {
            this.originalCategoryName = originalCategoryName
        }

        override fun originalCategoryTable(originalCategoryTable: String?): Builder = apply {
            this.originalCategoryTable = originalCategoryTable
        }

        override fun totalChemicals(totalChemicals: Long?): Builder = apply {
            this.totalChemicals = totalChemicals
        }

        override fun build(): UseCollectionsCollectionResponse =
            UseCollectionsCollectionResponse(
                collectionId = collectionId,
                collectionType = collectionType,
                collectionTitle = collectionTitle,
                collectionSubtitle = collectionSubtitle,
                originalCategoryValue = originalCategoryValue,
                originalCategoryName = originalCategoryName,
                originalCategoryTable = originalCategoryTable,
                totalChemicals = totalChemicals,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is UseCollectionsCollectionResponse &&
                collectionId == other.collectionId &&
                collectionType == other.collectionType &&
                collectionTitle == other.collectionTitle &&
                collectionSubtitle == other.collectionSubtitle &&
                originalCategoryValue == other.originalCategoryValue &&
                originalCategoryName == other.originalCategoryName &&
                originalCategoryTable == other.originalCategoryTable &&
                totalChemicals == other.totalChemicals)

    override fun hashCode(): Int =
        Objects.hash(
            collectionId,
            collectionType,
            collectionTitle,
            collectionSubtitle,
            originalCategoryValue,
            originalCategoryName,
            originalCategoryTable,
            totalChemicals,
        )

    override fun toString(): String =
        "UseCollectionsCollectionResponse{collectionId=$collectionId, collectionType=$collectionType, collectionTitle=$collectionTitle, collectionSubtitle=$collectionSubtitle, originalCategoryValue=$originalCategoryValue, originalCategoryName=$originalCategoryName, originalCategoryTable=$originalCategoryTable, totalChemicals=$totalChemicals}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<UseCollectionsCollectionResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
