package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * The breakdown of the amount. Breakdown provides details such as total item amount, total tax
 * amount, shipping, handling, insurance, and discounts, if any.
 */
@Serializable(with = AmountBreakdown.Serializer::class)
@KeepGeneratedSerializer
class AmountBreakdown
private constructor(
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("item_total") @get:JvmName("itemTotal") val itemTotal: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("shipping") @get:JvmName("shipping") val shipping: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("handling") @get:JvmName("handling") val handling: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("tax_total") @get:JvmName("taxTotal") val taxTotal: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("insurance") @get:JvmName("insurance") val insurance: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("shipping_discount")
    @get:JvmName("shippingDiscount")
    val shippingDiscount: Money? = null,
    /**
     * The discount amount and currency code. For list of supported currencies and decimal
     * precision, see the PayPal REST APIs Currency Codes.
     */
    @SerialName("discount") @get:JvmName("discount") val discount: Money? = null,
) : JsonSerializable {

    interface FinalStage {
        fun itemTotal(itemTotal: Money?): FinalStage

        fun shipping(shipping: Money?): FinalStage

        fun handling(handling: Money?): FinalStage

        fun taxTotal(taxTotal: Money?): FinalStage

        fun insurance(insurance: Money?): FinalStage

        fun shippingDiscount(shippingDiscount: Money?): FinalStage

        fun discount(discount: Money?): FinalStage

        fun build(): AmountBreakdown
    }

    private class Builder : FinalStage {
        private var itemTotal: Money? = null
        private var shipping: Money? = null
        private var handling: Money? = null
        private var taxTotal: Money? = null
        private var insurance: Money? = null
        private var shippingDiscount: Money? = null
        private var discount: Money? = null

        constructor()

        constructor(from: AmountBreakdown) {
            itemTotal = from.itemTotal
            shipping = from.shipping
            handling = from.handling
            taxTotal = from.taxTotal
            insurance = from.insurance
            shippingDiscount = from.shippingDiscount
            discount = from.discount
        }

        override fun itemTotal(itemTotal: Money?): Builder = apply { this.itemTotal = itemTotal }

        override fun shipping(shipping: Money?): Builder = apply { this.shipping = shipping }

        override fun handling(handling: Money?): Builder = apply { this.handling = handling }

        override fun taxTotal(taxTotal: Money?): Builder = apply { this.taxTotal = taxTotal }

        override fun insurance(insurance: Money?): Builder = apply { this.insurance = insurance }

        override fun shippingDiscount(shippingDiscount: Money?): Builder = apply {
            this.shippingDiscount = shippingDiscount
        }

        override fun discount(discount: Money?): Builder = apply { this.discount = discount }

        override fun build(): AmountBreakdown =
            AmountBreakdown(
                itemTotal = itemTotal,
                shipping = shipping,
                handling = handling,
                taxTotal = taxTotal,
                insurance = insurance,
                shippingDiscount = shippingDiscount,
                discount = discount,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is AmountBreakdown &&
                itemTotal == other.itemTotal &&
                shipping == other.shipping &&
                handling == other.handling &&
                taxTotal == other.taxTotal &&
                insurance == other.insurance &&
                shippingDiscount == other.shippingDiscount &&
                discount == other.discount)

    override fun hashCode(): Int =
        Objects.hash(itemTotal, shipping, handling, taxTotal, insurance, shippingDiscount, discount)

    override fun toString(): String =
        "AmountBreakdown{itemTotal=$itemTotal, shipping=$shipping, handling=$handling, taxTotal=$taxTotal, insurance=$insurance, shippingDiscount=$shippingDiscount, discount=$discount}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<AmountBreakdown>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
