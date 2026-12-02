package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.LinkHttpMethod
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The request-related [HATEOAS link](/api/rest/responses/#hateoas-links) information. */
@Serializable(with = LinkDescription.Serializer::class)
@KeepGeneratedSerializer
class LinkDescription
private constructor(
    /**
     * The complete target URL. To make the related call, combine the method with this
     * [URI Template-formatted](https://tools.ietf.org/html/rfc6570) link. For pre-processing,
     * include the `$`, `(`, and `)` characters. The `href` is the key HATEOAS component that links
     * a completed call with a subsequent call.
     */
    @SerialName("href") @get:JvmName("href") val href: String,
    /**
     * The [link relation type](https://tools.ietf.org/html/rfc5988#section-4), which serves as an
     * ID for a link that unambiguously describes the semantics of the link. See
     * [Link Relations](https://www.iana.org/assignments/link-relations/link-relations.xhtml).
     */
    @SerialName("rel") @get:JvmName("rel") val rel: String,
    /** The HTTP method required to make the related call. */
    @SerialName("method") @get:JvmName("method") val method: LinkHttpMethod? = null,
) : JsonSerializable {

    interface HrefStage {
        fun href(href: String): RelStage
    }

    interface RelStage {
        fun rel(rel: String): FinalStage
    }

    interface FinalStage {
        fun href(href: String): FinalStage

        fun rel(rel: String): FinalStage

        fun method(method: LinkHttpMethod?): FinalStage

        fun build(): LinkDescription
    }

    private class Builder : HrefStage, RelStage, FinalStage {
        private var href: String? = null
        private var rel: String? = null
        private var method: LinkHttpMethod? = null

        constructor()

        constructor(from: LinkDescription) {
            href = from.href
            rel = from.rel
            method = from.method
        }

        override fun href(href: String): Builder = apply { this.href = href }

        override fun rel(rel: String): Builder = apply { this.rel = rel }

        override fun method(method: LinkHttpMethod?): Builder = apply { this.method = method }

        override fun build(): LinkDescription =
            LinkDescription(
                href = checkNotNull(href) { "href is required" },
                rel = checkNotNull(rel) { "rel is required" },
                method = method,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is LinkDescription &&
                href == other.href &&
                rel == other.rel &&
                method == other.method)

    override fun hashCode(): Int = Objects.hash(href, rel, method)

    override fun toString(): String = "LinkDescription{href=$href, rel=$rel, method=$method}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<LinkDescription>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): HrefStage = Builder()
    }
}
