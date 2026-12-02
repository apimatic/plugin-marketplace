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
 * The interval at which the subscription is charged or billed. Open: a value this SDK was not
 * generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps
 * the wire text, and writes back unchanged.
 */
@Serializable(with = IntervalUnit.Serializer::class)
class IntervalUnit private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** A daily billing cycle. */
        DAY,
        /** A weekly billing cycle. */
        WEEK,
        /** A monthly billing cycle. */
        MONTH,
        /** A yearly billing cycle. */
        YEAR,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<IntervalUnit>(KNOWN, { raw -> IntervalUnit(raw, Known._UNKNOWN) })

    companion object {
        /** A daily billing cycle. */
        @JvmField val DAY: IntervalUnit = IntervalUnit("DAY", Known.DAY)

        /** A weekly billing cycle. */
        @JvmField val WEEK: IntervalUnit = IntervalUnit("WEEK", Known.WEEK)

        /** A monthly billing cycle. */
        @JvmField val MONTH: IntervalUnit = IntervalUnit("MONTH", Known.MONTH)

        /** A yearly billing cycle. */
        @JvmField val YEAR: IntervalUnit = IntervalUnit("YEAR", Known.YEAR)

        private val KNOWN: Map<String, IntervalUnit> =
            listOf(DAY, WEEK, MONTH, YEAR).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<IntervalUnit> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<IntervalUnit> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
