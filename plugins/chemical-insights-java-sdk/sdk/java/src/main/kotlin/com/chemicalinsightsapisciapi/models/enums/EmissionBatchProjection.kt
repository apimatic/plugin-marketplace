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
 * Open: a value this SDK was not generated with reads as an instance whose `known()` is
 * `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = EmissionBatchProjection.Serializer::class)
class EmissionBatchProjection private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        SUMMARY,
        DETAIL,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<EmissionBatchProjection>(
            KNOWN,
            { raw -> EmissionBatchProjection(raw, Known._UNKNOWN) },
        )

    companion object {
        @JvmField
        val SUMMARY: EmissionBatchProjection = EmissionBatchProjection("summary", Known.SUMMARY)

        @JvmField
        val DETAIL: EmissionBatchProjection = EmissionBatchProjection("detail", Known.DETAIL)

        private val KNOWN: Map<String, EmissionBatchProjection> =
            listOf(SUMMARY, DETAIL).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<EmissionBatchProjection> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<EmissionBatchProjection> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
