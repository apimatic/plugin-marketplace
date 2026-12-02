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

/** The purchase unit request. Includes required information for the payment contract. */
@Serializable(with = PurchaseUnitRequest.Serializer::class)
@KeepGeneratedSerializer
class PurchaseUnitRequest
private constructor(
    /**
     * The API caller-provided external ID for the purchase unit. Required for multiple purchase
     * units when you must update the order through `PATCH`. If you omit this value and the order
     * contains only one purchase unit, PayPal sets this value to `default`.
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
    @SerialName("amount") @get:JvmName("amount") val amount: AmountWithBreakdown,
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
    /**
     * This field supports up to 3,000 characters, but any content beyond 127 characters (including
     * spaces) will be truncated. The 127 character limit is reflected in the response
     * representation of this field. The purchase description. The maximum length of the character
     * is dependent on the type of characters used. The character length is specified assuming a US
     * ASCII character. Depending on type of character; (e.g. accented character, Japanese
     * characters) the number of characters that that can be specified as input might not equal the
     * permissible max length.
     */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /**
     * The API caller-provided external ID. Used to reconcile client transactions with PayPal
     * transactions. Appears in transaction and settlement reports but is not visible to the payer.
     */
    @SerialName("custom_id") @get:JvmName("customId") val customId: String? = null,
    /**
     * The API caller-provided external invoice number for this order. Appears in both the payer's
     * transaction history and the emails that the payer receives. invoice_id values are required to
     * be unique within each merchant account by default. Although the uniqueness validation is
     * configurable, disabling this behavior will remove the account's ability to use invoice_id in
     * other APIs as an identifier. It is highly recommended to keep a unique invoice_id for each
     * Order.
     */
    @SerialName("invoice_id") @get:JvmName("invoiceId") val invoiceId: String? = null,
    /**
     * This field supports up to 127 characters, but any content beyond 22 characters (including
     * spaces) will be truncated. The 22 character limit is reflected in the response representation
     * of this field. The soft descriptor is the dynamic text used to construct the statement
     * descriptor that appears on a payer's card statement. If an Order is paid using the "PayPal
     * Wallet", the statement descriptor will appear in following format on the payer's card
     * statement: PAYPAL_prefix+(space)+merchant_descriptor+(space)+ soft_descriptor Note: The
     * merchant descriptor is the descriptor of the merchant’s payment receiving preferences which
     * can be seen by logging into the merchant account
     * https://www.sandbox.paypal.com/businessprofile/settings/info/edit The PAYPAL prefix uses 8
     * characters. Only the first 22 characters will be displayed in the statement. For example, if:
     * The PayPal prefix toggle is PAYPAL *. The merchant descriptor in the profile is Janes Gift.
     * The soft descriptor is 800-123-1234. Then, the statement descriptor on the card is PAYPAL *
     * Janes Gift 80.
     */
    @SerialName("soft_descriptor")
    @get:JvmName("softDescriptor")
    val softDescriptor: String? = null,
    /** An array of items that the customer purchases from the merchant. */
    @SerialName("items") @get:JvmName("items") val items: List<ItemRequest>? = null,
    /** The shipping details. */
    @SerialName("shipping") @get:JvmName("shipping") val shipping: ShippingDetailsOrders? = null,
    /**
     * Supplementary data about a payment. This object passes information that can be used to
     * improve risk assessments and processing costs, for example, by providing Level 2 and Level 3
     * payment data.
     */
    @SerialName("supplementary_data")
    @get:JvmName("supplementaryData")
    val supplementaryData: SupplementaryData? = null,
) : JsonSerializable {

    interface AmountStage {
        fun amount(amount: AmountWithBreakdown): FinalStage
    }

    interface FinalStage {
        fun referenceId(referenceId: String?): FinalStage

        fun amount(amount: AmountWithBreakdown): FinalStage

        fun payee(payee: PayeeBase?): FinalStage

        fun paymentInstruction(paymentInstruction: PaymentInstruction?): FinalStage

        fun description(description: String?): FinalStage

        fun customId(customId: String?): FinalStage

        fun invoiceId(invoiceId: String?): FinalStage

        fun softDescriptor(softDescriptor: String?): FinalStage

        fun items(items: List<ItemRequest>?): FinalStage

        fun shipping(shipping: ShippingDetailsOrders?): FinalStage

        fun supplementaryData(supplementaryData: SupplementaryData?): FinalStage

        fun build(): PurchaseUnitRequest
    }

    private class Builder : AmountStage, FinalStage {
        private var referenceId: String? = null
        private var amount: AmountWithBreakdown? = null
        private var payee: PayeeBase? = null
        private var paymentInstruction: PaymentInstruction? = null
        private var description: String? = null
        private var customId: String? = null
        private var invoiceId: String? = null
        private var softDescriptor: String? = null
        private var items: List<ItemRequest>? = null
        private var shipping: ShippingDetailsOrders? = null
        private var supplementaryData: SupplementaryData? = null

        constructor()

        constructor(from: PurchaseUnitRequest) {
            referenceId = from.referenceId
            amount = from.amount
            payee = from.payee
            paymentInstruction = from.paymentInstruction
            description = from.description
            customId = from.customId
            invoiceId = from.invoiceId
            softDescriptor = from.softDescriptor
            items = from.items
            shipping = from.shipping
            supplementaryData = from.supplementaryData
        }

        override fun referenceId(referenceId: String?): Builder = apply {
            this.referenceId = referenceId
        }

        override fun amount(amount: AmountWithBreakdown): Builder = apply { this.amount = amount }

        override fun payee(payee: PayeeBase?): Builder = apply { this.payee = payee }

        override fun paymentInstruction(paymentInstruction: PaymentInstruction?): Builder = apply {
            this.paymentInstruction = paymentInstruction
        }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun customId(customId: String?): Builder = apply { this.customId = customId }

        override fun invoiceId(invoiceId: String?): Builder = apply { this.invoiceId = invoiceId }

        override fun softDescriptor(softDescriptor: String?): Builder = apply {
            this.softDescriptor = softDescriptor
        }

        override fun items(items: List<ItemRequest>?): Builder = apply { this.items = items }

        override fun shipping(shipping: ShippingDetailsOrders?): Builder = apply {
            this.shipping = shipping
        }

        override fun supplementaryData(supplementaryData: SupplementaryData?): Builder = apply {
            this.supplementaryData = supplementaryData
        }

        override fun build(): PurchaseUnitRequest =
            PurchaseUnitRequest(
                referenceId = referenceId,
                amount = checkNotNull(amount) { "amount is required" },
                payee = payee,
                paymentInstruction = paymentInstruction,
                description = description,
                customId = customId,
                invoiceId = invoiceId,
                softDescriptor = softDescriptor,
                items = items?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                shipping = shipping,
                supplementaryData = supplementaryData,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PurchaseUnitRequest &&
                referenceId == other.referenceId &&
                amount == other.amount &&
                payee == other.payee &&
                paymentInstruction == other.paymentInstruction &&
                description == other.description &&
                customId == other.customId &&
                invoiceId == other.invoiceId &&
                softDescriptor == other.softDescriptor &&
                items == other.items &&
                shipping == other.shipping &&
                supplementaryData == other.supplementaryData)

    override fun hashCode(): Int =
        Objects.hash(
            referenceId,
            amount,
            payee,
            paymentInstruction,
            description,
            customId,
            invoiceId,
            softDescriptor,
            items,
            shipping,
            supplementaryData,
        )

    override fun toString(): String =
        "PurchaseUnitRequest{referenceId=$referenceId, amount=$amount, payee=$payee, paymentInstruction=$paymentInstruction, description=$description, customId=$customId, invoiceId=$invoiceId, softDescriptor=$softDescriptor, items=$items, shipping=$shipping, supplementaryData=$supplementaryData}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<PurchaseUnitRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): AmountStage = Builder()
    }
}
