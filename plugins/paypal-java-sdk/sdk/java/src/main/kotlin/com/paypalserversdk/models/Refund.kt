package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.RefundStatus
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The refund information. */
@Serializable(with = Refund.Serializer::class)
@KeepGeneratedSerializer
class Refund
private constructor(
    /** The status of the refund. */
    @SerialName("status") @get:JvmName("status") val status: RefundStatus? = null,
    /** The details of the refund status. */
    @SerialName("status_details")
    @get:JvmName("statusDetails")
    val statusDetails: RefundStatusDetails? = null,
    /** The PayPal-generated ID for the refund. */
    @SerialName("id") @get:JvmName("id") val id: String? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("amount") @get:JvmName("amount") val amount: Money? = null,
    /**
     * The API caller-provided external invoice number for this order. Appears in both the payer's
     * transaction history and the emails that the payer receives.
     */
    @SerialName("invoice_id") @get:JvmName("invoiceId") val invoiceId: String? = null,
    /**
     * The API caller-provided external ID. Used to reconcile API caller-initiated transactions with
     * PayPal transactions. Appears in transaction and settlement reports.
     */
    @SerialName("custom_id") @get:JvmName("customId") val customId: String? = null,
    /**
     * Reference ID issued for the card transaction. This ID can be used to track the transaction
     * across processors, card brands and issuing banks.
     */
    @SerialName("acquirer_reference_number")
    @get:JvmName("acquirerReferenceNumber")
    val acquirerReferenceNumber: String? = null,
    /**
     * The reason for the refund. Appears in both the payer's transaction history and the emails
     * that the payer receives.
     */
    @SerialName("note_to_payer") @get:JvmName("noteToPayer") val noteToPayer: String? = null,
    /** The breakdown of the refund. */
    @SerialName("seller_payable_breakdown")
    @get:JvmName("sellerPayableBreakdown")
    val sellerPayableBreakdown: SellerPayableBreakdown? = null,
    /**
     * The details for the merchant who receives the funds and fulfills the order. The merchant is
     * also known as the payee.
     */
    @SerialName("payer") @get:JvmName("payer") val payer: PayeeBase? = null,
    /** An array of related [HATEOAS links](/docs/api/reference/api-responses/#hateoas-links). */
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
        fun status(status: RefundStatus?): FinalStage

        fun statusDetails(statusDetails: RefundStatusDetails?): FinalStage

        fun id(id: String?): FinalStage

        fun amount(amount: Money?): FinalStage

        fun invoiceId(invoiceId: String?): FinalStage

        fun customId(customId: String?): FinalStage

        fun acquirerReferenceNumber(acquirerReferenceNumber: String?): FinalStage

        fun noteToPayer(noteToPayer: String?): FinalStage

        fun sellerPayableBreakdown(sellerPayableBreakdown: SellerPayableBreakdown?): FinalStage

        fun payer(payer: PayeeBase?): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun createTime(createTime: String?): FinalStage

        fun updateTime(updateTime: String?): FinalStage

        fun build(): Refund
    }

    private class Builder : FinalStage {
        private var status: RefundStatus? = null
        private var statusDetails: RefundStatusDetails? = null
        private var id: String? = null
        private var amount: Money? = null
        private var invoiceId: String? = null
        private var customId: String? = null
        private var acquirerReferenceNumber: String? = null
        private var noteToPayer: String? = null
        private var sellerPayableBreakdown: SellerPayableBreakdown? = null
        private var payer: PayeeBase? = null
        private var links: List<LinkDescription>? = null
        private var createTime: String? = null
        private var updateTime: String? = null

        constructor()

        constructor(from: Refund) {
            status = from.status
            statusDetails = from.statusDetails
            id = from.id
            amount = from.amount
            invoiceId = from.invoiceId
            customId = from.customId
            acquirerReferenceNumber = from.acquirerReferenceNumber
            noteToPayer = from.noteToPayer
            sellerPayableBreakdown = from.sellerPayableBreakdown
            payer = from.payer
            links = from.links
            createTime = from.createTime
            updateTime = from.updateTime
        }

        override fun status(status: RefundStatus?): Builder = apply { this.status = status }

        override fun statusDetails(statusDetails: RefundStatusDetails?): Builder = apply {
            this.statusDetails = statusDetails
        }

        override fun id(id: String?): Builder = apply { this.id = id }

        override fun amount(amount: Money?): Builder = apply { this.amount = amount }

        override fun invoiceId(invoiceId: String?): Builder = apply { this.invoiceId = invoiceId }

        override fun customId(customId: String?): Builder = apply { this.customId = customId }

        override fun acquirerReferenceNumber(acquirerReferenceNumber: String?): Builder = apply {
            this.acquirerReferenceNumber = acquirerReferenceNumber
        }

        override fun noteToPayer(noteToPayer: String?): Builder = apply {
            this.noteToPayer = noteToPayer
        }

        override fun sellerPayableBreakdown(
            sellerPayableBreakdown: SellerPayableBreakdown?
        ): Builder = apply { this.sellerPayableBreakdown = sellerPayableBreakdown }

        override fun payer(payer: PayeeBase?): Builder = apply { this.payer = payer }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

        override fun createTime(createTime: String?): Builder = apply {
            this.createTime = createTime
        }

        override fun updateTime(updateTime: String?): Builder = apply {
            this.updateTime = updateTime
        }

        override fun build(): Refund =
            Refund(
                status = status,
                statusDetails = statusDetails,
                id = id,
                amount = amount,
                invoiceId = invoiceId,
                customId = customId,
                acquirerReferenceNumber = acquirerReferenceNumber,
                noteToPayer = noteToPayer,
                sellerPayableBreakdown = sellerPayableBreakdown,
                payer = payer,
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                createTime = createTime,
                updateTime = updateTime,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is Refund &&
                status == other.status &&
                statusDetails == other.statusDetails &&
                id == other.id &&
                amount == other.amount &&
                invoiceId == other.invoiceId &&
                customId == other.customId &&
                acquirerReferenceNumber == other.acquirerReferenceNumber &&
                noteToPayer == other.noteToPayer &&
                sellerPayableBreakdown == other.sellerPayableBreakdown &&
                payer == other.payer &&
                links == other.links &&
                createTime == other.createTime &&
                updateTime == other.updateTime)

    override fun hashCode(): Int =
        Objects.hash(
            status,
            statusDetails,
            id,
            amount,
            invoiceId,
            customId,
            acquirerReferenceNumber,
            noteToPayer,
            sellerPayableBreakdown,
            payer,
            links,
            createTime,
            updateTime,
        )

    override fun toString(): String =
        "Refund{status=$status, statusDetails=$statusDetails, id=$id, amount=$amount, invoiceId=$invoiceId, customId=$customId, acquirerReferenceNumber=$acquirerReferenceNumber, noteToPayer=$noteToPayer, sellerPayableBreakdown=$sellerPayableBreakdown, payer=$payer, links=$links, createTime=$createTime, updateTime=$updateTime}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<Refund>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
