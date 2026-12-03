package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import com.chemicalinsightsapisciapi.models.enums.Direction
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Sort criteria for result ordering */
@Serializable(with = SortRequest.Serializer::class)
@KeepGeneratedSerializer
class SortRequest
private constructor(
    /** Field name to sort by */
    @SerialName("field") @get:JvmName("field") val field: String? = null,
    /** Sort direction (asc or desc) */
    @SerialName("direction") @get:JvmName("direction") val direction: Direction? = null,
) : JsonSerializable {

    interface FinalStage {
        fun field(field: String?): FinalStage

        fun direction(direction: Direction?): FinalStage

        fun build(): SortRequest
    }

    private class Builder : FinalStage {
        private var field: String? = null
        private var direction: Direction? = null

        constructor()

        constructor(from: SortRequest) {
            field = from.field
            direction = from.direction
        }

        override fun field(field: String?): Builder = apply { this.field = field }

        override fun direction(direction: Direction?): Builder = apply {
            this.direction = direction
        }

        override fun build(): SortRequest = SortRequest(field = field, direction = direction)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SortRequest && field == other.field && direction == other.direction)

    override fun hashCode(): Int = Objects.hash(field, direction)

    override fun toString(): String = "SortRequest{field=$field, direction=$direction}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SortRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
