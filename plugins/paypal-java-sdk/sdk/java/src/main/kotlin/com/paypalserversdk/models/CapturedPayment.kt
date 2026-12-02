package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.CaptureStatus
import com.paypalserversdk.models.enums.DisbursementMode
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** A captured payment. */
@Serializable(with = CapturedPayment.Serializer::class)
@KeepGeneratedSerializer
class CapturedPayment
private constructor(
    /** The status of the captured payment. */
    @SerialName("status") @get:JvmName("status") val status: CaptureStatus? = null,
    /** The details of the captured payment status. */
    @SerialName("status_details")
    @get:JvmName("statusDetails")
    val statusDetails: CaptureStatusDetails? = null,
    /** The PayPal-generated ID for the captured payment. */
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
    /** Reference values used by the card network to identify a transaction. */
    @SerialName("network_transaction_reference")
    @get:JvmName("networkTransactionReference")
    val networkTransactionReference: NetworkTransactionPayments? = null,
    /**
     * The level of protection offered as defined by
     * [PayPal Seller Protection for Merchants](https://www.paypal.com/us/webapps/mpp/security/seller-protection).
     */
    @SerialName("seller_protection")
    @get:JvmName("sellerProtection")
    val sellerProtection: SellerProtection? = null,
    /**
     * Indicates whether you can make additional captures against the authorized payment. Set to
     * `true` if you do not intend to capture additional payments against the authorization. Set to
     * `false` if you intend to capture additional payments against the authorization.
     */
    @SerialName("final_capture")
    @EncodeDefault
    @get:JvmName("finalCapture")
    val finalCapture: Boolean = false,
    /**
     * The detailed breakdown of the capture activity. This is not available for transactions that
     * are in pending state.
     */
    @SerialName("seller_receivable_breakdown")
    @get:JvmName("sellerReceivableBreakdown")
    val sellerReceivableBreakdown: SellerReceivableBreakdown? = null,
    /** The funds that are held on behalf of the merchant. */
    @SerialName("disbursement_mode")
    @EncodeDefault
    @get:JvmName("disbursementMode")
    val disbursementMode: DisbursementMode = DisbursementMode.INSTANT,
    /** An array of related [HATEOAS links](/docs/api/reference/api-responses/#hateoas-links). */
    @SerialName("links") @get:JvmName("links") val links: List<LinkDescription>? = null,
    /**
     * The processor response information for payment requests, such as direct credit card
     * transactions.
     */
    @SerialName("processor_response")
    @get:JvmName("processorResponse")
    val processorResponse: PaymentsProcessorResponse? = null,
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
    /** The supplementary data. */
    @SerialName("supplementary_data")
    @get:JvmName("supplementaryData")
    val supplementaryData: PaymentSupplementaryData? = null,
    /**
     * The details for the merchant who receives the funds and fulfills the order. The merchant is
     * also known as the payee.
     */
    @SerialName("payee") @get:JvmName("payee") val payee: PayeeBase? = null,
) : JsonSerializable {

    interface FinalStage {
        fun status(status: CaptureStatus?): FinalStage

        fun statusDetails(statusDetails: CaptureStatusDetails?): FinalStage

        fun id(id: String?): FinalStage

        fun amount(amount: Money?): FinalStage

        fun invoiceId(invoiceId: String?): FinalStage

        fun customId(customId: String?): FinalStage

        fun networkTransactionReference(
            networkTransactionReference: NetworkTransactionPayments?
        ): FinalStage

        fun sellerProtection(sellerProtection: SellerProtection?): FinalStage

        fun finalCapture(finalCapture: Boolean): FinalStage

        fun sellerReceivableBreakdown(
            sellerReceivableBreakdown: SellerReceivableBreakdown?
        ): FinalStage

        fun disbursementMode(disbursementMode: DisbursementMode): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun processorResponse(processorResponse: PaymentsProcessorResponse?): FinalStage

        fun createTime(createTime: String?): FinalStage

        fun updateTime(updateTime: String?): FinalStage

        fun supplementaryData(supplementaryData: PaymentSupplementaryData?): FinalStage

        fun payee(payee: PayeeBase?): FinalStage

        fun build(): CapturedPayment
    }

    private class Builder : FinalStage {
        private var status: CaptureStatus? = null
        private var statusDetails: CaptureStatusDetails? = null
        private var id: String? = null
        private var amount: Money? = null
        private var invoiceId: String? = null
        private var customId: String? = null
        private var networkTransactionReference: NetworkTransactionPayments? = null
        private var sellerProtection: SellerProtection? = null
        private var finalCapture: Boolean = false
        private var sellerReceivableBreakdown: SellerReceivableBreakdown? = null
        private var disbursementMode: DisbursementMode = DisbursementMode.INSTANT
        private var links: List<LinkDescription>? = null
        private var processorResponse: PaymentsProcessorResponse? = null
        private var createTime: String? = null
        private var updateTime: String? = null
        private var supplementaryData: PaymentSupplementaryData? = null
        private var payee: PayeeBase? = null

        constructor()

        constructor(from: CapturedPayment) {
            status = from.status
            statusDetails = from.statusDetails
            id = from.id
            amount = from.amount
            invoiceId = from.invoiceId
            customId = from.customId
            networkTransactionReference = from.networkTransactionReference
            sellerProtection = from.sellerProtection
            finalCapture = from.finalCapture
            sellerReceivableBreakdown = from.sellerReceivableBreakdown
            disbursementMode = from.disbursementMode
            links = from.links
            processorResponse = from.processorResponse
            createTime = from.createTime
            updateTime = from.updateTime
            supplementaryData = from.supplementaryData
            payee = from.payee
        }

        override fun status(status: CaptureStatus?): Builder = apply { this.status = status }

        override fun statusDetails(statusDetails: CaptureStatusDetails?): Builder = apply {
            this.statusDetails = statusDetails
        }

        override fun id(id: String?): Builder = apply { this.id = id }

        override fun amount(amount: Money?): Builder = apply { this.amount = amount }

        override fun invoiceId(invoiceId: String?): Builder = apply { this.invoiceId = invoiceId }

        override fun customId(customId: String?): Builder = apply { this.customId = customId }

        override fun networkTransactionReference(
            networkTransactionReference: NetworkTransactionPayments?
        ): Builder = apply { this.networkTransactionReference = networkTransactionReference }

        override fun sellerProtection(sellerProtection: SellerProtection?): Builder = apply {
            this.sellerProtection = sellerProtection
        }

        override fun finalCapture(finalCapture: Boolean): Builder = apply {
            this.finalCapture = finalCapture
        }

        override fun sellerReceivableBreakdown(
            sellerReceivableBreakdown: SellerReceivableBreakdown?
        ): Builder = apply { this.sellerReceivableBreakdown = sellerReceivableBreakdown }

        override fun disbursementMode(disbursementMode: DisbursementMode): Builder = apply {
            this.disbursementMode = disbursementMode
        }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

        override fun processorResponse(processorResponse: PaymentsProcessorResponse?): Builder =
            apply {
                this.processorResponse = processorResponse
            }

        override fun createTime(createTime: String?): Builder = apply {
            this.createTime = createTime
        }

        override fun updateTime(updateTime: String?): Builder = apply {
            this.updateTime = updateTime
        }

        override fun supplementaryData(supplementaryData: PaymentSupplementaryData?): Builder =
            apply {
                this.supplementaryData = supplementaryData
            }

        override fun payee(payee: PayeeBase?): Builder = apply { this.payee = payee }

        override fun build(): CapturedPayment =
            CapturedPayment(
                status = status,
                statusDetails = statusDetails,
                id = id,
                amount = amount,
                invoiceId = invoiceId,
                customId = customId,
                networkTransactionReference = networkTransactionReference,
                sellerProtection = sellerProtection,
                finalCapture = finalCapture,
                sellerReceivableBreakdown = sellerReceivableBreakdown,
                disbursementMode = disbursementMode,
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                processorResponse = processorResponse,
                createTime = createTime,
                updateTime = updateTime,
                supplementaryData = supplementaryData,
                payee = payee,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CapturedPayment &&
                status == other.status &&
                statusDetails == other.statusDetails &&
                id == other.id &&
                amount == other.amount &&
                invoiceId == other.invoiceId &&
                customId == other.customId &&
                networkTransactionReference == other.networkTransactionReference &&
                sellerProtection == other.sellerProtection &&
                finalCapture == other.finalCapture &&
                sellerReceivableBreakdown == other.sellerReceivableBreakdown &&
                disbursementMode == other.disbursementMode &&
                links == other.links &&
                processorResponse == other.processorResponse &&
                createTime == other.createTime &&
                updateTime == other.updateTime &&
                supplementaryData == other.supplementaryData &&
                payee == other.payee)

    override fun hashCode(): Int =
        Objects.hash(
            status,
            statusDetails,
            id,
            amount,
            invoiceId,
            customId,
            networkTransactionReference,
            sellerProtection,
            finalCapture,
            sellerReceivableBreakdown,
            disbursementMode,
            links,
            processorResponse,
            createTime,
            updateTime,
            supplementaryData,
            payee,
        )

    override fun toString(): String =
        "CapturedPayment{status=$status, statusDetails=$statusDetails, id=$id, amount=$amount, invoiceId=$invoiceId, customId=$customId, networkTransactionReference=$networkTransactionReference, sellerProtection=$sellerProtection, finalCapture=$finalCapture, sellerReceivableBreakdown=$sellerReceivableBreakdown, disbursementMode=$disbursementMode, links=$links, processorResponse=$processorResponse, createTime=$createTime, updateTime=$updateTime, supplementaryData=$supplementaryData, payee=$payee}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<CapturedPayment>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
