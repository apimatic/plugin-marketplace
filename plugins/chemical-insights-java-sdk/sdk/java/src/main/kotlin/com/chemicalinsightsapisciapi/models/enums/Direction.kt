package com.chemicalinsightsapisciapi.models.enums

import com.chemicalinsightsapisciapi.core.enums.StringEnum
import com.chemicalinsightsapisciapi.core.enums.StringEnumSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.util.Collections
import java.util.Optional
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Sort direction (asc or desc)
 *
 * Open: a value this SDK was not generated with reads as an instance whose `known()` is
 * `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = Direction.Serializer::class)
class Direction private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        ASC,
        DESC,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<Direction>(KNOWN, { raw -> Direction(raw, Known._UNKNOWN) })

    companion object {
        @JvmField val ASC: Direction = Direction("asc", Known.ASC)

        @JvmField val DESC: Direction = Direction("desc", Known.DESC)

        private val KNOWN: Map<String, Direction> =
            listOf(ASC, DESC).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<Direction> = Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<Direction> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
