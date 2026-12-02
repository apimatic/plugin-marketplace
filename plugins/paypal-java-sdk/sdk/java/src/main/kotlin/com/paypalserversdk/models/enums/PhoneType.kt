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
 * The phone type. Open: a value this SDK was not generated with reads as an instance whose
 * `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = PhoneType.Serializer::class)
class PhoneType private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        FAX,
        HOME,
        MOBILE,
        OTHER,
        PAGER,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<PhoneType>(KNOWN, { raw -> PhoneType(raw, Known._UNKNOWN) })

    companion object {
        @JvmField val FAX: PhoneType = PhoneType("FAX", Known.FAX)

        @JvmField val HOME: PhoneType = PhoneType("HOME", Known.HOME)

        @JvmField val MOBILE: PhoneType = PhoneType("MOBILE", Known.MOBILE)

        @JvmField val OTHER: PhoneType = PhoneType("OTHER", Known.OTHER)

        @JvmField val PAGER: PhoneType = PhoneType("PAGER", Known.PAGER)

        private val KNOWN: Map<String, PhoneType> =
            listOf(FAX, HOME, MOBILE, OTHER, PAGER).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<PhoneType> = Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<PhoneType> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
