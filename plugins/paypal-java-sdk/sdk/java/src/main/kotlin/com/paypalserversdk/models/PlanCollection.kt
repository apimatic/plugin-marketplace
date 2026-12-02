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

/** The list of plans with details. */
@Serializable(with = PlanCollection.Serializer::class)
@KeepGeneratedSerializer
class PlanCollection
private constructor(
    /** An array of plans. */
    @SerialName("plans") @get:JvmName("plans") val plans: List<BillingPlan>? = null,
    /** The total number of items. */
    @SerialName("total_items") @get:JvmName("totalItems") val totalItems: Int? = null,
    /** The total number of pages. */
    @SerialName("total_pages") @get:JvmName("totalPages") val totalPages: Int? = null,
    /**
     * An array of request-related
     * [HATEOAS links](/docs/api/reference/api-responses/#hateoas-links).
     */
    @SerialName("links") @get:JvmName("links") val links: List<LinkDescription>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun plans(plans: List<BillingPlan>?): FinalStage

        fun totalItems(totalItems: Int?): FinalStage

        fun totalPages(totalPages: Int?): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun build(): PlanCollection
    }

    private class Builder : FinalStage {
        private var plans: List<BillingPlan>? = null
        private var totalItems: Int? = null
        private var totalPages: Int? = null
        private var links: List<LinkDescription>? = null

        constructor()

        constructor(from: PlanCollection) {
            plans = from.plans
            totalItems = from.totalItems
            totalPages = from.totalPages
            links = from.links
        }

        override fun plans(plans: List<BillingPlan>?): Builder = apply { this.plans = plans }

        override fun totalItems(totalItems: Int?): Builder = apply { this.totalItems = totalItems }

        override fun totalPages(totalPages: Int?): Builder = apply { this.totalPages = totalPages }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

        override fun build(): PlanCollection =
            PlanCollection(
                plans = plans?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                totalItems = totalItems,
                totalPages = totalPages,
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PlanCollection &&
                plans == other.plans &&
                totalItems == other.totalItems &&
                totalPages == other.totalPages &&
                links == other.links)

    override fun hashCode(): Int = Objects.hash(plans, totalItems, totalPages, links)

    override fun toString(): String =
        "PlanCollection{plans=$plans, totalItems=$totalItems, totalPages=$totalPages, links=$links}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<PlanCollection>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
