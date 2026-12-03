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
 * Case-insensitive response projection. Allowed values: summary, detail. Open: a value this SDK was
 * not generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value`
 * keeps the wire text, and writes back unchanged.
 */
@Serializable(with = EmissionBatchProjectionEmissionCichemIdBatchRequest.Serializer::class)
class EmissionBatchProjectionEmissionCichemIdBatchRequest
private constructor(value: String, private val knownValue: Known) :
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
        StringEnumSerializer<EmissionBatchProjectionEmissionCichemIdBatchRequest>(
            KNOWN,
            { raw -> EmissionBatchProjectionEmissionCichemIdBatchRequest(raw, Known._UNKNOWN) },
        )

    companion object {
        @JvmField
        val SUMMARY: EmissionBatchProjectionEmissionCichemIdBatchRequest =
            EmissionBatchProjectionEmissionCichemIdBatchRequest("summary", Known.SUMMARY)

        @JvmField
        val DETAIL: EmissionBatchProjectionEmissionCichemIdBatchRequest =
            EmissionBatchProjectionEmissionCichemIdBatchRequest("detail", Known.DETAIL)

        private val KNOWN: Map<String, EmissionBatchProjectionEmissionCichemIdBatchRequest> =
            listOf(SUMMARY, DETAIL).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<EmissionBatchProjectionEmissionCichemIdBatchRequest> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<EmissionBatchProjectionEmissionCichemIdBatchRequest> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
