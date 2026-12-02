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

/** The purchase unit details. Used to capture required information for the payment contract. */
@Serializable(with = PurchaseUnit.Serializer::class)
@KeepGeneratedSerializer
class PurchaseUnit
private constructor(
    /**
     * The API caller-provided external ID for the purchase unit. Required for multiple purchase
     * units when you must update the order through `PATCH`. If you omit this value and the order
     * contains only one purchase unit, PayPal sets this value to `default`. Note: If there are
     * multiple purchase units, reference_id is required for each purchase unit.
     */
    @SerialName("reference_id") @get:JvmName("referenceId") val referenceId: String? = null,
    /**
     * The total order amount with an optional breakdown that provides details, such as the total
     * item amount, total tax amount, shipping, handling, insurance, and discounts, if any. If you
     * specify `amount.breakdown`, the amount equals `item_total` plus `tax_total` plus `shipping`
     * plus `handling` plus `insurance` minus `shipping_discount` minus discount. The amount must be
     * a positive number. For listed of supported currencies and decimal precision, see the PayPal
     * REST APIs Currency Codes.
     */
    @SerialName("amount") @get:JvmName("amount") val amount: AmountWithBreakdown? = null,
    /**
     * The merchant who receives the funds and fulfills the order. The merchant is also known as the
     * payee.
     */
    @SerialName("payee") @get:JvmName("payee") val payee: PayeeBase? = null,
    /**
     * Any additional payment instructions to be consider during payment processing. This processing
     * instruction is applicable for Capturing an order or Authorizing an Order.
     */
    @SerialName("payment_instruction")
    @get:JvmName("paymentInstruction")
    val paymentInstruction: PaymentInstruction? = null,
    /** The purchase description. */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /**
     * The API caller-provided external ID. Used to reconcile API caller-initiated transactions with
     * PayPal transactions. Appears in transaction and settlement reports.
     */
    @SerialName("custom_id") @get:JvmName("customId") val customId: String? = null,
    /** The API caller-provided external invoice ID for this order. */
    @SerialName("invoice_id") @get:JvmName("invoiceId") val invoiceId: String? = null,
    /**
     * The PayPal-generated ID for the purchase unit. This ID appears in both the payer's
     * transaction history and the emails that the payer receives. In addition, this ID is available
     * in transaction and settlement reports that merchants and API callers can use to reconcile
     * transactions. This ID is only available when an order is saved by calling
     * v2/checkout/orders/id/save.
     */
    @SerialName("id") @get:JvmName("id") val id: String? = null,
    /**
     * The payment descriptor on account transactions on the customer's credit card statement, that
     * PayPal sends to processors. The maximum length of the soft descriptor information that you
     * can pass in the API field is 22 characters, in the following format:22 - len(PAYPAL * (8)) -
     * len(Descriptor in Payment Receiving Preferences of Merchant account + 1)The PAYPAL prefix
     * uses 8 characters. The soft descriptor supports the following ASCII characters: Alphanumeric
     * characters Dashes Asterisks Periods (.) Spaces For Wallet payments marketplace integrations:
     * The merchant descriptor in the Payment Receiving Preferences must be the marketplace name.
     * You can't use the remaining space to show the customer service number. The remaining spaces
     * can be a combination of seller name and country. For unbranded payments (Direct Card)
     * marketplace integrations, use a combination of the seller name and phone number.
     */
    @SerialName("soft_descriptor")
    @get:JvmName("softDescriptor")
    val softDescriptor: String? = null,
    /** An array of items that the customer purchases from the merchant. */
    @SerialName("items") @get:JvmName("items") val items: List<Item>? = null,
    /** The order shipping details. */
    @SerialName("shipping")
    @get:JvmName("shipping")
    val shipping: ShippingWithTrackingDetails? = null,
    /**
     * Supplementary data about a payment. This object passes information that can be used to
     * improve risk assessments and processing costs, for example, by providing Level 2 and Level 3
     * payment data.
     */
    @SerialName("supplementary_data")
    @get:JvmName("supplementaryData")
    val supplementaryData: SupplementaryData? = null,
    /**
     * The collection of payments, or transactions, for a purchase unit in an order. For example,
     * authorized payments, captured payments, and refunds.
     */
    @SerialName("payments") @get:JvmName("payments") val payments: PaymentCollection? = null,
    /**
     * The error reason code and description that are the reason for the most recent order decline.
     */
    @SerialName("most_recent_errors")
    @get:JvmName("mostRecentErrors")
    val mostRecentErrors: List<JsonElement>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun referenceId(referenceId: String?): FinalStage

        fun amount(amount: AmountWithBreakdown?): FinalStage

        fun payee(payee: PayeeBase?): FinalStage

        fun paymentInstruction(paymentInstruction: PaymentInstruction?): FinalStage

        fun description(description: String?): FinalStage

        fun customId(customId: String?): FinalStage

        fun invoiceId(invoiceId: String?): FinalStage

        fun id(id: String?): FinalStage

        fun softDescriptor(softDescriptor: String?): FinalStage

        fun items(items: List<Item>?): FinalStage

        fun shipping(shipping: ShippingWithTrackingDetails?): FinalStage

        fun supplementaryData(supplementaryData: SupplementaryData?): FinalStage

        fun payments(payments: PaymentCollection?): FinalStage

        fun mostRecentErrors(mostRecentErrors: List<JsonElement>?): FinalStage

        fun build(): PurchaseUnit
    }

    private class Builder : FinalStage {
        private var referenceId: String? = null
        private var amount: AmountWithBreakdown? = null
        private var payee: PayeeBase? = null
        private var paymentInstruction: PaymentInstruction? = null
        private var description: String? = null
        private var customId: String? = null
        private var invoiceId: String? = null
        private var id: String? = null
        private var softDescriptor: String? = null
        private var items: List<Item>? = null
        private var shipping: ShippingWithTrackingDetails? = null
        private var supplementaryData: SupplementaryData? = null
        private var payments: PaymentCollection? = null
        private var mostRecentErrors: List<JsonElement>? = null

        constructor()

        constructor(from: PurchaseUnit) {
            referenceId = from.referenceId
            amount = from.amount
            payee = from.payee
            paymentInstruction = from.paymentInstruction
            description = from.description
            customId = from.customId
            invoiceId = from.invoiceId
            id = from.id
            softDescriptor = from.softDescriptor
            items = from.items
            shipping = from.shipping
            supplementaryData = from.supplementaryData
            payments = from.payments
            mostRecentErrors = from.mostRecentErrors
        }

        override fun referenceId(referenceId: String?): Builder = apply {
            this.referenceId = referenceId
        }

        override fun amount(amount: AmountWithBreakdown?): Builder = apply { this.amount = amount }

        override fun payee(payee: PayeeBase?): Builder = apply { this.payee = payee }

        override fun paymentInstruction(paymentInstruction: PaymentInstruction?): Builder = apply {
            this.paymentInstruction = paymentInstruction
        }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun customId(customId: String?): Builder = apply { this.customId = customId }

        override fun invoiceId(invoiceId: String?): Builder = apply { this.invoiceId = invoiceId }

        override fun id(id: String?): Builder = apply { this.id = id }

        override fun softDescriptor(softDescriptor: String?): Builder = apply {
            this.softDescriptor = softDescriptor
        }

        override fun items(items: List<Item>?): Builder = apply { this.items = items }

        override fun shipping(shipping: ShippingWithTrackingDetails?): Builder = apply {
            this.shipping = shipping
        }

        override fun supplementaryData(supplementaryData: SupplementaryData?): Builder = apply {
            this.supplementaryData = supplementaryData
        }

        override fun payments(payments: PaymentCollection?): Builder = apply {
            this.payments = payments
        }

        override fun mostRecentErrors(mostRecentErrors: List<JsonElement>?): Builder = apply {
            this.mostRecentErrors = mostRecentErrors
        }

        override fun build(): PurchaseUnit =
            PurchaseUnit(
                referenceId = referenceId,
                amount = amount,
                payee = payee,
                paymentInstruction = paymentInstruction,
                description = description,
                customId = customId,
                invoiceId = invoiceId,
                id = id,
                softDescriptor = softDescriptor,
                items = items?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                shipping = shipping,
                supplementaryData = supplementaryData,
                payments = payments,
                mostRecentErrors =
                    mostRecentErrors?.let { items ->
                        Collections.unmodifiableList(ArrayList(items))
                    },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PurchaseUnit &&
                referenceId == other.referenceId &&
                amount == other.amount &&
                payee == other.payee &&
                paymentInstruction == other.paymentInstruction &&
                description == other.description &&
                customId == other.customId &&
                invoiceId == other.invoiceId &&
                id == other.id &&
                softDescriptor == other.softDescriptor &&
                items == other.items &&
                shipping == other.shipping &&
                supplementaryData == other.supplementaryData &&
                payments == other.payments &&
                mostRecentErrors == other.mostRecentErrors)

    override fun hashCode(): Int =
        Objects.hash(
            referenceId,
            amount,
            payee,
            paymentInstruction,
            description,
            customId,
            invoiceId,
            id,
            softDescriptor,
            items,
            shipping,
            supplementaryData,
            payments,
            mostRecentErrors,
        )

    override fun toString(): String =
        "PurchaseUnit{referenceId=$referenceId, amount=$amount, payee=$payee, paymentInstruction=$paymentInstruction, description=$description, customId=$customId, invoiceId=$invoiceId, id=$id, softDescriptor=$softDescriptor, items=$items, shipping=$shipping, supplementaryData=$supplementaryData, payments=$payments, mostRecentErrors=$mostRecentErrors}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<PurchaseUnit>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
