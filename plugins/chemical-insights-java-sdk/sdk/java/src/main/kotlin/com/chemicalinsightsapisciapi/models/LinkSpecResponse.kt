package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** A single active UI link specification. */
@Serializable(with = LinkSpecResponse.Serializer::class)
@KeepGeneratedSerializer
class LinkSpecResponse
private constructor(
    /** Unique key used by the frontend to resolve link behavior. */
    @SerialName("linkKey") @get:JvmName("linkKey") val linkKey: String? = null,
    /** Type of link: FIXED_URL or ATTRIBUTE_TEMPLATE. */
    @SerialName("linkType") @get:JvmName("linkType") val linkType: String? = null,
    /** Static URL used when linkType is FIXED_URL. */
    @SerialName("fixedUrl") @get:JvmName("fixedUrl") val fixedUrl: String? = null,
    /** URL template with a placeholder used when linkType is ATTRIBUTE_TEMPLATE. */
    @SerialName("urlTemplate") @get:JvmName("urlTemplate") val urlTemplate: String? = null,
    /** Name of the attribute from the current UI data object substituted into the urlTemplate. */
    @SerialName("replacementAttributeName")
    @get:JvmName("replacementAttributeName")
    val replacementAttributeName: String? = null,
    /** Human-readable description of what this link does. */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun linkKey(linkKey: String?): FinalStage

        fun linkType(linkType: String?): FinalStage

        fun fixedUrl(fixedUrl: String?): FinalStage

        fun urlTemplate(urlTemplate: String?): FinalStage

        fun replacementAttributeName(replacementAttributeName: String?): FinalStage

        fun description(description: String?): FinalStage

        fun build(): LinkSpecResponse
    }

    private class Builder : FinalStage {
        private var linkKey: String? = null
        private var linkType: String? = null
        private var fixedUrl: String? = null
        private var urlTemplate: String? = null
        private var replacementAttributeName: String? = null
        private var description: String? = null

        constructor()

        constructor(from: LinkSpecResponse) {
            linkKey = from.linkKey
            linkType = from.linkType
            fixedUrl = from.fixedUrl
            urlTemplate = from.urlTemplate
            replacementAttributeName = from.replacementAttributeName
            description = from.description
        }

        override fun linkKey(linkKey: String?): Builder = apply { this.linkKey = linkKey }

        override fun linkType(linkType: String?): Builder = apply { this.linkType = linkType }

        override fun fixedUrl(fixedUrl: String?): Builder = apply { this.fixedUrl = fixedUrl }

        override fun urlTemplate(urlTemplate: String?): Builder = apply {
            this.urlTemplate = urlTemplate
        }

        override fun replacementAttributeName(replacementAttributeName: String?): Builder = apply {
            this.replacementAttributeName = replacementAttributeName
        }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun build(): LinkSpecResponse =
            LinkSpecResponse(
                linkKey = linkKey,
                linkType = linkType,
                fixedUrl = fixedUrl,
                urlTemplate = urlTemplate,
                replacementAttributeName = replacementAttributeName,
                description = description,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is LinkSpecResponse &&
                linkKey == other.linkKey &&
                linkType == other.linkType &&
                fixedUrl == other.fixedUrl &&
                urlTemplate == other.urlTemplate &&
                replacementAttributeName == other.replacementAttributeName &&
                description == other.description)

    override fun hashCode(): Int =
        Objects.hash(
            linkKey,
            linkType,
            fixedUrl,
            urlTemplate,
            replacementAttributeName,
            description,
        )

    override fun toString(): String =
        "LinkSpecResponse{linkKey=$linkKey, linkType=$linkType, fixedUrl=$fixedUrl, urlTemplate=$urlTemplate, replacementAttributeName=$replacementAttributeName, description=$description}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<LinkSpecResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
