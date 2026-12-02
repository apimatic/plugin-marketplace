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
 * The reason code for the payment failure. Open: a value this SDK was not generated with reads as
 * an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes
 * back unchanged.
 */
@Serializable(with = ReasonCode.Serializer::class)
class ReasonCode private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** PayPal declined the payment due to one or more customer issues. */
        PAYMENT_DENIED,
        /** An internal server error has occurred. */
        INTERNAL_SERVER_ERROR,
        /** The payee account is not in good standing and cannot receive payments. */
        PAYEE_ACCOUNT_RESTRICTED,
        /** The payer account is not in good standing and cannot make payments. */
        PAYER_ACCOUNT_RESTRICTED,
        /** Payer cannot pay for this transaction. */
        PAYER_CANNOT_PAY,
        /** The transaction exceeds the payer's sending limit. */
        SENDING_LIMIT_EXCEEDED,
        /** The transaction exceeds the receiver's receiving limit. */
        TRANSACTION_RECEIVING_LIMIT_EXCEEDED,
        /** The transaction is declined due to a currency mismatch. */
        CURRENCY_MISMATCH,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<ReasonCode>(KNOWN, { raw -> ReasonCode(raw, Known._UNKNOWN) })

    companion object {
        /** PayPal declined the payment due to one or more customer issues. */
        @JvmField
        val PAYMENT_DENIED: ReasonCode = ReasonCode("PAYMENT_DENIED", Known.PAYMENT_DENIED)

        /** An internal server error has occurred. */
        @JvmField
        val INTERNAL_SERVER_ERROR: ReasonCode =
            ReasonCode("INTERNAL_SERVER_ERROR", Known.INTERNAL_SERVER_ERROR)

        /** The payee account is not in good standing and cannot receive payments. */
        @JvmField
        val PAYEE_ACCOUNT_RESTRICTED: ReasonCode =
            ReasonCode("PAYEE_ACCOUNT_RESTRICTED", Known.PAYEE_ACCOUNT_RESTRICTED)

        /** The payer account is not in good standing and cannot make payments. */
        @JvmField
        val PAYER_ACCOUNT_RESTRICTED: ReasonCode =
            ReasonCode("PAYER_ACCOUNT_RESTRICTED", Known.PAYER_ACCOUNT_RESTRICTED)

        /** Payer cannot pay for this transaction. */
        @JvmField
        val PAYER_CANNOT_PAY: ReasonCode = ReasonCode("PAYER_CANNOT_PAY", Known.PAYER_CANNOT_PAY)

        /** The transaction exceeds the payer's sending limit. */
        @JvmField
        val SENDING_LIMIT_EXCEEDED: ReasonCode =
            ReasonCode("SENDING_LIMIT_EXCEEDED", Known.SENDING_LIMIT_EXCEEDED)

        /** The transaction exceeds the receiver's receiving limit. */
        @JvmField
        val TRANSACTION_RECEIVING_LIMIT_EXCEEDED: ReasonCode =
            ReasonCode(
                "TRANSACTION_RECEIVING_LIMIT_EXCEEDED",
                Known.TRANSACTION_RECEIVING_LIMIT_EXCEEDED,
            )

        /** The transaction is declined due to a currency mismatch. */
        @JvmField
        val CURRENCY_MISMATCH: ReasonCode = ReasonCode("CURRENCY_MISMATCH", Known.CURRENCY_MISMATCH)

        private val KNOWN: Map<String, ReasonCode> =
            listOf(
                    PAYMENT_DENIED,
                    INTERNAL_SERVER_ERROR,
                    PAYEE_ACCOUNT_RESTRICTED,
                    PAYER_ACCOUNT_RESTRICTED,
                    PAYER_CANNOT_PAY,
                    SENDING_LIMIT_EXCEEDED,
                    TRANSACTION_RECEIVING_LIMIT_EXCEEDED,
                    CURRENCY_MISMATCH,
                )
                .associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<ReasonCode> = Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<ReasonCode> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
