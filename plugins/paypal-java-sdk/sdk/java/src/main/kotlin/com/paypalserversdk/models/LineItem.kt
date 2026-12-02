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

/**
 * The line items for this purchase. If your merchant account has been configured for Level 3
 * processing this field will be passed to the processor on your behalf.
 */
@Serializable(with = LineItem.Serializer::class)
@KeepGeneratedSerializer
class LineItem
private constructor(
    /** The item name or title. */
    @SerialName("name") @get:JvmName("name") val name: String,
    /** The item quantity. Must be a whole number. */
    @SerialName("quantity") @get:JvmName("quantity") val quantity: String,
    /** The detailed item description. */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /** The stock keeping unit (SKU) for the item. */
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
    /**
     * Metadata for merchant-managed recurring billing plans. Valid only during the saved payment
     * method token or billing agreement creation.
     */
    @SerialName("billing_plan")
    @get:JvmName("billingPlan")
    val billingPlan: OrderBillingPlan? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("unit_amount") @get:JvmName("unitAmount") val unitAmount: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("tax") @get:JvmName("tax") val tax: Money? = null,
    /**
     * Code used to classify items purchased and track the total amount spent across various
     * categories of products and services. Different corporate purchasing organizations may use
     * different standards, but the United Nations Standard Products and Services Code (UNSPSC) is
     * frequently used.
     */
    @SerialName("commodity_code") @get:JvmName("commodityCode") val commodityCode: String? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("discount_amount") @get:JvmName("discountAmount") val discountAmount: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("total_amount") @get:JvmName("totalAmount") val totalAmount: Money? = null,
    /**
     * Unit of measure is a standard used to express the magnitude of a quantity in international
     * trade. Most commonly used (but not limited to) examples are: Acre (ACR), Ampere (AMP),
     * Centigram (CGM), Centimetre (CMT), Cubic inch (INQ), Cubic metre (MTQ), Fluid ounce (OZA),
     * Foot (FOT), Hour (HUR), Item (ITM), Kilogram (KGM), Kilometre (KMT), Kilowatt (KWT), Liquid
     * gallon (GLL), Liter (LTR), Pounds (LBS), Square foot (FTK).
     */
    @SerialName("unit_of_measure") @get:JvmName("unitOfMeasure") val unitOfMeasure: String? = null,
) : JsonSerializable {

    interface NameStage {
        fun name(name: String): QuantityStage
    }

    interface QuantityStage {
        fun quantity(quantity: String): FinalStage
    }

    interface FinalStage {
        fun name(name: String): FinalStage

        fun quantity(quantity: String): FinalStage

        fun description(description: String?): FinalStage

        fun sku(sku: String?): FinalStage

        fun url(url: URI?): FinalStage

        fun imageUrl(imageUrl: URI?): FinalStage

        fun upc(upc: UniversalProductCode?): FinalStage

        fun billingPlan(billingPlan: OrderBillingPlan?): FinalStage

        fun unitAmount(unitAmount: Money?): FinalStage

        fun tax(tax: Money?): FinalStage

        fun commodityCode(commodityCode: String?): FinalStage

        fun discountAmount(discountAmount: Money?): FinalStage

        fun totalAmount(totalAmount: Money?): FinalStage

        fun unitOfMeasure(unitOfMeasure: String?): FinalStage

        fun build(): LineItem
    }

    private class Builder : NameStage, QuantityStage, FinalStage {
        private var name: String? = null
        private var quantity: String? = null
        private var description: String? = null
        private var sku: String? = null
        private var url: URI? = null
        private var imageUrl: URI? = null
        private var upc: UniversalProductCode? = null
        private var billingPlan: OrderBillingPlan? = null
        private var unitAmount: Money? = null
        private var tax: Money? = null
        private var commodityCode: String? = null
        private var discountAmount: Money? = null
        private var totalAmount: Money? = null
        private var unitOfMeasure: String? = null

        constructor()

        constructor(from: LineItem) {
            name = from.name
            quantity = from.quantity
            description = from.description
            sku = from.sku
            url = from.url
            imageUrl = from.imageUrl
            upc = from.upc
            billingPlan = from.billingPlan
            unitAmount = from.unitAmount
            tax = from.tax
            commodityCode = from.commodityCode
            discountAmount = from.discountAmount
            totalAmount = from.totalAmount
            unitOfMeasure = from.unitOfMeasure
        }

        override fun name(name: String): Builder = apply { this.name = name }

        override fun quantity(quantity: String): Builder = apply { this.quantity = quantity }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun sku(sku: String?): Builder = apply { this.sku = sku }

        override fun url(url: URI?): Builder = apply { this.url = url }

        override fun imageUrl(imageUrl: URI?): Builder = apply { this.imageUrl = imageUrl }

        override fun upc(upc: UniversalProductCode?): Builder = apply { this.upc = upc }

        override fun billingPlan(billingPlan: OrderBillingPlan?): Builder = apply {
            this.billingPlan = billingPlan
        }

        override fun unitAmount(unitAmount: Money?): Builder = apply {
            this.unitAmount = unitAmount
        }

        override fun tax(tax: Money?): Builder = apply { this.tax = tax }

        override fun commodityCode(commodityCode: String?): Builder = apply {
            this.commodityCode = commodityCode
        }

        override fun discountAmount(discountAmount: Money?): Builder = apply {
            this.discountAmount = discountAmount
        }

        override fun totalAmount(totalAmount: Money?): Builder = apply {
            this.totalAmount = totalAmount
        }

        override fun unitOfMeasure(unitOfMeasure: String?): Builder = apply {
            this.unitOfMeasure = unitOfMeasure
        }

        override fun build(): LineItem =
            LineItem(
                name = checkNotNull(name) { "name is required" },
                quantity = checkNotNull(quantity) { "quantity is required" },
                description = description,
                sku = sku,
                url = url,
                imageUrl = imageUrl,
                upc = upc,
                billingPlan = billingPlan,
                unitAmount = unitAmount,
                tax = tax,
                commodityCode = commodityCode,
                discountAmount = discountAmount,
                totalAmount = totalAmount,
                unitOfMeasure = unitOfMeasure,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is LineItem &&
                name == other.name &&
                quantity == other.quantity &&
                description == other.description &&
                sku == other.sku &&
                url == other.url &&
                imageUrl == other.imageUrl &&
                upc == other.upc &&
                billingPlan == other.billingPlan &&
                unitAmount == other.unitAmount &&
                tax == other.tax &&
                commodityCode == other.commodityCode &&
                discountAmount == other.discountAmount &&
                totalAmount == other.totalAmount &&
                unitOfMeasure == other.unitOfMeasure)

    override fun hashCode(): Int =
        Objects.hash(
            name,
            quantity,
            description,
            sku,
            url,
            imageUrl,
            upc,
            billingPlan,
            unitAmount,
            tax,
            commodityCode,
            discountAmount,
            totalAmount,
            unitOfMeasure,
        )

    override fun toString(): String =
        "LineItem{name=$name, quantity=$quantity, description=$description, sku=$sku, url=$url, imageUrl=$imageUrl, upc=$upc, billingPlan=$billingPlan, unitAmount=$unitAmount, tax=$tax, commodityCode=$commodityCode, discountAmount=$discountAmount, totalAmount=$totalAmount, unitOfMeasure=$unitOfMeasure}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<LineItem>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): NameStage = Builder()
    }
}
