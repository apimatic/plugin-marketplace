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
 * The status of the captured payment. Open: a value this SDK was not generated with reads as an
 * instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes
 * back unchanged.
 */
@Serializable(with = CaptureStatus.Serializer::class)
class CaptureStatus private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** The funds for this captured payment were credited to the payee's PayPal account. */
        COMPLETED,
        /** The funds could not be captured. */
        DECLINED,
        /**
         * An amount less than this captured payment's amount was partially refunded to the payer.
         */
        PARTIALLY_REFUNDED,
        /**
         * The funds for this captured payment was not yet credited to the payee's PayPal account.
         * For more information, see status.details.
         */
        PENDING,
        /**
         * An amount greater than or equal to this captured payment's amount was refunded to the
         * payer.
         */
        REFUNDED,
        /** There was an error while capturing payment. */
        FAILED,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<CaptureStatus>(KNOWN, { raw -> CaptureStatus(raw, Known._UNKNOWN) })

    companion object {
        /** The funds for this captured payment were credited to the payee's PayPal account. */
        @JvmField val COMPLETED: CaptureStatus = CaptureStatus("COMPLETED", Known.COMPLETED)

        /** The funds could not be captured. */
        @JvmField val DECLINED: CaptureStatus = CaptureStatus("DECLINED", Known.DECLINED)

        /**
         * An amount less than this captured payment's amount was partially refunded to the payer.
         */
        @JvmField
        val PARTIALLY_REFUNDED: CaptureStatus =
            CaptureStatus("PARTIALLY_REFUNDED", Known.PARTIALLY_REFUNDED)

        /**
         * The funds for this captured payment was not yet credited to the payee's PayPal account.
         * For more information, see status.details.
         */
        @JvmField val PENDING: CaptureStatus = CaptureStatus("PENDING", Known.PENDING)

        /**
         * An amount greater than or equal to this captured payment's amount was refunded to the
         * payer.
         */
        @JvmField val REFUNDED: CaptureStatus = CaptureStatus("REFUNDED", Known.REFUNDED)

        /** There was an error while capturing payment. */
        @JvmField val FAILED: CaptureStatus = CaptureStatus("FAILED", Known.FAILED)

        private val KNOWN: Map<String, CaptureStatus> =
            listOf(COMPLETED, DECLINED, PARTIALLY_REFUNDED, PENDING, REFUNDED, FAILED)
                .associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<CaptureStatus> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<CaptureStatus> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
