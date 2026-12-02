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
 * The reason why the refund has the `PENDING` or `FAILED` status. Open: a value this SDK was not
 * generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps
 * the wire text, and writes back unchanged.
 */
@Serializable(with = RefundIncompleteReason.Serializer::class)
class RefundIncompleteReason private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** The customer's account is funded through an eCheck, which has not yet cleared. */
        ECHECK,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<RefundIncompleteReason>(
            KNOWN,
            { raw -> RefundIncompleteReason(raw, Known._UNKNOWN) },
        )

    companion object {
        /** The customer's account is funded through an eCheck, which has not yet cleared. */
        @JvmField
        val ECHECK: RefundIncompleteReason = RefundIncompleteReason("ECHECK", Known.ECHECK)

        private val KNOWN: Map<String, RefundIncompleteReason> =
            listOf(ECHECK).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<RefundIncompleteReason> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<RefundIncompleteReason> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
