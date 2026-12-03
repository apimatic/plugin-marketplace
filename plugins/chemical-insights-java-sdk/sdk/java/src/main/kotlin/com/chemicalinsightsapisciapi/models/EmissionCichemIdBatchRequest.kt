package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import com.chemicalinsightsapisciapi.models.enums.EmissionBatchProjectionEmissionCichemIdBatchRequest
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Batch lookup request by cichem_id list */
@Serializable(with = EmissionCichemIdBatchRequest.Serializer::class)
@KeepGeneratedSerializer
class EmissionCichemIdBatchRequest
private constructor(
    /** List of cichem_id values to look up (max 1000) */
    @SerialName("cichemIds") @get:JvmName("cichemIds") val cichemIds: List<String>? = null,
    /** Case-insensitive response projection. Allowed values: summary, detail. */
    @SerialName("projection")
    @get:JvmName("projection")
    val projection: EmissionBatchProjectionEmissionCichemIdBatchRequest? = null,
) : JsonSerializable {

    interface FinalStage {
        fun cichemIds(cichemIds: List<String>?): FinalStage

        fun projection(projection: EmissionBatchProjectionEmissionCichemIdBatchRequest?): FinalStage

        fun build(): EmissionCichemIdBatchRequest
    }

    private class Builder : FinalStage {
        private var cichemIds: List<String>? = null
        private var projection: EmissionBatchProjectionEmissionCichemIdBatchRequest? = null

        constructor()

        constructor(from: EmissionCichemIdBatchRequest) {
            cichemIds = from.cichemIds
            projection = from.projection
        }

        override fun cichemIds(cichemIds: List<String>?): Builder = apply {
            this.cichemIds = cichemIds
        }

        override fun projection(
            projection: EmissionBatchProjectionEmissionCichemIdBatchRequest?
        ): Builder = apply { this.projection = projection }

        override fun build(): EmissionCichemIdBatchRequest =
            EmissionCichemIdBatchRequest(
                cichemIds =
                    cichemIds?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is EmissionCichemIdBatchRequest &&
                cichemIds == other.cichemIds &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemIds, projection)

    override fun toString(): String =
        "EmissionCichemIdBatchRequest{cichemIds=$cichemIds, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<EmissionCichemIdBatchRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
