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

/** Collection groups to combine using union within each group and intersection across groups */
@Serializable(with = CollectionChemicalIntegrateRequest.Serializer::class)
@KeepGeneratedSerializer
class CollectionChemicalIntegrateRequest
private constructor(
    /**
     * Up to three collection groups, with at most five collection_id values per group. Empty groups
     * are ignored.
     */
    @SerialName("collections") @get:JvmName("collections") val collections: List<List<Int>>? = null
) : JsonSerializable {

    interface FinalStage {
        fun collections(collections: List<List<Int>>?): FinalStage

        fun build(): CollectionChemicalIntegrateRequest
    }

    private class Builder : FinalStage {
        private var collections: List<List<Int>>? = null

        constructor()

        constructor(from: CollectionChemicalIntegrateRequest) {
            collections = from.collections
        }

        override fun collections(collections: List<List<Int>>?): Builder = apply {
            this.collections = collections
        }

        override fun build(): CollectionChemicalIntegrateRequest =
            CollectionChemicalIntegrateRequest(
                collections =
                    collections?.let { items -> Collections.unmodifiableList(ArrayList(items)) }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CollectionChemicalIntegrateRequest && collections == other.collections)

    override fun hashCode(): Int = Objects.hash(collections)

    override fun toString(): String = "CollectionChemicalIntegrateRequest{collections=$collections}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<CollectionChemicalIntegrateRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
