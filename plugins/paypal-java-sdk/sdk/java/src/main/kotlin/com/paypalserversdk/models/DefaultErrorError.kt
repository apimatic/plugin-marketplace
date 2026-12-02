package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The error details. */
@Serializable(with = DefaultErrorError.Serializer::class)
@KeepGeneratedSerializer
class DefaultErrorError
private constructor(
    /** The human-readable, unique name of the error. */
    @SerialName("name") @get:JvmName("name") val name: String,
    /** The message that describes the error. */
    @SerialName("message") @get:JvmName("message") val message: String,
    /** The PayPal internal ID. Used for correlation purposes. */
    @SerialName("debug_id") @get:JvmName("debugId") val debugId: String,
    /**
     * The information link, or URI, that shows detailed information about this error for the
     * developer.
     */
    @SerialName("information_link")
    @get:JvmName("informationLink")
    val informationLink: String? = null,
    /** An array of additional details about the error. */
    @SerialName("details")
    @get:JvmName("details")
    val details: List<TransactionSearchErrorDetails>? = null,
    /**
     * An array of request-related
     * [HATEOAS links](/docs/api/reference/api-responses/#hateoas-links).
     */
    @SerialName("links") @get:JvmName("links") val links: List<LinkDescription>? = null,
) : JsonSerializable {

    interface NameStage {
        fun name(name: String): MessageStage
    }

    interface MessageStage {
        fun message(message: String): DebugIdStage
    }

    interface DebugIdStage {
        fun debugId(debugId: String): FinalStage
    }

    interface FinalStage {
        fun name(name: String): FinalStage

        fun message(message: String): FinalStage

        fun debugId(debugId: String): FinalStage

        fun informationLink(informationLink: String?): FinalStage

        fun details(details: List<TransactionSearchErrorDetails>?): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun build(): DefaultErrorError
    }

    private class Builder : NameStage, MessageStage, DebugIdStage, FinalStage {
        private var name: String? = null
        private var message: String? = null
        private var debugId: String? = null
        private var informationLink: String? = null
        private var details: List<TransactionSearchErrorDetails>? = null
        private var links: List<LinkDescription>? = null

        constructor()

        constructor(from: DefaultErrorError) {
            name = from.name
            message = from.message
            debugId = from.debugId
            informationLink = from.informationLink
            details = from.details
            links = from.links
        }

        override fun name(name: String): Builder = apply { this.name = name }

        override fun message(message: String): Builder = apply { this.message = message }

        override fun debugId(debugId: String): Builder = apply { this.debugId = debugId }

        override fun informationLink(informationLink: String?): Builder = apply {
            this.informationLink = informationLink
        }

        override fun details(details: List<TransactionSearchErrorDetails>?): Builder = apply {
            this.details = details
        }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

        override fun build(): DefaultErrorError =
            DefaultErrorError(
                name = checkNotNull(name) { "name is required" },
                message = checkNotNull(message) { "message is required" },
                debugId = checkNotNull(debugId) { "debugId is required" },
                informationLink = informationLink,
                details = details?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is DefaultErrorError &&
                name == other.name &&
                message == other.message &&
                debugId == other.debugId &&
                informationLink == other.informationLink &&
                details == other.details &&
                links == other.links)

    override fun hashCode(): Int =
        Objects.hash(name, message, debugId, informationLink, details, links)

    override fun toString(): String =
        "DefaultErrorError{name=$name, message=$message, debugId=$debugId, informationLink=$informationLink, details=$details, links=$links}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<DefaultErrorError>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): NameStage = Builder()
    }
}
