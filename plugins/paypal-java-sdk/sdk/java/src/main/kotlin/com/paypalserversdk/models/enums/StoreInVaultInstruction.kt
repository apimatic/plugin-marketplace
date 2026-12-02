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
 * Defines how and when the payment source gets vaulted. Open: a value this SDK was not generated
 * with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire
 * text, and writes back unchanged.
 */
@Serializable(with = StoreInVaultInstruction.Serializer::class)
class StoreInVaultInstruction private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * Defines that the payment_source will be vaulted only when at least one authorization or
         * capture using that payment_source is successful.
         */
        ON_SUCCESS,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<StoreInVaultInstruction>(
            KNOWN,
            { raw -> StoreInVaultInstruction(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * Defines that the payment_source will be vaulted only when at least one authorization or
         * capture using that payment_source is successful.
         */
        @JvmField
        val ON_SUCCESS: StoreInVaultInstruction =
            StoreInVaultInstruction("ON_SUCCESS", Known.ON_SUCCESS)

        private val KNOWN: Map<String, StoreInVaultInstruction> =
            listOf(ON_SUCCESS).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<StoreInVaultInstruction> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<StoreInVaultInstruction> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
