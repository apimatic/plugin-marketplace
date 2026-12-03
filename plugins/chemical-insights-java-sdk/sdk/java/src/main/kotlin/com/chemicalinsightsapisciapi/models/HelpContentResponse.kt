package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.time.OffsetDateTime
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** A single UI help content record. */
@Serializable(with = HelpContentResponse.Serializer::class)
@KeepGeneratedSerializer
class HelpContentResponse
private constructor(
    /** Primary key for the help content record. */
    @SerialName("id") @get:JvmName("id") val id: Long? = null,
    /** Unique key used by the frontend to resolve help content. */
    @SerialName("lookupKey") @get:JvmName("lookupKey") val lookupKey: String? = null,
    /** Display type of the help content: tooltip or panel. */
    @SerialName("displayType") @get:JvmName("displayType") val displayType: String? = null,
    /** Title of the help content. Required for panel type; optional for tooltip. */
    @SerialName("title") @get:JvmName("title") val title: String? = null,
    /** Source of the content: static (markdown_text) or attribute (content_attribute). */
    @SerialName("contentSource") @get:JvmName("contentSource") val contentSource: String? = null,
    /** Static Markdown content when contentSource is static. */
    @SerialName("markdownText") @get:JvmName("markdownText") val markdownText: String? = null,
    /** Attribute name from the current UI data object when contentSource is attribute. */
    @SerialName("contentAttribute")
    @get:JvmName("contentAttribute")
    val contentAttribute: String? = null,
    /** Timestamp of the last update. */
    @SerialName("updateDate")
    @get:JvmName("updateDate")
    val updateDate: @Contextual OffsetDateTime? = null,
    /** User or process that last updated the record. */
    @SerialName("updateBy") @get:JvmName("updateBy") val updateBy: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: Long?): FinalStage

        fun lookupKey(lookupKey: String?): FinalStage

        fun displayType(displayType: String?): FinalStage

        fun title(title: String?): FinalStage

        fun contentSource(contentSource: String?): FinalStage

        fun markdownText(markdownText: String?): FinalStage

        fun contentAttribute(contentAttribute: String?): FinalStage

        fun updateDate(updateDate: OffsetDateTime?): FinalStage

        fun updateBy(updateBy: String?): FinalStage

        fun build(): HelpContentResponse
    }

    private class Builder : FinalStage {
        private var id: Long? = null
        private var lookupKey: String? = null
        private var displayType: String? = null
        private var title: String? = null
        private var contentSource: String? = null
        private var markdownText: String? = null
        private var contentAttribute: String? = null
        private var updateDate: OffsetDateTime? = null
        private var updateBy: String? = null

        constructor()

        constructor(from: HelpContentResponse) {
            id = from.id
            lookupKey = from.lookupKey
            displayType = from.displayType
            title = from.title
            contentSource = from.contentSource
            markdownText = from.markdownText
            contentAttribute = from.contentAttribute
            updateDate = from.updateDate
            updateBy = from.updateBy
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun lookupKey(lookupKey: String?): Builder = apply { this.lookupKey = lookupKey }

        override fun displayType(displayType: String?): Builder = apply {
            this.displayType = displayType
        }

        override fun title(title: String?): Builder = apply { this.title = title }

        override fun contentSource(contentSource: String?): Builder = apply {
            this.contentSource = contentSource
        }

        override fun markdownText(markdownText: String?): Builder = apply {
            this.markdownText = markdownText
        }

        override fun contentAttribute(contentAttribute: String?): Builder = apply {
            this.contentAttribute = contentAttribute
        }

        override fun updateDate(updateDate: OffsetDateTime?): Builder = apply {
            this.updateDate = updateDate
        }

        override fun updateBy(updateBy: String?): Builder = apply { this.updateBy = updateBy }

        override fun build(): HelpContentResponse =
            HelpContentResponse(
                id = id,
                lookupKey = lookupKey,
                displayType = displayType,
                title = title,
                contentSource = contentSource,
                markdownText = markdownText,
                contentAttribute = contentAttribute,
                updateDate = updateDate,
                updateBy = updateBy,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HelpContentResponse &&
                id == other.id &&
                lookupKey == other.lookupKey &&
                displayType == other.displayType &&
                title == other.title &&
                contentSource == other.contentSource &&
                markdownText == other.markdownText &&
                contentAttribute == other.contentAttribute &&
                updateDate == other.updateDate &&
                updateBy == other.updateBy)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            lookupKey,
            displayType,
            title,
            contentSource,
            markdownText,
            contentAttribute,
            updateDate,
            updateBy,
        )

    override fun toString(): String =
        "HelpContentResponse{id=$id, lookupKey=$lookupKey, displayType=$displayType, title=$title, contentSource=$contentSource, markdownText=$markdownText, contentAttribute=$contentAttribute, updateDate=$updateDate, updateBy=$updateBy}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<HelpContentResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
