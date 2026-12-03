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

/** Search response wrapper for skin sensitization summary projection */
@Serializable(with = SkinSensitizationSummarySearchResponse.Serializer::class)
@KeepGeneratedSerializer
class SkinSensitizationSummarySearchResponse
private constructor(
    /** Skin sensitization summary records */
    @SerialName("data")
    @get:JvmName("data")
    val data: List<SkinSensitizationSummaryResponse>? = null,
    /** Total number of matching records */
    @SerialName("total") @get:JvmName("total") val total: Long? = null,
    /** Optional suggestions for related search values */
    @SerialName("suggestions") @get:JvmName("suggestions") val suggestions: List<String>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun data(data: List<SkinSensitizationSummaryResponse>?): FinalStage

        fun total(total: Long?): FinalStage

        fun suggestions(suggestions: List<String>?): FinalStage

        fun build(): SkinSensitizationSummarySearchResponse
    }

    private class Builder : FinalStage {
        private var data: List<SkinSensitizationSummaryResponse>? = null
        private var total: Long? = null
        private var suggestions: List<String>? = null

        constructor()

        constructor(from: SkinSensitizationSummarySearchResponse) {
            data = from.data
            total = from.total
            suggestions = from.suggestions
        }

        override fun data(data: List<SkinSensitizationSummaryResponse>?): Builder = apply {
            this.data = data
        }

        override fun total(total: Long?): Builder = apply { this.total = total }

        override fun suggestions(suggestions: List<String>?): Builder = apply {
            this.suggestions = suggestions
        }

        override fun build(): SkinSensitizationSummarySearchResponse =
            SkinSensitizationSummarySearchResponse(
                data = data?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                total = total,
                suggestions =
                    suggestions?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SkinSensitizationSummarySearchResponse &&
                data == other.data &&
                total == other.total &&
                suggestions == other.suggestions)

    override fun hashCode(): Int = Objects.hash(data, total, suggestions)

    override fun toString(): String =
        "SkinSensitizationSummarySearchResponse{data=$data, total=$total, suggestions=$suggestions}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<SkinSensitizationSummarySearchResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
