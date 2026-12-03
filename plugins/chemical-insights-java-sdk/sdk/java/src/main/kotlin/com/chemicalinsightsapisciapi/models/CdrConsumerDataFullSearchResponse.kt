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

/** Search response wrapper for CDR consumer data */
@Serializable(with = CdrConsumerDataFullSearchResponse.Serializer::class)
@KeepGeneratedSerializer
class CdrConsumerDataFullSearchResponse
private constructor(
    /** CDR consumer data records */
    @SerialName("data") @get:JvmName("data") val data: List<CdrConsumerDataResponse>? = null,
    /** Total number of matching records */
    @SerialName("total") @get:JvmName("total") val total: Long? = null,
    /** Optional suggestions for related search values */
    @SerialName("suggestions") @get:JvmName("suggestions") val suggestions: List<String>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun data(data: List<CdrConsumerDataResponse>?): FinalStage

        fun total(total: Long?): FinalStage

        fun suggestions(suggestions: List<String>?): FinalStage

        fun build(): CdrConsumerDataFullSearchResponse
    }

    private class Builder : FinalStage {
        private var data: List<CdrConsumerDataResponse>? = null
        private var total: Long? = null
        private var suggestions: List<String>? = null

        constructor()

        constructor(from: CdrConsumerDataFullSearchResponse) {
            data = from.data
            total = from.total
            suggestions = from.suggestions
        }

        override fun data(data: List<CdrConsumerDataResponse>?): Builder = apply {
            this.data = data
        }

        override fun total(total: Long?): Builder = apply { this.total = total }

        override fun suggestions(suggestions: List<String>?): Builder = apply {
            this.suggestions = suggestions
        }

        override fun build(): CdrConsumerDataFullSearchResponse =
            CdrConsumerDataFullSearchResponse(
                data = data?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                total = total,
                suggestions =
                    suggestions?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CdrConsumerDataFullSearchResponse &&
                data == other.data &&
                total == other.total &&
                suggestions == other.suggestions)

    override fun hashCode(): Int = Objects.hash(data, total, suggestions)

    override fun toString(): String =
        "CdrConsumerDataFullSearchResponse{data=$data, total=$total, suggestions=$suggestions}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<CdrConsumerDataFullSearchResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
