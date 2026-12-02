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
 * The tenure type of the billing cycle. In case of a plan having trial cycle, only 2 trial cycles
 * are allowed per plan. Open: a value this SDK was not generated with reads as an instance whose
 * `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = TenureType.Serializer::class)
class TenureType private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** A regular billing cycle. */
        REGULAR,
        /** A trial billing cycle. */
        TRIAL,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<TenureType>(KNOWN, { raw -> TenureType(raw, Known._UNKNOWN) })

    companion object {
        /** A regular billing cycle. */
        @JvmField val REGULAR: TenureType = TenureType("REGULAR", Known.REGULAR)

        /** A trial billing cycle. */
        @JvmField val TRIAL: TenureType = TenureType("TRIAL", Known.TRIAL)

        private val KNOWN: Map<String, TenureType> =
            listOf(REGULAR, TRIAL).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<TenureType> = Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<TenureType> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
