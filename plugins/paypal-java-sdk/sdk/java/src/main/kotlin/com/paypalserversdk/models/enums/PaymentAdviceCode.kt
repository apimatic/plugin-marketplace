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
 * The declined payment transactions might have payment advice codes. The card networks, like Visa
 * and Mastercard, return payment advice codes. Open: a value this SDK was not generated with reads
 * as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and
 * writes back unchanged.
 */
@Serializable(with = PaymentAdviceCode.Serializer::class)
class PaymentAdviceCode private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * For Mastercard, expired card account upgrade or portfolio sale conversion. Obtain new
         * account information before next billing cycle.
         */
        _01,
        /**
         * For Mastercard, over credit limit or insufficient funds. Retry the transaction 72 hours
         * later. For Visa, the card holder wants to stop only one specific payment in the recurring
         * payment relationship. The merchant must NOT resubmit the same transaction. The merchant
         * can continue the billing process in the subsequent billing period.
         */
        _02,
        /**
         * For Mastercard, account closed as fraudulent. Obtain another type of payment from
         * customer due to account being closed or fraud. Possible reason: Account closed as
         * fraudulent. For Visa, the card holder wants to stop all recurring payment transactions
         * for a specific merchant. Stop recurring payment requests.
         */
        _03,
        /** For Mastercard, token requirements not fulfilled for this token type. */
        _04,
        /**
         * For Mastercard, the card holder has been unsuccessful at canceling recurring payment
         * through merchant. Stop recurring payment requests. For Visa, all recurring payments were
         * canceled for the card number requested. Stop recurring payment requests.
         */
        _21,
        /** For Mastercard, merchant does not qualify for product code. */
        _22,
        /** For Mastercard, retry after 1 hour. */
        _24,
        /** For Mastercard, retry after 24 hours. */
        _25,
        /** For Mastercard, retry after 2 days. */
        _26,
        /** For Mastercard, retry after 4 days. */
        _27,
        /** For Mastercard, retry after 6 days. */
        _28,
        /** For Mastercard, retry after 8 days. */
        _29,
        /** For Mastercard, retry after 10 days . */
        _30,
        /** For Mastercard, consumer non-reloadable prepaid card. */
        _40,
        /** For Mastercard, consumer multi-use virtual card number. */
        _43,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<PaymentAdviceCode>(
            KNOWN,
            { raw -> PaymentAdviceCode(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * For Mastercard, expired card account upgrade or portfolio sale conversion. Obtain new
         * account information before next billing cycle.
         */
        @JvmField val _01: PaymentAdviceCode = PaymentAdviceCode("01", Known._01)

        /**
         * For Mastercard, over credit limit or insufficient funds. Retry the transaction 72 hours
         * later. For Visa, the card holder wants to stop only one specific payment in the recurring
         * payment relationship. The merchant must NOT resubmit the same transaction. The merchant
         * can continue the billing process in the subsequent billing period.
         */
        @JvmField val _02: PaymentAdviceCode = PaymentAdviceCode("02", Known._02)

        /**
         * For Mastercard, account closed as fraudulent. Obtain another type of payment from
         * customer due to account being closed or fraud. Possible reason: Account closed as
         * fraudulent. For Visa, the card holder wants to stop all recurring payment transactions
         * for a specific merchant. Stop recurring payment requests.
         */
        @JvmField val _03: PaymentAdviceCode = PaymentAdviceCode("03", Known._03)

        /** For Mastercard, token requirements not fulfilled for this token type. */
        @JvmField val _04: PaymentAdviceCode = PaymentAdviceCode("04", Known._04)

        /**
         * For Mastercard, the card holder has been unsuccessful at canceling recurring payment
         * through merchant. Stop recurring payment requests. For Visa, all recurring payments were
         * canceled for the card number requested. Stop recurring payment requests.
         */
        @JvmField val _21: PaymentAdviceCode = PaymentAdviceCode("21", Known._21)

        /** For Mastercard, merchant does not qualify for product code. */
        @JvmField val _22: PaymentAdviceCode = PaymentAdviceCode("22", Known._22)

        /** For Mastercard, retry after 1 hour. */
        @JvmField val _24: PaymentAdviceCode = PaymentAdviceCode("24", Known._24)

        /** For Mastercard, retry after 24 hours. */
        @JvmField val _25: PaymentAdviceCode = PaymentAdviceCode("25", Known._25)

        /** For Mastercard, retry after 2 days. */
        @JvmField val _26: PaymentAdviceCode = PaymentAdviceCode("26", Known._26)

        /** For Mastercard, retry after 4 days. */
        @JvmField val _27: PaymentAdviceCode = PaymentAdviceCode("27", Known._27)

        /** For Mastercard, retry after 6 days. */
        @JvmField val _28: PaymentAdviceCode = PaymentAdviceCode("28", Known._28)

        /** For Mastercard, retry after 8 days. */
        @JvmField val _29: PaymentAdviceCode = PaymentAdviceCode("29", Known._29)

        /** For Mastercard, retry after 10 days . */
        @JvmField val _30: PaymentAdviceCode = PaymentAdviceCode("30", Known._30)

        /** For Mastercard, consumer non-reloadable prepaid card. */
        @JvmField val _40: PaymentAdviceCode = PaymentAdviceCode("40", Known._40)

        /** For Mastercard, consumer multi-use virtual card number. */
        @JvmField val _43: PaymentAdviceCode = PaymentAdviceCode("43", Known._43)

        private val KNOWN: Map<String, PaymentAdviceCode> =
            listOf(_01, _02, _03, _04, _21, _22, _24, _25, _26, _27, _28, _29, _30, _40, _43)
                .associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<PaymentAdviceCode> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<PaymentAdviceCode> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
