package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The error details. Required for client-side `4XX` errors. */
@Serializable(with = ErrorDetails.Serializer::class)
@KeepGeneratedSerializer
class ErrorDetails
private constructor(
    /**
     * The field that caused the error. If this field is in the body, set this value to the field's
     * JSON pointer value. Required for client-side errors.
     */
    @SerialName("field") @get:JvmName("field") val field: String? = null,
    /** The value of the field that caused the error. */
    @SerialName("value") @get:JvmName("value") val value: String? = null,
    /** The location of the field that caused the error. Value is `body`, `path`, or `query`. */
    @SerialName("location") @EncodeDefault @get:JvmName("location") val location: String = "body",
    /** The unique, fine-grained application-level error code. */
    @SerialName("issue") @get:JvmName("issue") val issue: String,
    /**
     * The human-readable description for an issue. The description can change over the lifetime of
     * an API, so clients must not depend on this value.
     */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /**
     * An array of request-related [HATEOAS links](/api/rest/responses/#hateoas-links) that are
     * either relevant to the issue by providing additional information or offering potential
     * resolutions.
     */
    @SerialName("links") @get:JvmName("links") val links: List<LinkDescription>? = null,
) : JsonSerializable {

    interface IssueStage {
        fun issue(issue: String): FinalStage
    }

    interface FinalStage {
        fun field(field: String?): FinalStage

        fun value(value: String?): FinalStage

        fun location(location: String): FinalStage

        fun issue(issue: String): FinalStage

        fun description(description: String?): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun build(): ErrorDetails
    }

    private class Builder : IssueStage, FinalStage {
        private var field: String? = null
        private var value: String? = null
        private var location: String = "body"
        private var issue: String? = null
        private var description: String? = null
        private var links: List<LinkDescription>? = null

        constructor()

        constructor(from: ErrorDetails) {
            field = from.field
            value = from.value
            location = from.location
            issue = from.issue
            description = from.description
            links = from.links
        }

        override fun field(field: String?): Builder = apply { this.field = field }

        override fun value(value: String?): Builder = apply { this.value = value }

        override fun location(location: String): Builder = apply { this.location = location }

        override fun issue(issue: String): Builder = apply { this.issue = issue }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

        override fun build(): ErrorDetails =
            ErrorDetails(
                field = field,
                value = value,
                location = location,
                issue = checkNotNull(issue) { "issue is required" },
                description = description,
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ErrorDetails &&
                field == other.field &&
                value == other.value &&
                location == other.location &&
                issue == other.issue &&
                description == other.description &&
                links == other.links)

    override fun hashCode(): Int = Objects.hash(field, value, location, issue, description, links)

    override fun toString(): String =
        "ErrorDetails{field=$field, value=$value, location=$location, issue=$issue, description=$description, links=$links}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<ErrorDetails>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IssueStage = Builder()
    }
}
