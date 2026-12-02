package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.net.URI
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The details of the items in the shipment. */
@Serializable(with = OrderTrackerItem.Serializer::class)
@KeepGeneratedSerializer
class OrderTrackerItem
private constructor(
    /** The item name or title. */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    /** The item quantity. Must be a whole number. */
    @SerialName("quantity") @get:JvmName("quantity") val quantity: String? = null,
    /** The stock keeping unit (SKU) for the item. This can contain unicode characters. */
    @SerialName("sku") @get:JvmName("sku") val sku: String? = null,
    /** The URL to the item being purchased. Visible to buyer and used in buyer experiences. */
    @SerialName("url") @get:JvmName("url") val url: @Contextual URI? = null,
    /**
     * The URL of the item's image. File type and size restrictions apply. An image that violates
     * these restrictions will not be honored.
     */
    @SerialName("image_url") @get:JvmName("imageUrl") val imageUrl: @Contextual URI? = null,
    /** The Universal Product Code of the item. */
    @SerialName("upc") @get:JvmName("upc") val upc: UniversalProductCode? = null,
) : JsonSerializable {

    interface FinalStage {
        fun name(name: String?): FinalStage

        fun quantity(quantity: String?): FinalStage

        fun sku(sku: String?): FinalStage

        fun url(url: URI?): FinalStage

        fun imageUrl(imageUrl: URI?): FinalStage

        fun upc(upc: UniversalProductCode?): FinalStage

        fun build(): OrderTrackerItem
    }

    private class Builder : FinalStage {
        private var name: String? = null
        private var quantity: String? = null
        private var sku: String? = null
        private var url: URI? = null
        private var imageUrl: URI? = null
        private var upc: UniversalProductCode? = null

        constructor()

        constructor(from: OrderTrackerItem) {
            name = from.name
            quantity = from.quantity
            sku = from.sku
            url = from.url
            imageUrl = from.imageUrl
            upc = from.upc
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun quantity(quantity: String?): Builder = apply { this.quantity = quantity }

        override fun sku(sku: String?): Builder = apply { this.sku = sku }

        override fun url(url: URI?): Builder = apply { this.url = url }

        override fun imageUrl(imageUrl: URI?): Builder = apply { this.imageUrl = imageUrl }

        override fun upc(upc: UniversalProductCode?): Builder = apply { this.upc = upc }

        override fun build(): OrderTrackerItem =
            OrderTrackerItem(
                name = name,
                quantity = quantity,
                sku = sku,
                url = url,
                imageUrl = imageUrl,
                upc = upc,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is OrderTrackerItem &&
                name == other.name &&
                quantity == other.quantity &&
                sku == other.sku &&
                url == other.url &&
                imageUrl == other.imageUrl &&
                upc == other.upc)

    override fun hashCode(): Int = Objects.hash(name, quantity, sku, url, imageUrl, upc)

    override fun toString(): String =
        "OrderTrackerItem{name=$name, quantity=$quantity, sku=$sku, url=$url, imageUrl=$imageUrl, upc=$upc}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<OrderTrackerItem>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
