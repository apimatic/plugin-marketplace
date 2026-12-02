package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.OrderTrackerStatus
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The tracking response on creation of tracker. */
@Serializable(with = OrderTrackerResponse.Serializer::class)
@KeepGeneratedSerializer
class OrderTrackerResponse
private constructor(
    /** The tracker id. */
    @SerialName("id") @get:JvmName("id") val id: String? = null,
    /** The status of the item shipment. */
    @SerialName("status") @get:JvmName("status") val status: OrderTrackerStatus? = null,
    /** An array of details of items in the shipment. */
    @SerialName("items") @get:JvmName("items") val items: List<OrderTrackerItem>? = null,
    /** An array of request-related HATEOAS links. */
    @SerialName("links") @get:JvmName("links") val links: List<LinkDescription>? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("create_time") @get:JvmName("createTime") val createTime: String? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("update_time") @get:JvmName("updateTime") val updateTime: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: String?): FinalStage

        fun status(status: OrderTrackerStatus?): FinalStage

        fun items(items: List<OrderTrackerItem>?): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun createTime(createTime: String?): FinalStage

        fun updateTime(updateTime: String?): FinalStage

        fun build(): OrderTrackerResponse
    }

    private class Builder : FinalStage {
        private var id: String? = null
        private var status: OrderTrackerStatus? = null
        private var items: List<OrderTrackerItem>? = null
        private var links: List<LinkDescription>? = null
        private var createTime: String? = null
        private var updateTime: String? = null

        constructor()

        constructor(from: OrderTrackerResponse) {
            id = from.id
            status = from.status
            items = from.items
            links = from.links
            createTime = from.createTime
            updateTime = from.updateTime
        }

        override fun id(id: String?): Builder = apply { this.id = id }

        override fun status(status: OrderTrackerStatus?): Builder = apply { this.status = status }

        override fun items(items: List<OrderTrackerItem>?): Builder = apply { this.items = items }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

        override fun createTime(createTime: String?): Builder = apply {
            this.createTime = createTime
        }

        override fun updateTime(updateTime: String?): Builder = apply {
            this.updateTime = updateTime
        }

        override fun build(): OrderTrackerResponse =
            OrderTrackerResponse(
                id = id,
                status = status,
                items = items?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                createTime = createTime,
                updateTime = updateTime,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is OrderTrackerResponse &&
                id == other.id &&
                status == other.status &&
                items == other.items &&
                links == other.links &&
                createTime == other.createTime &&
                updateTime == other.updateTime)

    override fun hashCode(): Int = Objects.hash(id, status, items, links, createTime, updateTime)

    override fun toString(): String =
        "OrderTrackerResponse{id=$id, status=$status, items=$items, links=$links, createTime=$createTime, updateTime=$updateTime}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<OrderTrackerResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
