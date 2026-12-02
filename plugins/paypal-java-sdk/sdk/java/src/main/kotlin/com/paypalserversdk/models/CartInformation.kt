package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The cart information. */
@Serializable(with = CartInformation.Serializer::class)
@KeepGeneratedSerializer
class CartInformation
private constructor(
    /** An array of item details. */
    @SerialName("item_details")
    @get:JvmName("itemDetails")
    val itemDetails: List<ItemDetails>? = null,
    /** Indicates whether the item amount or the shipping amount already includes tax. */
    @SerialName("tax_inclusive")
    @EncodeDefault
    @get:JvmName("taxInclusive")
    val taxInclusive: Boolean = false,
    /** The ID of the invoice. Appears for only PayPal-generated invoices. */
    @SerialName("paypal_invoice_id")
    @get:JvmName("paypalInvoiceId")
    val paypalInvoiceId: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun itemDetails(itemDetails: List<ItemDetails>?): FinalStage

        fun taxInclusive(taxInclusive: Boolean): FinalStage

        fun paypalInvoiceId(paypalInvoiceId: String?): FinalStage

        fun build(): CartInformation
    }

    private class Builder : FinalStage {
        private var itemDetails: List<ItemDetails>? = null
        private var taxInclusive: Boolean = false
        private var paypalInvoiceId: String? = null

        constructor()

        constructor(from: CartInformation) {
            itemDetails = from.itemDetails
            taxInclusive = from.taxInclusive
            paypalInvoiceId = from.paypalInvoiceId
        }

        override fun itemDetails(itemDetails: List<ItemDetails>?): Builder = apply {
            this.itemDetails = itemDetails
        }

        override fun taxInclusive(taxInclusive: Boolean): Builder = apply {
            this.taxInclusive = taxInclusive
        }

        override fun paypalInvoiceId(paypalInvoiceId: String?): Builder = apply {
            this.paypalInvoiceId = paypalInvoiceId
        }

        override fun build(): CartInformation =
            CartInformation(
                itemDetails =
                    itemDetails?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                taxInclusive = taxInclusive,
                paypalInvoiceId = paypalInvoiceId,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CartInformation &&
                itemDetails == other.itemDetails &&
                taxInclusive == other.taxInclusive &&
                paypalInvoiceId == other.paypalInvoiceId)

    override fun hashCode(): Int = Objects.hash(itemDetails, taxInclusive, paypalInvoiceId)

    override fun toString(): String =
        "CartInformation{itemDetails=$itemDetails, taxInclusive=$taxInclusive, paypalInvoiceId=$paypalInvoiceId}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<CartInformation>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
