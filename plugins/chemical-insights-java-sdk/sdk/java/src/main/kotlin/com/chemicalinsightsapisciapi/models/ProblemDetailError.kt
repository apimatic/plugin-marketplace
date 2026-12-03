package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.net.URI
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable(with = ProblemDetailError.Serializer::class)
@KeepGeneratedSerializer
class ProblemDetailError
private constructor(
    @SerialName("type") @get:JvmName("type") val type: @Contextual URI? = null,
    @SerialName("title") @get:JvmName("title") val title: String? = null,
    @SerialName("status") @get:JvmName("status") val status: Int? = null,
    @SerialName("detail") @get:JvmName("detail") val detail: String? = null,
    @SerialName("instance") @get:JvmName("instance") val instance: @Contextual URI? = null,
    @SerialName("properties")
    @get:JvmName("properties")
    val properties: Map<String, JsonElement>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun type(type: URI?): FinalStage

        fun title(title: String?): FinalStage

        fun status(status: Int?): FinalStage

        fun detail(detail: String?): FinalStage

        fun instance(instance: URI?): FinalStage

        fun properties(properties: Map<String, JsonElement>?): FinalStage

        fun build(): ProblemDetailError
    }

    private class Builder : FinalStage {
        private var type: URI? = null
        private var title: String? = null
        private var status: Int? = null
        private var detail: String? = null
        private var instance: URI? = null
        private var properties: Map<String, JsonElement>? = null

        constructor()

        constructor(from: ProblemDetailError) {
            type = from.type
            title = from.title
            status = from.status
            detail = from.detail
            instance = from.instance
            properties = from.properties
        }

        override fun type(type: URI?): Builder = apply { this.type = type }

        override fun title(title: String?): Builder = apply { this.title = title }

        override fun status(status: Int?): Builder = apply { this.status = status }

        override fun detail(detail: String?): Builder = apply { this.detail = detail }

        override fun instance(instance: URI?): Builder = apply { this.instance = instance }

        override fun properties(properties: Map<String, JsonElement>?): Builder = apply {
            this.properties = properties
        }

        override fun build(): ProblemDetailError =
            ProblemDetailError(
                type = type,
                title = title,
                status = status,
                detail = detail,
                instance = instance,
                properties =
                    properties?.let { entries ->
                        Collections.unmodifiableMap(LinkedHashMap(entries))
                    },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ProblemDetailError &&
                type == other.type &&
                title == other.title &&
                status == other.status &&
                detail == other.detail &&
                instance == other.instance &&
                properties == other.properties)

    override fun hashCode(): Int = Objects.hash(type, title, status, detail, instance, properties)

    override fun toString(): String =
        "ProblemDetailError{type=$type, title=$title, status=$status, detail=$detail, instance=$instance, properties=$properties}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<ProblemDetailError>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
