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

/** Batch lookup request for HTPP categories by CiChem ID */
@Serializable(with = HtppCategoryBatchRequest.Serializer::class)
@KeepGeneratedSerializer
class HtppCategoryBatchRequest
private constructor(
    /** List of CiChem IDs to look up, maximum 1000 */
    @SerialName("cichemIds") @get:JvmName("cichemIds") val cichemIds: List<String>? = null,
    /** Sort criteria (accepted but not applied) */
    @SerialName("sort") @get:JvmName("sort") val sort: List<SortRequest>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun cichemIds(cichemIds: List<String>?): FinalStage

        fun sort(sort: List<SortRequest>?): FinalStage

        fun build(): HtppCategoryBatchRequest
    }

    private class Builder : FinalStage {
        private var cichemIds: List<String>? = null
        private var sort: List<SortRequest>? = null

        constructor()

        constructor(from: HtppCategoryBatchRequest) {
            cichemIds = from.cichemIds
            sort = from.sort
        }

        override fun cichemIds(cichemIds: List<String>?): Builder = apply {
            this.cichemIds = cichemIds
        }

        override fun sort(sort: List<SortRequest>?): Builder = apply { this.sort = sort }

        override fun build(): HtppCategoryBatchRequest =
            HtppCategoryBatchRequest(
                cichemIds =
                    cichemIds?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                sort = sort?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HtppCategoryBatchRequest &&
                cichemIds == other.cichemIds &&
                sort == other.sort)

    override fun hashCode(): Int = Objects.hash(cichemIds, sort)

    override fun toString(): String = "HtppCategoryBatchRequest{cichemIds=$cichemIds, sort=$sort}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<HtppCategoryBatchRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
