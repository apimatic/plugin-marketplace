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
 * The status of the refund. Open: a value this SDK was not generated with reads as an instance
 * whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back
 * unchanged.
 */
@Serializable(with = RefundStatus.Serializer::class)
class RefundStatus private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** The refund was cancelled. */
        CANCELLED,
        /** The refund could not be processed. */
        FAILED,
        /** The refund is pending. For more information, see status_details.reason. */
        PENDING,
        /** The funds for this transaction were debited to the customer's account. */
        COMPLETED,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<RefundStatus>(KNOWN, { raw -> RefundStatus(raw, Known._UNKNOWN) })

    companion object {
        /** The refund was cancelled. */
        @JvmField val CANCELLED: RefundStatus = RefundStatus("CANCELLED", Known.CANCELLED)

        /** The refund could not be processed. */
        @JvmField val FAILED: RefundStatus = RefundStatus("FAILED", Known.FAILED)

        /** The refund is pending. For more information, see status_details.reason. */
        @JvmField val PENDING: RefundStatus = RefundStatus("PENDING", Known.PENDING)

        /** The funds for this transaction were debited to the customer's account. */
        @JvmField val COMPLETED: RefundStatus = RefundStatus("COMPLETED", Known.COMPLETED)

        private val KNOWN: Map<String, RefundStatus> =
            listOf(CANCELLED, FAILED, PENDING, COMPLETED).associateByTo(LinkedHashMap()) { constant
                ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<RefundStatus> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<RefundStatus> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
