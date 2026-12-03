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

@Serializable(with = ChemicalBatchSearchResponse.Serializer::class)
@KeepGeneratedSerializer
class ChemicalBatchSearchResponse
private constructor(
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    @SerialName("casrn") @get:JvmName("casrn") val casrn: String? = null,
    @SerialName("smiles") @get:JvmName("smiles") val smiles: String? = null,
    @SerialName("preferredName") @get:JvmName("preferredName") val preferredName: String? = null,
    @SerialName("searchName") @get:JvmName("searchName") val searchName: String? = null,
    @SerialName("searchValue") @get:JvmName("searchValue") val searchValue: String? = null,
    /** Whether this nonblank cichemId was already returned earlier in this batch */
    @SerialName("isDuplicate") @get:JvmName("isDuplicate") val isDuplicate: Boolean? = null,
    /** Existing no-match messages joined by a space; empty for matched rows */
    @SerialName("searchMsg") @get:JvmName("searchMsg") val searchMsg: String? = null,
    /** Suggestions for unmatched input; empty for matched rows */
    @SerialName("suggestions") @get:JvmName("suggestions") val suggestions: List<String>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: Long?): FinalStage

        fun cichemId(cichemId: String?): FinalStage

        fun casrn(casrn: String?): FinalStage

        fun smiles(smiles: String?): FinalStage

        fun preferredName(preferredName: String?): FinalStage

        fun searchName(searchName: String?): FinalStage

        fun searchValue(searchValue: String?): FinalStage

        fun isDuplicate(isDuplicate: Boolean?): FinalStage

        fun searchMsg(searchMsg: String?): FinalStage

        fun suggestions(suggestions: List<String>?): FinalStage

        fun build(): ChemicalBatchSearchResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var casrn: String? = null
        private var smiles: String? = null
        private var preferredName: String? = null
        private var searchName: String? = null
        private var searchValue: String? = null
        private var isDuplicate: Boolean? = null
        private var searchMsg: String? = null
        private var suggestions: List<String>? = null

        constructor()

        constructor(from: ChemicalBatchSearchResponse) {
            id = from.id
            cichemId = from.cichemId
            casrn = from.casrn
            smiles = from.smiles
            preferredName = from.preferredName
            searchName = from.searchName
            searchValue = from.searchValue
            isDuplicate = from.isDuplicate
            searchMsg = from.searchMsg
            suggestions = from.suggestions
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String?): Builder = apply { this.cichemId = cichemId }

        override fun casrn(casrn: String?): Builder = apply { this.casrn = casrn }

        override fun smiles(smiles: String?): Builder = apply { this.smiles = smiles }

        override fun preferredName(preferredName: String?): Builder = apply {
            this.preferredName = preferredName
        }

        override fun searchName(searchName: String?): Builder = apply {
            this.searchName = searchName
        }

        override fun searchValue(searchValue: String?): Builder = apply {
            this.searchValue = searchValue
        }

        override fun isDuplicate(isDuplicate: Boolean?): Builder = apply {
            this.isDuplicate = isDuplicate
        }

        override fun searchMsg(searchMsg: String?): Builder = apply { this.searchMsg = searchMsg }

        override fun suggestions(suggestions: List<String>?): Builder = apply {
            this.suggestions = suggestions
        }

        override fun build(): ChemicalBatchSearchResponse =
            ChemicalBatchSearchResponse(
                id = id,
                cichemId = cichemId,
                casrn = casrn,
                smiles = smiles,
                preferredName = preferredName,
                searchName = searchName,
                searchValue = searchValue,
                isDuplicate = isDuplicate,
                searchMsg = searchMsg,
                suggestions =
                    suggestions?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalBatchSearchResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                casrn == other.casrn &&
                smiles == other.smiles &&
                preferredName == other.preferredName &&
                searchName == other.searchName &&
                searchValue == other.searchValue &&
                isDuplicate == other.isDuplicate &&
                searchMsg == other.searchMsg &&
                suggestions == other.suggestions)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            casrn,
            smiles,
            preferredName,
            searchName,
            searchValue,
            isDuplicate,
            searchMsg,
            suggestions,
        )

    override fun toString(): String =
        "ChemicalBatchSearchResponse{id=$id, cichemId=$cichemId, casrn=$casrn, smiles=$smiles, preferredName=$preferredName, searchName=$searchName, searchValue=$searchValue, isDuplicate=$isDuplicate, searchMsg=$searchMsg, suggestions=$suggestions}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<ChemicalBatchSearchResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
