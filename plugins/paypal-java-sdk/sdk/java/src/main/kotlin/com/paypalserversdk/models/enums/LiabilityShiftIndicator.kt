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
 * Liability shift indicator. The outcome of the issuer's authentication. Open: a value this SDK was
 * not generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value`
 * keeps the wire text, and writes back unchanged.
 */
@Serializable(with = LiabilityShiftIndicator.Serializer::class)
class LiabilityShiftIndicator private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** Liability is with the merchant. */
        NO,
        /** Liability may shift to the card issuer. */
        POSSIBLE,
        /** The authentication system is not available. */
        UNKNOWN,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<LiabilityShiftIndicator>(
            KNOWN,
            { raw -> LiabilityShiftIndicator(raw, Known._UNKNOWN) },
        )

    companion object {
        /** Liability is with the merchant. */
        @JvmField val NO: LiabilityShiftIndicator = LiabilityShiftIndicator("NO", Known.NO)

        /** Liability may shift to the card issuer. */
        @JvmField
        val POSSIBLE: LiabilityShiftIndicator = LiabilityShiftIndicator("POSSIBLE", Known.POSSIBLE)

        /** The authentication system is not available. */
        @JvmField
        val UNKNOWN: LiabilityShiftIndicator = LiabilityShiftIndicator("UNKNOWN", Known.UNKNOWN)

        private val KNOWN: Map<String, LiabilityShiftIndicator> =
            listOf(NO, POSSIBLE, UNKNOWN).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<LiabilityShiftIndicator> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<LiabilityShiftIndicator> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
