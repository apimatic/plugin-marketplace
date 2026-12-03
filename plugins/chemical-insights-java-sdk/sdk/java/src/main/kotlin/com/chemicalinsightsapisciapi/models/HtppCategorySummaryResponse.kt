package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** HTPP category summary response */
@Serializable(with = HtppCategorySummaryResponse.Serializer::class)
@KeepGeneratedSerializer
class HtppCategorySummaryResponse
private constructor(
    /** Unique identifier */
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    /** Chemical Insights Unique Chemical ID */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    /** Sample identifier */
    @SerialName("spid") @get:JvmName("spid") val spid: String? = null,
    /** Species */
    @SerialName("species") @get:JvmName("species") val species: String? = null,
    /** Cell type */
    @SerialName("cellType") @get:JvmName("cellType") val cellType: String? = null,
    /** Category name */
    @SerialName("catName") @get:JvmName("catName") val catName: String? = null,
    /** HTPP channel */
    @SerialName("htppChannel") @get:JvmName("htppChannel") val htppChannel: String? = null,
    /** HTPP module */
    @SerialName("htppModule") @get:JvmName("htppModule") val htppModule: String? = null,
    /** HTPP compartment */
    @SerialName("htppCompartment")
    @get:JvmName("htppCompartment")
    val htppCompartment: String? = null,
    /** Hit call value */
    @SerialName("hitcall") @get:JvmName("hitcall") val hitcall: Double? = null,
    /** AC50 value */
    @SerialName("ac50") @get:JvmName("ac50") val ac50: Double? = null,
    /** Series name */
    @SerialName("seriesName") @get:JvmName("seriesName") val seriesName: String? = null,
    /** Profile series name */
    @SerialName("profileSeriesName")
    @get:JvmName("profileSeriesName")
    val profileSeriesName: String? = null,
    /** Study name */
    @SerialName("studyName") @get:JvmName("studyName") val studyName: String? = null,
    /** Study source */
    @SerialName("studySource") @get:JvmName("studySource") val studySource: String? = null,
    /** In vitro flag */
    @SerialName("isInVitro") @get:JvmName("isInVitro") val isInVitro: Boolean? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: Long?): FinalStage

        fun cichemId(cichemId: String?): FinalStage

        fun spid(spid: String?): FinalStage

        fun species(species: String?): FinalStage

        fun cellType(cellType: String?): FinalStage

        fun catName(catName: String?): FinalStage

        fun htppChannel(htppChannel: String?): FinalStage

        fun htppModule(htppModule: String?): FinalStage

        fun htppCompartment(htppCompartment: String?): FinalStage

        fun hitcall(hitcall: Double?): FinalStage

        fun ac50(ac50: Double?): FinalStage

        fun seriesName(seriesName: String?): FinalStage

        fun profileSeriesName(profileSeriesName: String?): FinalStage

        fun studyName(studyName: String?): FinalStage

        fun studySource(studySource: String?): FinalStage

        fun isInVitro(isInVitro: Boolean?): FinalStage

        fun build(): HtppCategorySummaryResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var spid: String? = null
        private var species: String? = null
        private var cellType: String? = null
        private var catName: String? = null
        private var htppChannel: String? = null
        private var htppModule: String? = null
        private var htppCompartment: String? = null
        private var hitcall: Double? = null
        private var ac50: Double? = null
        private var seriesName: String? = null
        private var profileSeriesName: String? = null
        private var studyName: String? = null
        private var studySource: String? = null
        private var isInVitro: Boolean? = null

        constructor()

        constructor(from: HtppCategorySummaryResponse) {
            id = from.id
            cichemId = from.cichemId
            spid = from.spid
            species = from.species
            cellType = from.cellType
            catName = from.catName
            htppChannel = from.htppChannel
            htppModule = from.htppModule
            htppCompartment = from.htppCompartment
            hitcall = from.hitcall
            ac50 = from.ac50
            seriesName = from.seriesName
            profileSeriesName = from.profileSeriesName
            studyName = from.studyName
            studySource = from.studySource
            isInVitro = from.isInVitro
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String?): Builder = apply { this.cichemId = cichemId }

        override fun spid(spid: String?): Builder = apply { this.spid = spid }

        override fun species(species: String?): Builder = apply { this.species = species }

        override fun cellType(cellType: String?): Builder = apply { this.cellType = cellType }

        override fun catName(catName: String?): Builder = apply { this.catName = catName }

        override fun htppChannel(htppChannel: String?): Builder = apply {
            this.htppChannel = htppChannel
        }

        override fun htppModule(htppModule: String?): Builder = apply {
            this.htppModule = htppModule
        }

        override fun htppCompartment(htppCompartment: String?): Builder = apply {
            this.htppCompartment = htppCompartment
        }

        override fun hitcall(hitcall: Double?): Builder = apply { this.hitcall = hitcall }

        override fun ac50(ac50: Double?): Builder = apply { this.ac50 = ac50 }

        override fun seriesName(seriesName: String?): Builder = apply {
            this.seriesName = seriesName
        }

        override fun profileSeriesName(profileSeriesName: String?): Builder = apply {
            this.profileSeriesName = profileSeriesName
        }

        override fun studyName(studyName: String?): Builder = apply { this.studyName = studyName }

        override fun studySource(studySource: String?): Builder = apply {
            this.studySource = studySource
        }

        override fun isInVitro(isInVitro: Boolean?): Builder = apply { this.isInVitro = isInVitro }

        override fun build(): HtppCategorySummaryResponse =
            HtppCategorySummaryResponse(
                id = id,
                cichemId = cichemId,
                spid = spid,
                species = species,
                cellType = cellType,
                catName = catName,
                htppChannel = htppChannel,
                htppModule = htppModule,
                htppCompartment = htppCompartment,
                hitcall = hitcall,
                ac50 = ac50,
                seriesName = seriesName,
                profileSeriesName = profileSeriesName,
                studyName = studyName,
                studySource = studySource,
                isInVitro = isInVitro,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HtppCategorySummaryResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                spid == other.spid &&
                species == other.species &&
                cellType == other.cellType &&
                catName == other.catName &&
                htppChannel == other.htppChannel &&
                htppModule == other.htppModule &&
                htppCompartment == other.htppCompartment &&
                hitcall == other.hitcall &&
                ac50 == other.ac50 &&
                seriesName == other.seriesName &&
                profileSeriesName == other.profileSeriesName &&
                studyName == other.studyName &&
                studySource == other.studySource &&
                isInVitro == other.isInVitro)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            spid,
            species,
            cellType,
            catName,
            htppChannel,
            htppModule,
            htppCompartment,
            hitcall,
            ac50,
            seriesName,
            profileSeriesName,
            studyName,
            studySource,
            isInVitro,
        )

    override fun toString(): String =
        "HtppCategorySummaryResponse{id=$id, cichemId=$cichemId, spid=$spid, species=$species, cellType=$cellType, catName=$catName, htppChannel=$htppChannel, htppModule=$htppModule, htppCompartment=$htppCompartment, hitcall=$hitcall, ac50=$ac50, seriesName=$seriesName, profileSeriesName=$profileSeriesName, studyName=$studyName, studySource=$studySource, isInVitro=$isInVitro}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<HtppCategorySummaryResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
