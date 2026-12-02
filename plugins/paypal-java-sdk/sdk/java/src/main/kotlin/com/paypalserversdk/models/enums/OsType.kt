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
 * Operating System type of the device that the buyer is using. Open: a value this SDK was not
 * generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps
 * the wire text, and writes back unchanged.
 */
@Serializable(with = OsType.Serializer::class)
class OsType private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** Google Android OS. */
        ANDROID,
        /** Apple OS typically found in Apple mobile devices. */
        IOS,
        /** Any other OS type. */
        OTHER,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<OsType>(KNOWN, { raw -> OsType(raw, Known._UNKNOWN) })

    companion object {
        /** Google Android OS. */
        @JvmField val ANDROID: OsType = OsType("ANDROID", Known.ANDROID)

        /** Apple OS typically found in Apple mobile devices. */
        @JvmField val IOS: OsType = OsType("IOS", Known.IOS)

        /** Any other OS type. */
        @JvmField val OTHER: OsType = OsType("OTHER", Known.OTHER)

        private val KNOWN: Map<String, OsType> =
            listOf(ANDROID, IOS, OTHER).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<OsType> = Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<OsType> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
