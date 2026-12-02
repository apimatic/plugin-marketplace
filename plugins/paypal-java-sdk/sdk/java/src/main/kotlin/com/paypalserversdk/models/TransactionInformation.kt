package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.PayPalReferenceIdType
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The transaction information. */
@Serializable(with = TransactionInformation.Serializer::class)
@KeepGeneratedSerializer
class TransactionInformation
private constructor(
    /** The ID of the PayPal account of the counterparty. */
    @SerialName("paypal_account_id")
    @get:JvmName("paypalAccountId")
    val paypalAccountId: String? = null,
    /** The PayPal-generated transaction ID. */
    @SerialName("transaction_id") @get:JvmName("transactionId") val transactionId: String? = null,
    /**
     * The PayPal-generated base ID. PayPal exclusive. Cannot be altered. Defined as a related,
     * pre-existing transaction or event.
     */
    @SerialName("paypal_reference_id")
    @get:JvmName("paypalReferenceId")
    val paypalReferenceId: String? = null,
    /** The PayPal reference ID type. */
    @SerialName("paypal_reference_id_type")
    @get:JvmName("paypalReferenceIdType")
    val paypalReferenceIdType: PayPalReferenceIdType? = null,
    /**
     * A five-digit transaction event code that classifies the transaction type based on money
     * movement and debit or credit. For example, T0001. See
     * [Transaction event codes](/docs/integration/direct/transaction-search/transaction-event-codes/).
     */
    @SerialName("transaction_event_code")
    @get:JvmName("transactionEventCode")
    val transactionEventCode: String? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("transaction_initiation_date")
    @get:JvmName("transactionInitiationDate")
    val transactionInitiationDate: String? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("transaction_updated_date")
    @get:JvmName("transactionUpdatedDate")
    val transactionUpdatedDate: String? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("transaction_amount")
    @get:JvmName("transactionAmount")
    val transactionAmount: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("fee_amount")
    @get:JvmName("feeAmount")
    val feeAmount: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("discount_amount")
    @get:JvmName("discountAmount")
    val discountAmount: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("insurance_amount")
    @get:JvmName("insuranceAmount")
    val insuranceAmount: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("sales_tax_amount")
    @get:JvmName("salesTaxAmount")
    val salesTaxAmount: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("shipping_amount")
    @get:JvmName("shippingAmount")
    val shippingAmount: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("shipping_discount_amount")
    @get:JvmName("shippingDiscountAmount")
    val shippingDiscountAmount: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("shipping_tax_amount")
    @get:JvmName("shippingTaxAmount")
    val shippingTaxAmount: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("other_amount")
    @get:JvmName("otherAmount")
    val otherAmount: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("tip_amount")
    @get:JvmName("tipAmount")
    val tipAmount: MoneyTransactionSearch? = null,
    /**
     * A code that indicates the transaction status. Value is: Status code Description D PayPal or
     * merchant rules denied the transaction. P The transaction is pending. The transaction was
     * created but waits for another payment process to complete, such as an ACH transaction, before
     * the status changes to S. S The transaction successfully completed without a denial and after
     * any pending statuses. V A successful transaction was fully reversed and funds were refunded
     * to the original sender.
     */
    @SerialName("transaction_status")
    @get:JvmName("transactionStatus")
    val transactionStatus: String? = null,
    /**
     * The subject of payment. The payer passes this value to the payee. The payer controls this
     * data through the interface through which he or she sends the data.
     */
    @SerialName("transaction_subject")
    @get:JvmName("transactionSubject")
    val transactionSubject: String? = null,
    /**
     * A special note that the payer passes to the payee. Might contain special customer requests,
     * such as shipping instructions.
     */
    @SerialName("transaction_note")
    @get:JvmName("transactionNote")
    val transactionNote: String? = null,
    /**
     * The payment tracking ID, which is a unique ID that partners specify to either get information
     * about a payment or request a refund.
     */
    @SerialName("payment_tracking_id")
    @get:JvmName("paymentTrackingId")
    val paymentTrackingId: String? = null,
    /** The bank reference ID. The bank provides this value for an ACH transaction. */
    @SerialName("bank_reference_id")
    @get:JvmName("bankReferenceId")
    val bankReferenceId: String? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("ending_balance")
    @get:JvmName("endingBalance")
    val endingBalance: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("available_balance")
    @get:JvmName("availableBalance")
    val availableBalance: MoneyTransactionSearch? = null,
    /**
     * The invoice ID that is sent by the merchant with the transaction. Note: If an invoice ID was
     * sent with the capture request, the value is reported. Otherwise, the invoice ID of the
     * authorizing transaction is reported.
     */
    @SerialName("invoice_id") @get:JvmName("invoiceId") val invoiceId: String? = null,
    /**
     * The merchant-provided custom text. Note: Usually, this field includes the unique ID for
     * payments made with MassPay type transaction.
     */
    @SerialName("custom_field") @get:JvmName("customField") val customField: String? = null,
    /**
     * Indicates whether the transaction is eligible for protection. Value is: 01. Eligible. 02. Not
     * eligible 03. Partially eligible.
     */
    @SerialName("protection_eligibility")
    @get:JvmName("protectionEligibility")
    val protectionEligibility: String? = null,
    /**
     * The credit term. The time span covered by the installment payments as expressed in the term
     * length plus the length time unit code.
     */
    @SerialName("credit_term") @get:JvmName("creditTerm") val creditTerm: String? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("credit_transactional_fee")
    @get:JvmName("creditTransactionalFee")
    val creditTransactionalFee: MoneyTransactionSearch? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("credit_promotional_fee")
    @get:JvmName("creditPromotionalFee")
    val creditPromotionalFee: MoneyTransactionSearch? = null,
    /**
     * The percentage, as a fixed-point, signed decimal number. For example, define a 19.99%
     * interest rate as `19.99`.
     */
    @SerialName("annual_percentage_rate")
    @get:JvmName("annualPercentageRate")
    val annualPercentageRate: String? = null,
    /**
     * The payment method that was used for a transaction. Value is PUI, installment, or mEFT. Note:
     * Appears only for pay upon invoice (PUI), installment, and mEFT transactions. Merchants and
     * partners in the EMEA region can use this attribute to note transactions that attract
     * turn-over tax.
     */
    @SerialName("payment_method_type")
    @get:JvmName("paymentMethodType")
    val paymentMethodType: String? = null,
    /**
     * A high-level classification of the type of financial instrument that was used to fund a
     * payment. The pattern is not provided because the value is defined by an external party. E.g.
     * PAYPAL, CREDIT_CARD, DEBIT_CARD, APPLE_PAY, BANK , VENMO ,Pay Upon Invoice, Pay Later or
     * Alternative Payment Methods (APM).
     */
    @SerialName("instrument_type")
    @get:JvmName("instrumentType")
    val instrumentType: String? = null,
    /**
     * A finer-grained classification of the financial instrument that was used to fund a payment.
     * For example, `Visa card` or a `Mastercard` for a credit card, BANKCARD ,DISCOVER etc. The
     * pattern is not provided because the value is defined by an external party.
     */
    @SerialName("instrument_sub_type")
    @get:JvmName("instrumentSubType")
    val instrumentSubType: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun paypalAccountId(paypalAccountId: String?): FinalStage

        fun transactionId(transactionId: String?): FinalStage

        fun paypalReferenceId(paypalReferenceId: String?): FinalStage

        fun paypalReferenceIdType(paypalReferenceIdType: PayPalReferenceIdType?): FinalStage

        fun transactionEventCode(transactionEventCode: String?): FinalStage

        fun transactionInitiationDate(transactionInitiationDate: String?): FinalStage

        fun transactionUpdatedDate(transactionUpdatedDate: String?): FinalStage

        fun transactionAmount(transactionAmount: MoneyTransactionSearch?): FinalStage

        fun feeAmount(feeAmount: MoneyTransactionSearch?): FinalStage

        fun discountAmount(discountAmount: MoneyTransactionSearch?): FinalStage

        fun insuranceAmount(insuranceAmount: MoneyTransactionSearch?): FinalStage

        fun salesTaxAmount(salesTaxAmount: MoneyTransactionSearch?): FinalStage

        fun shippingAmount(shippingAmount: MoneyTransactionSearch?): FinalStage

        fun shippingDiscountAmount(shippingDiscountAmount: MoneyTransactionSearch?): FinalStage

        fun shippingTaxAmount(shippingTaxAmount: MoneyTransactionSearch?): FinalStage

        fun otherAmount(otherAmount: MoneyTransactionSearch?): FinalStage

        fun tipAmount(tipAmount: MoneyTransactionSearch?): FinalStage

        fun transactionStatus(transactionStatus: String?): FinalStage

        fun transactionSubject(transactionSubject: String?): FinalStage

        fun transactionNote(transactionNote: String?): FinalStage

        fun paymentTrackingId(paymentTrackingId: String?): FinalStage

        fun bankReferenceId(bankReferenceId: String?): FinalStage

        fun endingBalance(endingBalance: MoneyTransactionSearch?): FinalStage

        fun availableBalance(availableBalance: MoneyTransactionSearch?): FinalStage

        fun invoiceId(invoiceId: String?): FinalStage

        fun customField(customField: String?): FinalStage

        fun protectionEligibility(protectionEligibility: String?): FinalStage

        fun creditTerm(creditTerm: String?): FinalStage

        fun creditTransactionalFee(creditTransactionalFee: MoneyTransactionSearch?): FinalStage

        fun creditPromotionalFee(creditPromotionalFee: MoneyTransactionSearch?): FinalStage

        fun annualPercentageRate(annualPercentageRate: String?): FinalStage

        fun paymentMethodType(paymentMethodType: String?): FinalStage

        fun instrumentType(instrumentType: String?): FinalStage

        fun instrumentSubType(instrumentSubType: String?): FinalStage

        fun build(): TransactionInformation
    }

    private class Builder : FinalStage {
        private var paypalAccountId: String? = null
        private var transactionId: String? = null
        private var paypalReferenceId: String? = null
        private var paypalReferenceIdType: PayPalReferenceIdType? = null
        private var transactionEventCode: String? = null
        private var transactionInitiationDate: String? = null
        private var transactionUpdatedDate: String? = null
        private var transactionAmount: MoneyTransactionSearch? = null
        private var feeAmount: MoneyTransactionSearch? = null
        private var discountAmount: MoneyTransactionSearch? = null
        private var insuranceAmount: MoneyTransactionSearch? = null
        private var salesTaxAmount: MoneyTransactionSearch? = null
        private var shippingAmount: MoneyTransactionSearch? = null
        private var shippingDiscountAmount: MoneyTransactionSearch? = null
        private var shippingTaxAmount: MoneyTransactionSearch? = null
        private var otherAmount: MoneyTransactionSearch? = null
        private var tipAmount: MoneyTransactionSearch? = null
        private var transactionStatus: String? = null
        private var transactionSubject: String? = null
        private var transactionNote: String? = null
        private var paymentTrackingId: String? = null
        private var bankReferenceId: String? = null
        private var endingBalance: MoneyTransactionSearch? = null
        private var availableBalance: MoneyTransactionSearch? = null
        private var invoiceId: String? = null
        private var customField: String? = null
        private var protectionEligibility: String? = null
        private var creditTerm: String? = null
        private var creditTransactionalFee: MoneyTransactionSearch? = null
        private var creditPromotionalFee: MoneyTransactionSearch? = null
        private var annualPercentageRate: String? = null
        private var paymentMethodType: String? = null
        private var instrumentType: String? = null
        private var instrumentSubType: String? = null

        constructor()

        constructor(from: TransactionInformation) {
            paypalAccountId = from.paypalAccountId
            transactionId = from.transactionId
            paypalReferenceId = from.paypalReferenceId
            paypalReferenceIdType = from.paypalReferenceIdType
            transactionEventCode = from.transactionEventCode
            transactionInitiationDate = from.transactionInitiationDate
            transactionUpdatedDate = from.transactionUpdatedDate
            transactionAmount = from.transactionAmount
            feeAmount = from.feeAmount
            discountAmount = from.discountAmount
            insuranceAmount = from.insuranceAmount
            salesTaxAmount = from.salesTaxAmount
            shippingAmount = from.shippingAmount
            shippingDiscountAmount = from.shippingDiscountAmount
            shippingTaxAmount = from.shippingTaxAmount
            otherAmount = from.otherAmount
            tipAmount = from.tipAmount
            transactionStatus = from.transactionStatus
            transactionSubject = from.transactionSubject
            transactionNote = from.transactionNote
            paymentTrackingId = from.paymentTrackingId
            bankReferenceId = from.bankReferenceId
            endingBalance = from.endingBalance
            availableBalance = from.availableBalance
            invoiceId = from.invoiceId
            customField = from.customField
            protectionEligibility = from.protectionEligibility
            creditTerm = from.creditTerm
            creditTransactionalFee = from.creditTransactionalFee
            creditPromotionalFee = from.creditPromotionalFee
            annualPercentageRate = from.annualPercentageRate
            paymentMethodType = from.paymentMethodType
            instrumentType = from.instrumentType
            instrumentSubType = from.instrumentSubType
        }

        override fun paypalAccountId(paypalAccountId: String?): Builder = apply {
            this.paypalAccountId = paypalAccountId
        }

        override fun transactionId(transactionId: String?): Builder = apply {
            this.transactionId = transactionId
        }

        override fun paypalReferenceId(paypalReferenceId: String?): Builder = apply {
            this.paypalReferenceId = paypalReferenceId
        }

        override fun paypalReferenceIdType(paypalReferenceIdType: PayPalReferenceIdType?): Builder =
            apply {
                this.paypalReferenceIdType = paypalReferenceIdType
            }

        override fun transactionEventCode(transactionEventCode: String?): Builder = apply {
            this.transactionEventCode = transactionEventCode
        }

        override fun transactionInitiationDate(transactionInitiationDate: String?): Builder =
            apply {
                this.transactionInitiationDate = transactionInitiationDate
            }

        override fun transactionUpdatedDate(transactionUpdatedDate: String?): Builder = apply {
            this.transactionUpdatedDate = transactionUpdatedDate
        }

        override fun transactionAmount(transactionAmount: MoneyTransactionSearch?): Builder =
            apply {
                this.transactionAmount = transactionAmount
            }

        override fun feeAmount(feeAmount: MoneyTransactionSearch?): Builder = apply {
            this.feeAmount = feeAmount
        }

        override fun discountAmount(discountAmount: MoneyTransactionSearch?): Builder = apply {
            this.discountAmount = discountAmount
        }

        override fun insuranceAmount(insuranceAmount: MoneyTransactionSearch?): Builder = apply {
            this.insuranceAmount = insuranceAmount
        }

        override fun salesTaxAmount(salesTaxAmount: MoneyTransactionSearch?): Builder = apply {
            this.salesTaxAmount = salesTaxAmount
        }

        override fun shippingAmount(shippingAmount: MoneyTransactionSearch?): Builder = apply {
            this.shippingAmount = shippingAmount
        }

        override fun shippingDiscountAmount(
            shippingDiscountAmount: MoneyTransactionSearch?
        ): Builder = apply { this.shippingDiscountAmount = shippingDiscountAmount }

        override fun shippingTaxAmount(shippingTaxAmount: MoneyTransactionSearch?): Builder =
            apply {
                this.shippingTaxAmount = shippingTaxAmount
            }

        override fun otherAmount(otherAmount: MoneyTransactionSearch?): Builder = apply {
            this.otherAmount = otherAmount
        }

        override fun tipAmount(tipAmount: MoneyTransactionSearch?): Builder = apply {
            this.tipAmount = tipAmount
        }

        override fun transactionStatus(transactionStatus: String?): Builder = apply {
            this.transactionStatus = transactionStatus
        }

        override fun transactionSubject(transactionSubject: String?): Builder = apply {
            this.transactionSubject = transactionSubject
        }

        override fun transactionNote(transactionNote: String?): Builder = apply {
            this.transactionNote = transactionNote
        }

        override fun paymentTrackingId(paymentTrackingId: String?): Builder = apply {
            this.paymentTrackingId = paymentTrackingId
        }

        override fun bankReferenceId(bankReferenceId: String?): Builder = apply {
            this.bankReferenceId = bankReferenceId
        }

        override fun endingBalance(endingBalance: MoneyTransactionSearch?): Builder = apply {
            this.endingBalance = endingBalance
        }

        override fun availableBalance(availableBalance: MoneyTransactionSearch?): Builder = apply {
            this.availableBalance = availableBalance
        }

        override fun invoiceId(invoiceId: String?): Builder = apply { this.invoiceId = invoiceId }

        override fun customField(customField: String?): Builder = apply {
            this.customField = customField
        }

        override fun protectionEligibility(protectionEligibility: String?): Builder = apply {
            this.protectionEligibility = protectionEligibility
        }

        override fun creditTerm(creditTerm: String?): Builder = apply {
            this.creditTerm = creditTerm
        }

        override fun creditTransactionalFee(
            creditTransactionalFee: MoneyTransactionSearch?
        ): Builder = apply { this.creditTransactionalFee = creditTransactionalFee }

        override fun creditPromotionalFee(creditPromotionalFee: MoneyTransactionSearch?): Builder =
            apply {
                this.creditPromotionalFee = creditPromotionalFee
            }

        override fun annualPercentageRate(annualPercentageRate: String?): Builder = apply {
            this.annualPercentageRate = annualPercentageRate
        }

        override fun paymentMethodType(paymentMethodType: String?): Builder = apply {
            this.paymentMethodType = paymentMethodType
        }

        override fun instrumentType(instrumentType: String?): Builder = apply {
            this.instrumentType = instrumentType
        }

        override fun instrumentSubType(instrumentSubType: String?): Builder = apply {
            this.instrumentSubType = instrumentSubType
        }

        override fun build(): TransactionInformation =
            TransactionInformation(
                paypalAccountId = paypalAccountId,
                transactionId = transactionId,
                paypalReferenceId = paypalReferenceId,
                paypalReferenceIdType = paypalReferenceIdType,
                transactionEventCode = transactionEventCode,
                transactionInitiationDate = transactionInitiationDate,
                transactionUpdatedDate = transactionUpdatedDate,
                transactionAmount = transactionAmount,
                feeAmount = feeAmount,
                discountAmount = discountAmount,
                insuranceAmount = insuranceAmount,
                salesTaxAmount = salesTaxAmount,
                shippingAmount = shippingAmount,
                shippingDiscountAmount = shippingDiscountAmount,
                shippingTaxAmount = shippingTaxAmount,
                otherAmount = otherAmount,
                tipAmount = tipAmount,
                transactionStatus = transactionStatus,
                transactionSubject = transactionSubject,
                transactionNote = transactionNote,
                paymentTrackingId = paymentTrackingId,
                bankReferenceId = bankReferenceId,
                endingBalance = endingBalance,
                availableBalance = availableBalance,
                invoiceId = invoiceId,
                customField = customField,
                protectionEligibility = protectionEligibility,
                creditTerm = creditTerm,
                creditTransactionalFee = creditTransactionalFee,
                creditPromotionalFee = creditPromotionalFee,
                annualPercentageRate = annualPercentageRate,
                paymentMethodType = paymentMethodType,
                instrumentType = instrumentType,
                instrumentSubType = instrumentSubType,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is TransactionInformation &&
                paypalAccountId == other.paypalAccountId &&
                transactionId == other.transactionId &&
                paypalReferenceId == other.paypalReferenceId &&
                paypalReferenceIdType == other.paypalReferenceIdType &&
                transactionEventCode == other.transactionEventCode &&
                transactionInitiationDate == other.transactionInitiationDate &&
                transactionUpdatedDate == other.transactionUpdatedDate &&
                transactionAmount == other.transactionAmount &&
                feeAmount == other.feeAmount &&
                discountAmount == other.discountAmount &&
                insuranceAmount == other.insuranceAmount &&
                salesTaxAmount == other.salesTaxAmount &&
                shippingAmount == other.shippingAmount &&
                shippingDiscountAmount == other.shippingDiscountAmount &&
                shippingTaxAmount == other.shippingTaxAmount &&
                otherAmount == other.otherAmount &&
                tipAmount == other.tipAmount &&
                transactionStatus == other.transactionStatus &&
                transactionSubject == other.transactionSubject &&
                transactionNote == other.transactionNote &&
                paymentTrackingId == other.paymentTrackingId &&
                bankReferenceId == other.bankReferenceId &&
                endingBalance == other.endingBalance &&
                availableBalance == other.availableBalance &&
                invoiceId == other.invoiceId &&
                customField == other.customField &&
                protectionEligibility == other.protectionEligibility &&
                creditTerm == other.creditTerm &&
                creditTransactionalFee == other.creditTransactionalFee &&
                creditPromotionalFee == other.creditPromotionalFee &&
                annualPercentageRate == other.annualPercentageRate &&
                paymentMethodType == other.paymentMethodType &&
                instrumentType == other.instrumentType &&
                instrumentSubType == other.instrumentSubType)

    override fun hashCode(): Int =
        Objects.hash(
            paypalAccountId,
            transactionId,
            paypalReferenceId,
            paypalReferenceIdType,
            transactionEventCode,
            transactionInitiationDate,
            transactionUpdatedDate,
            transactionAmount,
            feeAmount,
            discountAmount,
            insuranceAmount,
            salesTaxAmount,
            shippingAmount,
            shippingDiscountAmount,
            shippingTaxAmount,
            otherAmount,
            tipAmount,
            transactionStatus,
            transactionSubject,
            transactionNote,
            paymentTrackingId,
            bankReferenceId,
            endingBalance,
            availableBalance,
            invoiceId,
            customField,
            protectionEligibility,
            creditTerm,
            creditTransactionalFee,
            creditPromotionalFee,
            annualPercentageRate,
            paymentMethodType,
            instrumentType,
            instrumentSubType,
        )

    override fun toString(): String =
        "TransactionInformation{paypalAccountId=$paypalAccountId, transactionId=$transactionId, paypalReferenceId=$paypalReferenceId, paypalReferenceIdType=$paypalReferenceIdType, transactionEventCode=$transactionEventCode, transactionInitiationDate=$transactionInitiationDate, transactionUpdatedDate=$transactionUpdatedDate, transactionAmount=$transactionAmount, feeAmount=$feeAmount, discountAmount=$discountAmount, insuranceAmount=$insuranceAmount, salesTaxAmount=$salesTaxAmount, shippingAmount=$shippingAmount, shippingDiscountAmount=$shippingDiscountAmount, shippingTaxAmount=$shippingTaxAmount, otherAmount=$otherAmount, tipAmount=$tipAmount, transactionStatus=$transactionStatus, transactionSubject=$transactionSubject, transactionNote=$transactionNote, paymentTrackingId=$paymentTrackingId, bankReferenceId=$bankReferenceId, endingBalance=$endingBalance, availableBalance=$availableBalance, invoiceId=$invoiceId, customField=$customField, protectionEligibility=$protectionEligibility, creditTerm=$creditTerm, creditTransactionalFee=$creditTransactionalFee, creditPromotionalFee=$creditPromotionalFee, annualPercentageRate=$annualPercentageRate, paymentMethodType=$paymentMethodType, instrumentType=$instrumentType, instrumentSubType=$instrumentSubType}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<TransactionInformation>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
