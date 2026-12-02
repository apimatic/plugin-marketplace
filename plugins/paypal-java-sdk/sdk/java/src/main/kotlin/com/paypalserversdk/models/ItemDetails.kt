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

/** The item details. */
@Serializable(with = ItemDetails.Serializer::class)
@KeepGeneratedSerializer
class ItemDetails
private constructor(
    /** An item code that identifies a merchant's goods or service. */
    @SerialName("item_code") @get:JvmName("itemCode") val itemCode: String? = null,
    /** The item name. */
    @SerialName("item_name") @get:JvmName("itemName") val itemName: String? = null,
    /** The item description. */
    @SerialName("item_description")
    @get:JvmName("itemDescription")
    val itemDescription: String? = null,
    /** The item options. Describes option choices on the purchase of the item in some detail. */
    @SerialName("item_options") @get:JvmName("itemOptions") val itemOptions: String? = null,
    /** The number of purchased units of goods or a service. */
    @SerialName("item_quantity") @get:JvmName("itemQuantity") val itemQuantity: String? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("item_unit_price")
    @get:JvmName("itemUnitPrice")
    val itemUnitPrice: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("item_amount")
    @get:JvmName("itemAmount")
    val itemAmount: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("discount_amount")
    @get:JvmName("discountAmount")
    val discountAmount: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("adjustment_amount")
    @get:JvmName("adjustmentAmount")
    val adjustmentAmount: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("gift_wrap_amount")
    @get:JvmName("giftWrapAmount")
    val giftWrapAmount: MoneyTransactionSearch? = null,
    /**
     * The percentage, as a fixed-point, signed decimal number. For example, define a 19.99%
     * interest rate as `19.99`.
     */
    @SerialName("tax_percentage") @get:JvmName("taxPercentage") val taxPercentage: String? = null,
    /** An array of tax amounts levied by a government on the purchase of goods or services. */
    @SerialName("tax_amounts") @get:JvmName("taxAmounts") val taxAmounts: List<TaxAmount>? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("basic_shipping_amount")
    @get:JvmName("basicShippingAmount")
    val basicShippingAmount: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("extra_shipping_amount")
    @get:JvmName("extraShippingAmount")
    val extraShippingAmount: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("handling_amount")
    @get:JvmName("handlingAmount")
    val handlingAmount: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("insurance_amount")
    @get:JvmName("insuranceAmount")
    val insuranceAmount: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("total_item_amount")
    @get:JvmName("totalItemAmount")
    val totalItemAmount: MoneyTransactionSearch? = null,
    /** The invoice number. An alphanumeric string that identifies a billing for a merchant. */
    @SerialName("invoice_number") @get:JvmName("invoiceNumber") val invoiceNumber: String? = null,
    /** An array of checkout options. Each option has a name and value. */
    @SerialName("checkout_options")
    @get:JvmName("checkoutOptions")
    val checkoutOptions: List<CheckoutOption>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun itemCode(itemCode: String?): FinalStage

        fun itemName(itemName: String?): FinalStage

        fun itemDescription(itemDescription: String?): FinalStage

        fun itemOptions(itemOptions: String?): FinalStage

        fun itemQuantity(itemQuantity: String?): FinalStage

        fun itemUnitPrice(itemUnitPrice: MoneyTransactionSearch?): FinalStage

        fun itemAmount(itemAmount: MoneyTransactionSearch?): FinalStage

        fun discountAmount(discountAmount: MoneyTransactionSearch?): FinalStage

        fun adjustmentAmount(adjustmentAmount: MoneyTransactionSearch?): FinalStage

        fun giftWrapAmount(giftWrapAmount: MoneyTransactionSearch?): FinalStage

        fun taxPercentage(taxPercentage: String?): FinalStage

        fun taxAmounts(taxAmounts: List<TaxAmount>?): FinalStage

        fun basicShippingAmount(basicShippingAmount: MoneyTransactionSearch?): FinalStage

        fun extraShippingAmount(extraShippingAmount: MoneyTransactionSearch?): FinalStage

        fun handlingAmount(handlingAmount: MoneyTransactionSearch?): FinalStage

        fun insuranceAmount(insuranceAmount: MoneyTransactionSearch?): FinalStage

        fun totalItemAmount(totalItemAmount: MoneyTransactionSearch?): FinalStage

        fun invoiceNumber(invoiceNumber: String?): FinalStage

        fun checkoutOptions(checkoutOptions: List<CheckoutOption>?): FinalStage

        fun build(): ItemDetails
    }

    private class Builder : FinalStage {
        private var itemCode: String? = null
        private var itemName: String? = null
        private var itemDescription: String? = null
        private var itemOptions: String? = null
        private var itemQuantity: String? = null
        private var itemUnitPrice: MoneyTransactionSearch? = null
        private var itemAmount: MoneyTransactionSearch? = null
        private var discountAmount: MoneyTransactionSearch? = null
        private var adjustmentAmount: MoneyTransactionSearch? = null
        private var giftWrapAmount: MoneyTransactionSearch? = null
        private var taxPercentage: String? = null
        private var taxAmounts: List<TaxAmount>? = null
        private var basicShippingAmount: MoneyTransactionSearch? = null
        private var extraShippingAmount: MoneyTransactionSearch? = null
        private var handlingAmount: MoneyTransactionSearch? = null
        private var insuranceAmount: MoneyTransactionSearch? = null
        private var totalItemAmount: MoneyTransactionSearch? = null
        private var invoiceNumber: String? = null
        private var checkoutOptions: List<CheckoutOption>? = null

        constructor()

        constructor(from: ItemDetails) {
            itemCode = from.itemCode
            itemName = from.itemName
            itemDescription = from.itemDescription
            itemOptions = from.itemOptions
            itemQuantity = from.itemQuantity
            itemUnitPrice = from.itemUnitPrice
            itemAmount = from.itemAmount
            discountAmount = from.discountAmount
            adjustmentAmount = from.adjustmentAmount
            giftWrapAmount = from.giftWrapAmount
            taxPercentage = from.taxPercentage
            taxAmounts = from.taxAmounts
            basicShippingAmount = from.basicShippingAmount
            extraShippingAmount = from.extraShippingAmount
            handlingAmount = from.handlingAmount
            insuranceAmount = from.insuranceAmount
            totalItemAmount = from.totalItemAmount
            invoiceNumber = from.invoiceNumber
            checkoutOptions = from.checkoutOptions
        }

        override fun itemCode(itemCode: String?): Builder = apply { this.itemCode = itemCode }

        override fun itemName(itemName: String?): Builder = apply { this.itemName = itemName }

        override fun itemDescription(itemDescription: String?): Builder = apply {
            this.itemDescription = itemDescription
        }

        override fun itemOptions(itemOptions: String?): Builder = apply {
            this.itemOptions = itemOptions
        }

        override fun itemQuantity(itemQuantity: String?): Builder = apply {
            this.itemQuantity = itemQuantity
        }

        override fun itemUnitPrice(itemUnitPrice: MoneyTransactionSearch?): Builder = apply {
            this.itemUnitPrice = itemUnitPrice
        }

        override fun itemAmount(itemAmount: MoneyTransactionSearch?): Builder = apply {
            this.itemAmount = itemAmount
        }

        override fun discountAmount(discountAmount: MoneyTransactionSearch?): Builder = apply {
            this.discountAmount = discountAmount
        }

        override fun adjustmentAmount(adjustmentAmount: MoneyTransactionSearch?): Builder = apply {
            this.adjustmentAmount = adjustmentAmount
        }

        override fun giftWrapAmount(giftWrapAmount: MoneyTransactionSearch?): Builder = apply {
            this.giftWrapAmount = giftWrapAmount
        }

        override fun taxPercentage(taxPercentage: String?): Builder = apply {
            this.taxPercentage = taxPercentage
        }

        override fun taxAmounts(taxAmounts: List<TaxAmount>?): Builder = apply {
            this.taxAmounts = taxAmounts
        }

        override fun basicShippingAmount(basicShippingAmount: MoneyTransactionSearch?): Builder =
            apply {
                this.basicShippingAmount = basicShippingAmount
            }

        override fun extraShippingAmount(extraShippingAmount: MoneyTransactionSearch?): Builder =
            apply {
                this.extraShippingAmount = extraShippingAmount
            }

        override fun handlingAmount(handlingAmount: MoneyTransactionSearch?): Builder = apply {
            this.handlingAmount = handlingAmount
        }

        override fun insuranceAmount(insuranceAmount: MoneyTransactionSearch?): Builder = apply {
            this.insuranceAmount = insuranceAmount
        }

        override fun totalItemAmount(totalItemAmount: MoneyTransactionSearch?): Builder = apply {
            this.totalItemAmount = totalItemAmount
        }

        override fun invoiceNumber(invoiceNumber: String?): Builder = apply {
            this.invoiceNumber = invoiceNumber
        }

        override fun checkoutOptions(checkoutOptions: List<CheckoutOption>?): Builder = apply {
            this.checkoutOptions = checkoutOptions
        }

        override fun build(): ItemDetails =
            ItemDetails(
                itemCode = itemCode,
                itemName = itemName,
                itemDescription = itemDescription,
                itemOptions = itemOptions,
                itemQuantity = itemQuantity,
                itemUnitPrice = itemUnitPrice,
                itemAmount = itemAmount,
                discountAmount = discountAmount,
                adjustmentAmount = adjustmentAmount,
                giftWrapAmount = giftWrapAmount,
                taxPercentage = taxPercentage,
                taxAmounts =
                    taxAmounts?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                basicShippingAmount = basicShippingAmount,
                extraShippingAmount = extraShippingAmount,
                handlingAmount = handlingAmount,
                insuranceAmount = insuranceAmount,
                totalItemAmount = totalItemAmount,
                invoiceNumber = invoiceNumber,
                checkoutOptions =
                    checkoutOptions?.let { items ->
                        Collections.unmodifiableList(ArrayList(items))
                    },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ItemDetails &&
                itemCode == other.itemCode &&
                itemName == other.itemName &&
                itemDescription == other.itemDescription &&
                itemOptions == other.itemOptions &&
                itemQuantity == other.itemQuantity &&
                itemUnitPrice == other.itemUnitPrice &&
                itemAmount == other.itemAmount &&
                discountAmount == other.discountAmount &&
                adjustmentAmount == other.adjustmentAmount &&
                giftWrapAmount == other.giftWrapAmount &&
                taxPercentage == other.taxPercentage &&
                taxAmounts == other.taxAmounts &&
                basicShippingAmount == other.basicShippingAmount &&
                extraShippingAmount == other.extraShippingAmount &&
                handlingAmount == other.handlingAmount &&
                insuranceAmount == other.insuranceAmount &&
                totalItemAmount == other.totalItemAmount &&
                invoiceNumber == other.invoiceNumber &&
                checkoutOptions == other.checkoutOptions)

    override fun hashCode(): Int =
        Objects.hash(
            itemCode,
            itemName,
            itemDescription,
            itemOptions,
            itemQuantity,
            itemUnitPrice,
            itemAmount,
            discountAmount,
            adjustmentAmount,
            giftWrapAmount,
            taxPercentage,
            taxAmounts,
            basicShippingAmount,
            extraShippingAmount,
            handlingAmount,
            insuranceAmount,
            totalItemAmount,
            invoiceNumber,
            checkoutOptions,
        )

    override fun toString(): String =
        "ItemDetails{itemCode=$itemCode, itemName=$itemName, itemDescription=$itemDescription, itemOptions=$itemOptions, itemQuantity=$itemQuantity, itemUnitPrice=$itemUnitPrice, itemAmount=$itemAmount, discountAmount=$discountAmount, adjustmentAmount=$adjustmentAmount, giftWrapAmount=$giftWrapAmount, taxPercentage=$taxPercentage, taxAmounts=$taxAmounts, basicShippingAmount=$basicShippingAmount, extraShippingAmount=$extraShippingAmount, handlingAmount=$handlingAmount, insuranceAmount=$insuranceAmount, totalItemAmount=$totalItemAmount, invoiceNumber=$invoiceNumber, checkoutOptions=$checkoutOptions}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<ItemDetails>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
