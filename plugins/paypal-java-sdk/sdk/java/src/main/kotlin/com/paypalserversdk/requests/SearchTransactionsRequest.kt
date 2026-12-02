package com.paypalserversdk.requests

import java.util.Objects

class SearchTransactionsRequest
private constructor(
    /**
     * Filters the transactions in the response by a start date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required. Fractional seconds are optional.
     */
    @get:JvmName("startDate") val startDate: String,
    /**
     * Filters the transactions in the response by an end date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required. Fractional seconds are optional. The maximum supported range is 31 days.
     */
    @get:JvmName("endDate") val endDate: String,
    /**
     * Filters the transactions in the response by a PayPal transaction ID. A valid transaction ID
     * is 17 characters long, except for an order ID, which is 19 characters long. Note: A
     * transaction ID is not unique in the reporting system. The response can list two transactions
     * with the same ID. One transaction can be balance affecting while the other is non-balance
     * affecting.
     */
    @get:JvmName("transactionId") val transactionId: String?,
    /**
     * Filters the transactions in the response by a PayPal transaction event code. See
     * [Transaction event codes](/docs/integration/direct/transaction-search/transaction-event-codes/).
     */
    @get:JvmName("transactionType") val transactionType: String?,
    /**
     * Filters the transactions in the response by a PayPal transaction status code. Value is:
     * Status code Description D PayPal or merchant rules denied the transaction. P The transaction
     * is pending. The transaction was created but waits for another payment process to complete,
     * such as an ACH transaction, before the status changes to S. S The transaction successfully
     * completed without a denial and after any pending statuses. V A successful transaction was
     * reversed and funds were refunded to the original sender.
     */
    @get:JvmName("transactionStatus") val transactionStatus: String?,
    /**
     * Filters the transactions in the response by a gross transaction amount range. Specify the
     * range as ` TO `, where ` ` is the lower limit of the gross PayPal transaction amount and ` `
     * is the upper limit of the gross transaction amount. Specify the amounts in lower
     * denominations. For example, to search for transactions from $5.00 to $10.05, specify `[500 TO
     * 1005]`. Note:The values must be URL encoded.
     */
    @get:JvmName("transactionAmount") val transactionAmount: String?,
    /**
     * Filters the transactions in the response by a
     * [three-character ISO-4217 currency code](/api/rest/reference/currency-codes/) for the PayPal
     * transaction currency.
     */
    @get:JvmName("transactionCurrency") val transactionCurrency: String?,
    /**
     * Filters the transactions in the response by a payment instrument type. Value is either:
     * CREDITCARD. Returns a direct credit card transaction with a corresponding value. DEBITCARD.
     * Returns a debit card transaction with a corresponding value. If you omit this parameter, the
     * API does not apply this filter.
     */
    @get:JvmName("paymentInstrumentType") val paymentInstrumentType: String?,
    /** Filters the transactions in the response by a store ID. */
    @get:JvmName("storeId") val storeId: String?,
    /** Filters the transactions in the response by a terminal ID. */
    @get:JvmName("terminalId") val terminalId: String?,
    /**
     * Indicates which fields appear in the response. Value is a single field or a comma-separated
     * list of fields. The transaction_info value returns only the transaction details in the
     * response. To include all fields in the response, specify fields=all. Valid fields are:
     * transaction_info. The transaction information. Includes the ID of the PayPal account of the
     * payee, the PayPal-generated transaction ID, the PayPal-generated base ID, the PayPal
     * reference ID type, the transaction event code, the date and time when the transaction was
     * initiated and was last updated, the transaction amounts including the PayPal fee, any
     * discounts, insurance, the transaction status, and other information about the transaction.
     * payer_info. The payer information. Includes the PayPal customer account ID and the payer's
     * email address, primary phone number, name, country code, address, and whether the payer is
     * verified or unverified. shipping_info. The shipping information. Includes the recipient's
     * name, the shipping method for this order, the shipping address for this order, and the
     * secondary address associated with this order. auction_info. The auction information. Includes
     * the name of the auction site, the auction site URL, the ID of the customer who makes the
     * purchase in the auction, and the date and time when the auction closes. cart_info. The cart
     * information. Includes an array of item details, whether the item amount or the shipping
     * amount already includes tax, and the ID of the invoice for PayPal-generated invoices.
     * incentive_info. An array of incentive detail objects. Each object includes the incentive,
     * such as a special offer or coupon, the incentive amount, and the incentive program code that
     * identifies a merchant loyalty or incentive program. store_info. The store information.
     * Includes the ID of the merchant store and the terminal ID for the checkout stand in the
     * merchant store.
     */
    @get:JvmName("fields") val fields: String,
    /**
     * Indicates whether the response includes only balance-impacting transactions or all
     * transactions. Value is either: Y. The default. The response includes only balance
     * transactions. N. The response includes all transactions.
     */
    @get:JvmName("balanceAffectingRecordsOnly") val balanceAffectingRecordsOnly: String,
    /**
     * The number of items to return in the response. So, the combination of `page=1` and
     * `page_size=20` returns the first 20 items. The combination of `page=2` and `page_size=20`
     * returns the next 20 items.
     */
    @get:JvmName("pageSize") val pageSize: Int,
    /**
     * The zero-relative start index of the entire list of items that are returned in the response.
     * So, the combination of `page=1` and `page_size=20` returns the first 20 items.
     */
    @get:JvmName("page") val page: Int,
) {

    interface StartDateStage {
        fun startDate(startDate: String): EndDateStage
    }

    interface EndDateStage {
        fun endDate(endDate: String): FinalStage
    }

    interface FinalStage {
        fun startDate(startDate: String): FinalStage

        fun endDate(endDate: String): FinalStage

        fun transactionId(transactionId: String?): FinalStage

        fun transactionType(transactionType: String?): FinalStage

        fun transactionStatus(transactionStatus: String?): FinalStage

        fun transactionAmount(transactionAmount: String?): FinalStage

        fun transactionCurrency(transactionCurrency: String?): FinalStage

        fun paymentInstrumentType(paymentInstrumentType: String?): FinalStage

        fun storeId(storeId: String?): FinalStage

        fun terminalId(terminalId: String?): FinalStage

        fun fields(fields: String): FinalStage

        fun balanceAffectingRecordsOnly(balanceAffectingRecordsOnly: String): FinalStage

        fun pageSize(pageSize: Int): FinalStage

        fun page(page: Int): FinalStage

        fun build(): SearchTransactionsRequest
    }

    private class Builder : StartDateStage, EndDateStage, FinalStage {
        private var startDate: String? = null
        private var endDate: String? = null
        private var transactionId: String? = null
        private var transactionType: String? = null
        private var transactionStatus: String? = null
        private var transactionAmount: String? = null
        private var transactionCurrency: String? = null
        private var paymentInstrumentType: String? = null
        private var storeId: String? = null
        private var terminalId: String? = null
        private var fields: String = "transaction_info"
        private var balanceAffectingRecordsOnly: String = "Y"
        private var pageSize: Int = 100
        private var page: Int = 1

        constructor()

        constructor(from: SearchTransactionsRequest) {
            startDate = from.startDate
            endDate = from.endDate
            transactionId = from.transactionId
            transactionType = from.transactionType
            transactionStatus = from.transactionStatus
            transactionAmount = from.transactionAmount
            transactionCurrency = from.transactionCurrency
            paymentInstrumentType = from.paymentInstrumentType
            storeId = from.storeId
            terminalId = from.terminalId
            fields = from.fields
            balanceAffectingRecordsOnly = from.balanceAffectingRecordsOnly
            pageSize = from.pageSize
            page = from.page
        }

        override fun startDate(startDate: String): Builder = apply { this.startDate = startDate }

        override fun endDate(endDate: String): Builder = apply { this.endDate = endDate }

        override fun transactionId(transactionId: String?): Builder = apply {
            this.transactionId = transactionId
        }

        override fun transactionType(transactionType: String?): Builder = apply {
            this.transactionType = transactionType
        }

        override fun transactionStatus(transactionStatus: String?): Builder = apply {
            this.transactionStatus = transactionStatus
        }

        override fun transactionAmount(transactionAmount: String?): Builder = apply {
            this.transactionAmount = transactionAmount
        }

        override fun transactionCurrency(transactionCurrency: String?): Builder = apply {
            this.transactionCurrency = transactionCurrency
        }

        override fun paymentInstrumentType(paymentInstrumentType: String?): Builder = apply {
            this.paymentInstrumentType = paymentInstrumentType
        }

        override fun storeId(storeId: String?): Builder = apply { this.storeId = storeId }

        override fun terminalId(terminalId: String?): Builder = apply {
            this.terminalId = terminalId
        }

        override fun fields(fields: String): Builder = apply { this.fields = fields }

        override fun balanceAffectingRecordsOnly(balanceAffectingRecordsOnly: String): Builder =
            apply {
                this.balanceAffectingRecordsOnly = balanceAffectingRecordsOnly
            }

        override fun pageSize(pageSize: Int): Builder = apply { this.pageSize = pageSize }

        override fun page(page: Int): Builder = apply { this.page = page }

        override fun build(): SearchTransactionsRequest =
            SearchTransactionsRequest(
                startDate = checkNotNull(startDate) { "startDate is required" },
                endDate = checkNotNull(endDate) { "endDate is required" },
                transactionId = transactionId,
                transactionType = transactionType,
                transactionStatus = transactionStatus,
                transactionAmount = transactionAmount,
                transactionCurrency = transactionCurrency,
                paymentInstrumentType = paymentInstrumentType,
                storeId = storeId,
                terminalId = terminalId,
                fields = fields,
                balanceAffectingRecordsOnly = balanceAffectingRecordsOnly,
                pageSize = pageSize,
                page = page,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SearchTransactionsRequest &&
                startDate == other.startDate &&
                endDate == other.endDate &&
                transactionId == other.transactionId &&
                transactionType == other.transactionType &&
                transactionStatus == other.transactionStatus &&
                transactionAmount == other.transactionAmount &&
                transactionCurrency == other.transactionCurrency &&
                paymentInstrumentType == other.paymentInstrumentType &&
                storeId == other.storeId &&
                terminalId == other.terminalId &&
                fields == other.fields &&
                balanceAffectingRecordsOnly == other.balanceAffectingRecordsOnly &&
                pageSize == other.pageSize &&
                page == other.page)

    override fun hashCode(): Int =
        Objects.hash(
            startDate,
            endDate,
            transactionId,
            transactionType,
            transactionStatus,
            transactionAmount,
            transactionCurrency,
            paymentInstrumentType,
            storeId,
            terminalId,
            fields,
            balanceAffectingRecordsOnly,
            pageSize,
            page,
        )

    override fun toString(): String =
        "SearchTransactionsRequest{startDate=$startDate, endDate=$endDate, transactionId=$transactionId, transactionType=$transactionType, transactionStatus=$transactionStatus, transactionAmount=$transactionAmount, transactionCurrency=$transactionCurrency, paymentInstrumentType=$paymentInstrumentType, storeId=$storeId, terminalId=$terminalId, fields=$fields, balanceAffectingRecordsOnly=$balanceAffectingRecordsOnly, pageSize=$pageSize, page=$page}"

    companion object {
        @JvmStatic fun builder(): StartDateStage = Builder()
    }
}
