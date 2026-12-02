package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.AuthorizationStatus
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The authorized payment transaction. */
@Serializable(with = PaymentAuthorization.Serializer::class)
@KeepGeneratedSerializer
class PaymentAuthorization
private constructor(
    /** The status for the authorized payment. */
    @SerialName("status") @get:JvmName("status") val status: AuthorizationStatus? = null,
    /** The details of the authorized payment status. */
    @SerialName("status_details")
    @get:JvmName("statusDetails")
    val statusDetails: AuthorizationStatusDetails? = null,
    /** The PayPal-generated ID for the authorized payment. */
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
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("expiration_time")
    @get:JvmName("expirationTime")
    val expirationTime: String? = null,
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
        fun status(status: AuthorizationStatus?): FinalStage

        fun statusDetails(statusDetails: AuthorizationStatusDetails?): FinalStage

        fun id(id: String?): FinalStage

        fun amount(amount: Money?): FinalStage

        fun invoiceId(invoiceId: String?): FinalStage

        fun customId(customId: String?): FinalStage

        fun networkTransactionReference(
            networkTransactionReference: NetworkTransactionPayments?
        ): FinalStage

        fun sellerProtection(sellerProtection: SellerProtection?): FinalStage

        fun expirationTime(expirationTime: String?): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun createTime(createTime: String?): FinalStage

        fun updateTime(updateTime: String?): FinalStage

        fun supplementaryData(supplementaryData: PaymentSupplementaryData?): FinalStage

        fun payee(payee: PayeeBase?): FinalStage

        fun build(): PaymentAuthorization
    }

    private class Builder : FinalStage {
        private var status: AuthorizationStatus? = null
        private var statusDetails: AuthorizationStatusDetails? = null
        private var id: String? = null
        private var amount: Money? = null
        private var invoiceId: String? = null
        private var customId: String? = null
        private var networkTransactionReference: NetworkTransactionPayments? = null
        private var sellerProtection: SellerProtection? = null
        private var expirationTime: String? = null
        private var links: List<LinkDescription>? = null
        private var createTime: String? = null
        private var updateTime: String? = null
        private var supplementaryData: PaymentSupplementaryData? = null
        private var payee: PayeeBase? = null

        constructor()

        constructor(from: PaymentAuthorization) {
            status = from.status
            statusDetails = from.statusDetails
            id = from.id
            amount = from.amount
            invoiceId = from.invoiceId
            customId = from.customId
            networkTransactionReference = from.networkTransactionReference
            sellerProtection = from.sellerProtection
            expirationTime = from.expirationTime
            links = from.links
            createTime = from.createTime
            updateTime = from.updateTime
            supplementaryData = from.supplementaryData
            payee = from.payee
        }

        override fun status(status: AuthorizationStatus?): Builder = apply { this.status = status }

        override fun statusDetails(statusDetails: AuthorizationStatusDetails?): Builder = apply {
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

        override fun expirationTime(expirationTime: String?): Builder = apply {
            this.expirationTime = expirationTime
        }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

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

        override fun build(): PaymentAuthorization =
            PaymentAuthorization(
                status = status,
                statusDetails = statusDetails,
                id = id,
                amount = amount,
                invoiceId = invoiceId,
                customId = customId,
                networkTransactionReference = networkTransactionReference,
                sellerProtection = sellerProtection,
                expirationTime = expirationTime,
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                createTime = createTime,
                updateTime = updateTime,
                supplementaryData = supplementaryData,
                payee = payee,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PaymentAuthorization &&
                status == other.status &&
                statusDetails == other.statusDetails &&
                id == other.id &&
                amount == other.amount &&
                invoiceId == other.invoiceId &&
                customId == other.customId &&
                networkTransactionReference == other.networkTransactionReference &&
                sellerProtection == other.sellerProtection &&
                expirationTime == other.expirationTime &&
                links == other.links &&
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
            expirationTime,
            links,
            createTime,
            updateTime,
            supplementaryData,
            payee,
        )

    override fun toString(): String =
        "PaymentAuthorization{status=$status, statusDetails=$statusDetails, id=$id, amount=$amount, invoiceId=$invoiceId, customId=$customId, networkTransactionReference=$networkTransactionReference, sellerProtection=$sellerProtection, expirationTime=$expirationTime, links=$links, createTime=$createTime, updateTime=$updateTime, supplementaryData=$supplementaryData, payee=$payee}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<PaymentAuthorization>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
