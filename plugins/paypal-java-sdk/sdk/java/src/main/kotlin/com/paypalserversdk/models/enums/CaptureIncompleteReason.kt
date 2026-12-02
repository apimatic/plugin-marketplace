package com.paypalserversdk.models.enums

import com.paypalserversdk.core.enums.StringEnum
import com.paypalserversdk.core.enums.StringEnumSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Collections
import java.util.Optional
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * The reason why the captured payment status is `PENDING` or `DENIED`. Open: a value this SDK was
 * not generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value`
 * keeps the wire text, and writes back unchanged.
 */
@Serializable(with = CaptureIncompleteReason.Serializer::class)
class CaptureIncompleteReason private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** The payer initiated a dispute for this captured payment with PayPal. */
        BUYER_COMPLAINT,
        /**
         * The captured funds were reversed in response to the payer disputing this captured payment
         * with the issuer of the financial instrument used to pay for this captured payment.
         */
        CHARGEBACK,
        /** The payer paid by an eCheck that has not yet cleared. */
        ECHECK,
        /**
         * Visit your online account. In your **Account Overview**, accept and deny this payment.
         */
        INTERNATIONAL_WITHDRAWAL,
        /**
         * No additional specific reason can be provided. For more information about this captured
         * payment, visit your account online or contact PayPal.
         */
        OTHER,
        /** The captured payment is pending manual review. */
        PENDING_REVIEW,
        /**
         * The payee has not yet set up appropriate receiving preferences for their account. For
         * more information about how to accept or deny this payment, visit your account online.
         * This reason is typically offered in scenarios such as when the currency of the captured
         * payment is different from the primary holding currency of the payee.
         */
        RECEIVING_PREFERENCE_MANDATES_MANUAL_ACTION,
        /** The captured funds were refunded. */
        REFUNDED,
        /**
         * The payer must send the funds for this captured payment. This code generally appears for
         * manual EFTs.
         */
        TRANSACTION_APPROVED_AWAITING_FUNDING,
        /** The payee does not have a PayPal account. */
        UNILATERAL,
        /** The payee's PayPal account is not verified. */
        VERIFICATION_REQUIRED,
        /** Risk Filter set by the payee failed for the transaction. */
        DECLINED_BY_RISK_FRAUD_FILTERS,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<CaptureIncompleteReason>(
            KNOWN,
            { raw -> CaptureIncompleteReason(raw, Known._UNKNOWN) },
        )

    companion object {
        /** The payer initiated a dispute for this captured payment with PayPal. */
        @JvmField
        val BUYER_COMPLAINT: CaptureIncompleteReason =
            CaptureIncompleteReason("BUYER_COMPLAINT", Known.BUYER_COMPLAINT)

        /**
         * The captured funds were reversed in response to the payer disputing this captured payment
         * with the issuer of the financial instrument used to pay for this captured payment.
         */
        @JvmField
        val CHARGEBACK: CaptureIncompleteReason =
            CaptureIncompleteReason("CHARGEBACK", Known.CHARGEBACK)

        /** The payer paid by an eCheck that has not yet cleared. */
        @JvmField
        val ECHECK: CaptureIncompleteReason = CaptureIncompleteReason("ECHECK", Known.ECHECK)

        /**
         * Visit your online account. In your **Account Overview**, accept and deny this payment.
         */
        @JvmField
        val INTERNATIONAL_WITHDRAWAL: CaptureIncompleteReason =
            CaptureIncompleteReason("INTERNATIONAL_WITHDRAWAL", Known.INTERNATIONAL_WITHDRAWAL)

        /**
         * No additional specific reason can be provided. For more information about this captured
         * payment, visit your account online or contact PayPal.
         */
        @JvmField val OTHER: CaptureIncompleteReason = CaptureIncompleteReason("OTHER", Known.OTHER)

        /** The captured payment is pending manual review. */
        @JvmField
        val PENDING_REVIEW: CaptureIncompleteReason =
            CaptureIncompleteReason("PENDING_REVIEW", Known.PENDING_REVIEW)

        /**
         * The payee has not yet set up appropriate receiving preferences for their account. For
         * more information about how to accept or deny this payment, visit your account online.
         * This reason is typically offered in scenarios such as when the currency of the captured
         * payment is different from the primary holding currency of the payee.
         */
        @JvmField
        val RECEIVING_PREFERENCE_MANDATES_MANUAL_ACTION: CaptureIncompleteReason =
            CaptureIncompleteReason(
                "RECEIVING_PREFERENCE_MANDATES_MANUAL_ACTION",
                Known.RECEIVING_PREFERENCE_MANDATES_MANUAL_ACTION,
            )

        /** The captured funds were refunded. */
        @JvmField
        val REFUNDED: CaptureIncompleteReason = CaptureIncompleteReason("REFUNDED", Known.REFUNDED)

        /**
         * The payer must send the funds for this captured payment. This code generally appears for
         * manual EFTs.
         */
        @JvmField
        val TRANSACTION_APPROVED_AWAITING_FUNDING: CaptureIncompleteReason =
            CaptureIncompleteReason(
                "TRANSACTION_APPROVED_AWAITING_FUNDING",
                Known.TRANSACTION_APPROVED_AWAITING_FUNDING,
            )

        /** The payee does not have a PayPal account. */
        @JvmField
        val UNILATERAL: CaptureIncompleteReason =
            CaptureIncompleteReason("UNILATERAL", Known.UNILATERAL)

        /** The payee's PayPal account is not verified. */
        @JvmField
        val VERIFICATION_REQUIRED: CaptureIncompleteReason =
            CaptureIncompleteReason("VERIFICATION_REQUIRED", Known.VERIFICATION_REQUIRED)

        /** Risk Filter set by the payee failed for the transaction. */
        @JvmField
        val DECLINED_BY_RISK_FRAUD_FILTERS: CaptureIncompleteReason =
            CaptureIncompleteReason(
                "DECLINED_BY_RISK_FRAUD_FILTERS",
                Known.DECLINED_BY_RISK_FRAUD_FILTERS,
            )

        private val KNOWN: Map<String, CaptureIncompleteReason> =
            listOf(
                    BUYER_COMPLAINT,
                    CHARGEBACK,
                    ECHECK,
                    INTERNATIONAL_WITHDRAWAL,
                    OTHER,
                    PENDING_REVIEW,
                    RECEIVING_PREFERENCE_MANDATES_MANUAL_ACTION,
                    REFUNDED,
                    TRANSACTION_APPROVED_AWAITING_FUNDING,
                    UNILATERAL,
                    VERIFICATION_REQUIRED,
                    DECLINED_BY_RISK_FRAUD_FILTERS,
                )
                .associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<CaptureIncompleteReason> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<CaptureIncompleteReason> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
