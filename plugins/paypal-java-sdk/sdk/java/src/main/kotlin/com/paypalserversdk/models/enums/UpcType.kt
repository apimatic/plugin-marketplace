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
 * The Universal Product Code type. Open: a value this SDK was not generated with reads as an
 * instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes
 * back unchanged.
 */
@Serializable(with = UpcType.Serializer::class)
class UpcType private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        UPC_A,
        UPC_B,
        UPC_C,
        UPC_D,
        UPC_E,
        UPC_2,
        UPC_5,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<UpcType>(KNOWN, { raw -> UpcType(raw, Known._UNKNOWN) })

    companion object {
        @JvmField val UPC_A: UpcType = UpcType("UPC-A", Known.UPC_A)

        @JvmField val UPC_B: UpcType = UpcType("UPC-B", Known.UPC_B)

        @JvmField val UPC_C: UpcType = UpcType("UPC-C", Known.UPC_C)

        @JvmField val UPC_D: UpcType = UpcType("UPC-D", Known.UPC_D)

        @JvmField val UPC_E: UpcType = UpcType("UPC-E", Known.UPC_E)

        @JvmField val UPC_2: UpcType = UpcType("UPC-2", Known.UPC_2)

        @JvmField val UPC_5: UpcType = UpcType("UPC-5", Known.UPC_5)

        private val KNOWN: Map<String, UpcType> =
            listOf(UPC_A, UPC_B, UPC_C, UPC_D, UPC_E, UPC_2, UPC_5).associateByTo(
                LinkedHashMap()
            ) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<UpcType> = Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<UpcType> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
