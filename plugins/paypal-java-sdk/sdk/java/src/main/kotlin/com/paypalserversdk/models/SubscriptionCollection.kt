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

/** The list of subscriptions. */
@Serializable(with = SubscriptionCollection.Serializer::class)
@KeepGeneratedSerializer
class SubscriptionCollection
private constructor(
    /** An array of subscriptions. */
    @SerialName("subscriptions")
    @get:JvmName("subscriptions")
    val subscriptions: List<Subscription>? = null,
    /**
     * An array of request-related
     * [HATEOAS links](/docs/api/reference/api-responses/#hateoas-links).
     */
    @SerialName("links") @get:JvmName("links") val links: List<LinkDescription>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun subscriptions(subscriptions: List<Subscription>?): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun build(): SubscriptionCollection
    }

    private class Builder : FinalStage {
        private var subscriptions: List<Subscription>? = null
        private var links: List<LinkDescription>? = null

        constructor()

        constructor(from: SubscriptionCollection) {
            subscriptions = from.subscriptions
            links = from.links
        }

        override fun subscriptions(subscriptions: List<Subscription>?): Builder = apply {
            this.subscriptions = subscriptions
        }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

        override fun build(): SubscriptionCollection =
            SubscriptionCollection(
                subscriptions =
                    subscriptions?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SubscriptionCollection &&
                subscriptions == other.subscriptions &&
                links == other.links)

    override fun hashCode(): Int = Objects.hash(subscriptions, links)

    override fun toString(): String =
        "SubscriptionCollection{subscriptions=$subscriptions, links=$links}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<SubscriptionCollection>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
