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
@Serializable(with = PhoneTypeOrders.Serializer::class)
class PhoneTypeOrders private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** Fax number. */
        FAX,
        /** Home phone number. */
        HOME,
        /** Mobile phone number. */
        MOBILE,
        /** Other phone number. */
        OTHER,
        /** Pager number. */
        PAGER,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<PhoneTypeOrders>(
            KNOWN,
            { raw -> PhoneTypeOrders(raw, Known._UNKNOWN) },
        )

    companion object {
        /** Fax number. */
        @JvmField val FAX: PhoneTypeOrders = PhoneTypeOrders("FAX", Known.FAX)

        /** Home phone number. */
        @JvmField val HOME: PhoneTypeOrders = PhoneTypeOrders("HOME", Known.HOME)

        /** Mobile phone number. */
        @JvmField val MOBILE: PhoneTypeOrders = PhoneTypeOrders("MOBILE", Known.MOBILE)

        /** Other phone number. */
        @JvmField val OTHER: PhoneTypeOrders = PhoneTypeOrders("OTHER", Known.OTHER)

        /** Pager number. */
        @JvmField val PAGER: PhoneTypeOrders = PhoneTypeOrders("PAGER", Known.PAGER)

        private val KNOWN: Map<String, PhoneTypeOrders> =
            listOf(FAX, HOME, MOBILE, OTHER, PAGER).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<PhoneTypeOrders> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<PhoneTypeOrders> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
