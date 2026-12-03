package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Curated assay lists with member endpoints (aeid) and endpoint counts. */
@Serializable(with = AssayListsSummaryResponse.Serializer::class)
@KeepGeneratedSerializer
class AssayListsSummaryResponse
private constructor(
    /** Surrogate bigint row key for this materialized view (ROW_NUMBER) */
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    /** invitrodb assay list (collection) id */
    @SerialName("assayListId") @get:JvmName("assayListId") val assayListId: Int? = null,
    /** Assay collection (list) name */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    /** Assay collection (list) description */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /** invitrodb assay endpoint id (aeid) */
    @SerialName("aeid") @get:JvmName("aeid") val aeid: Int? = null,
    /** Number of assay endpoints defined in the collection */
    @SerialName("nAssayEndpointsInList")
    @get:JvmName("nAssayEndpointsInList")
    val nAssayEndpointsInList: Long? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: Long?): FinalStage

        fun assayListId(assayListId: Int?): FinalStage

        fun name(name: String?): FinalStage

        fun description(description: String?): FinalStage

        fun aeid(aeid: Int?): FinalStage

        fun nAssayEndpointsInList(nAssayEndpointsInList: Long?): FinalStage

        fun build(): AssayListsSummaryResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var assayListId: Int? = null
        private var name: String? = null
        private var description: String? = null
        private var aeid: Int? = null
        private var nAssayEndpointsInList: Long? = null

        constructor()

        constructor(from: AssayListsSummaryResponse) {
            id = from.id
            assayListId = from.assayListId
            name = from.name
            description = from.description
            aeid = from.aeid
            nAssayEndpointsInList = from.nAssayEndpointsInList
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun assayListId(assayListId: Int?): Builder = apply {
            this.assayListId = assayListId
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun aeid(aeid: Int?): Builder = apply { this.aeid = aeid }

        override fun nAssayEndpointsInList(nAssayEndpointsInList: Long?): Builder = apply {
            this.nAssayEndpointsInList = nAssayEndpointsInList
        }

        override fun build(): AssayListsSummaryResponse =
            AssayListsSummaryResponse(
                id = id,
                assayListId = assayListId,
                name = name,
                description = description,
                aeid = aeid,
                nAssayEndpointsInList = nAssayEndpointsInList,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is AssayListsSummaryResponse &&
                id == other.id &&
                assayListId == other.assayListId &&
                name == other.name &&
                description == other.description &&
                aeid == other.aeid &&
                nAssayEndpointsInList == other.nAssayEndpointsInList)

    override fun hashCode(): Int =
        Objects.hash(id, assayListId, name, description, aeid, nAssayEndpointsInList)

    override fun toString(): String =
        "AssayListsSummaryResponse{id=$id, assayListId=$assayListId, name=$name, description=$description, aeid=$aeid, nAssayEndpointsInList=$nAssayEndpointsInList}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<AssayListsSummaryResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
