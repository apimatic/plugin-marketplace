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

@Serializable(with = ExposurePathwaysBatchRequest.Serializer::class)
@KeepGeneratedSerializer
class ExposurePathwaysBatchRequest
private constructor(
    @SerialName("cichemIds") @get:JvmName("cichemIds") val cichemIds: List<String>? = null
) : JsonSerializable {

    interface FinalStage {
        fun cichemIds(cichemIds: List<String>?): FinalStage

        fun build(): ExposurePathwaysBatchRequest
    }

    private class Builder : FinalStage {
        private var cichemIds: List<String>? = null

        constructor()

        constructor(from: ExposurePathwaysBatchRequest) {
            cichemIds = from.cichemIds
        }

        override fun cichemIds(cichemIds: List<String>?): Builder = apply {
            this.cichemIds = cichemIds
        }

        override fun build(): ExposurePathwaysBatchRequest =
            ExposurePathwaysBatchRequest(
                cichemIds =
                    cichemIds?.let { items -> Collections.unmodifiableList(ArrayList(items)) }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is ExposurePathwaysBatchRequest && cichemIds == other.cichemIds)

    override fun hashCode(): Int = Objects.hash(cichemIds)

    override fun toString(): String = "ExposurePathwaysBatchRequest{cichemIds=$cichemIds}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<ExposurePathwaysBatchRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
