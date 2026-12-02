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
 * The funds that are held on behalf of the merchant. Open: a value this SDK was not generated with
 * reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text,
 * and writes back unchanged.
 */
@Serializable(with = DisbursementMode.Serializer::class)
class DisbursementMode private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** The funds are released to the merchant immediately. */
        INSTANT,
        /**
         * The funds are held for a finite number of days. The actual duration depends on the region
         * and type of integration. You can release the funds through a referenced payout.
         * Otherwise, the funds disbursed automatically after the specified duration.
         */
        DELAYED,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<DisbursementMode>(
            KNOWN,
            { raw -> DisbursementMode(raw, Known._UNKNOWN) },
        )

    companion object {
        /** The funds are released to the merchant immediately. */
        @JvmField val INSTANT: DisbursementMode = DisbursementMode("INSTANT", Known.INSTANT)

        /**
         * The funds are held for a finite number of days. The actual duration depends on the region
         * and type of integration. You can release the funds through a referenced payout.
         * Otherwise, the funds disbursed automatically after the specified duration.
         */
        @JvmField val DELAYED: DisbursementMode = DisbursementMode("DELAYED", Known.DELAYED)

        private val KNOWN: Map<String, DisbursementMode> =
            listOf(INSTANT, DELAYED).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<DisbursementMode> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<DisbursementMode> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
