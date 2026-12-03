package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Media response containing harmonized medium information */
@Serializable(with = MediaResponse.Serializer::class)
@KeepGeneratedSerializer
class MediaResponse
private constructor(
    /** Harmonized medium name */
    @SerialName("harmonizedMedium")
    @get:JvmName("harmonizedMedium")
    val harmonizedMedium: String? = null
) : JsonSerializable {

    interface FinalStage {
        fun harmonizedMedium(harmonizedMedium: String?): FinalStage

        fun build(): MediaResponse
    }

    private class Builder : FinalStage {
        private var harmonizedMedium: String? = null

        constructor()

        constructor(from: MediaResponse) {
            harmonizedMedium = from.harmonizedMedium
        }

        override fun harmonizedMedium(harmonizedMedium: String?): Builder = apply {
            this.harmonizedMedium = harmonizedMedium
        }

        override fun build(): MediaResponse = MediaResponse(harmonizedMedium = harmonizedMedium)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is MediaResponse && harmonizedMedium == other.harmonizedMedium)

    override fun hashCode(): Int = Objects.hash(harmonizedMedium)

    override fun toString(): String = "MediaResponse{harmonizedMedium=$harmonizedMedium}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<MediaResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
