package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.ItemCategory
import java.net.URI
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The details for the items to be purchased. */
@Serializable(with = ItemRequest.Serializer::class)
@KeepGeneratedSerializer
class ItemRequest
private constructor(
    /** The item name or title. */
    @SerialName("name") @get:JvmName("name") val name: String,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("unit_amount") @get:JvmName("unitAmount") val unitAmount: Money,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("tax") @get:JvmName("tax") val tax: Money? = null,
    /** The item quantity. Must be a whole number. */
    @SerialName("quantity") @get:JvmName("quantity") val quantity: String,
    /**
     * This field supports up to 4000 characters, but any content beyond 2048 characters (including
     * spaces) will be truncated. The 2048 character limit is reflected in the response
     * representation of this field.
     */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /** The stock keeping unit (SKU) for the item. */
    @SerialName("sku") @get:JvmName("sku") val sku: String? = null,
    /** The URL to the item being purchased. Visible to buyer and used in buyer experiences. */
    @SerialName("url") @get:JvmName("url") val url: @Contextual URI? = null,
    /** The item category type. */
    @SerialName("category") @get:JvmName("category") val category: ItemCategory? = null,
    /**
     * The URL of the item's image. File type and size restrictions apply. An image that violates
     * these restrictions will not be honored.
     */
    @SerialName("image_url") @get:JvmName("imageUrl") val imageUrl: @Contextual URI? = null,
    /** The Universal Product Code of the item. */
    @SerialName("upc") @get:JvmName("upc") val upc: UniversalProductCode? = null,
    /**
     * Metadata for merchant-managed recurring billing plans. Valid only during the saved payment
     * method token or billing agreement creation.
     */
    @SerialName("billing_plan")
    @get:JvmName("billingPlan")
    val billingPlan: OrderBillingPlan? = null,
) : JsonSerializable {

    interface NameStage {
        fun name(name: String): UnitAmountStage
    }

    interface UnitAmountStage {
        fun unitAmount(unitAmount: Money): QuantityStage
    }

    interface QuantityStage {
        fun quantity(quantity: String): FinalStage
    }

    interface FinalStage {
        fun name(name: String): FinalStage

        fun unitAmount(unitAmount: Money): FinalStage

        fun tax(tax: Money?): FinalStage

        fun quantity(quantity: String): FinalStage

        fun description(description: String?): FinalStage

        fun sku(sku: String?): FinalStage

        fun url(url: URI?): FinalStage

        fun category(category: ItemCategory?): FinalStage

        fun imageUrl(imageUrl: URI?): FinalStage

        fun upc(upc: UniversalProductCode?): FinalStage

        fun billingPlan(billingPlan: OrderBillingPlan?): FinalStage

        fun build(): ItemRequest
    }

    private class Builder : NameStage, UnitAmountStage, QuantityStage, FinalStage {
        private var name: String? = null
        private var unitAmount: Money? = null
        private var tax: Money? = null
        private var quantity: String? = null
        private var description: String? = null
        private var sku: String? = null
        private var url: URI? = null
        private var category: ItemCategory? = null
        private var imageUrl: URI? = null
        private var upc: UniversalProductCode? = null
        private var billingPlan: OrderBillingPlan? = null

        constructor()

        constructor(from: ItemRequest) {
            name = from.name
            unitAmount = from.unitAmount
            tax = from.tax
            quantity = from.quantity
            description = from.description
            sku = from.sku
            url = from.url
            category = from.category
            imageUrl = from.imageUrl
            upc = from.upc
            billingPlan = from.billingPlan
        }

        override fun name(name: String): Builder = apply { this.name = name }

        override fun unitAmount(unitAmount: Money): Builder = apply { this.unitAmount = unitAmount }

        override fun tax(tax: Money?): Builder = apply { this.tax = tax }

        override fun quantity(quantity: String): Builder = apply { this.quantity = quantity }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun sku(sku: String?): Builder = apply { this.sku = sku }

        override fun url(url: URI?): Builder = apply { this.url = url }

        override fun category(category: ItemCategory?): Builder = apply { this.category = category }

        override fun imageUrl(imageUrl: URI?): Builder = apply { this.imageUrl = imageUrl }

        override fun upc(upc: UniversalProductCode?): Builder = apply { this.upc = upc }

        override fun billingPlan(billingPlan: OrderBillingPlan?): Builder = apply {
            this.billingPlan = billingPlan
        }

        override fun build(): ItemRequest =
            ItemRequest(
                name = checkNotNull(name) { "name is required" },
                unitAmount = checkNotNull(unitAmount) { "unitAmount is required" },
                tax = tax,
                quantity = checkNotNull(quantity) { "quantity is required" },
                description = description,
                sku = sku,
                url = url,
                category = category,
                imageUrl = imageUrl,
                upc = upc,
                billingPlan = billingPlan,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ItemRequest &&
                name == other.name &&
                unitAmount == other.unitAmount &&
                tax == other.tax &&
                quantity == other.quantity &&
                description == other.description &&
                sku == other.sku &&
                url == other.url &&
                category == other.category &&
                imageUrl == other.imageUrl &&
                upc == other.upc &&
                billingPlan == other.billingPlan)

    override fun hashCode(): Int =
        Objects.hash(
            name,
            unitAmount,
            tax,
            quantity,
            description,
            sku,
            url,
            category,
            imageUrl,
            upc,
            billingPlan,
        )

    override fun toString(): String =
        "ItemRequest{name=$name, unitAmount=$unitAmount, tax=$tax, quantity=$quantity, description=$description, sku=$sku, url=$url, category=$category, imageUrl=$imageUrl, upc=$upc, billingPlan=$billingPlan}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ItemRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): NameStage = Builder()
    }
}
