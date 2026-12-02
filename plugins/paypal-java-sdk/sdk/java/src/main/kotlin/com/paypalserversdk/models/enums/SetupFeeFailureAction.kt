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
 * The action to take on the subscription if the initial payment for the setup fails. Open: a value
 * this SDK was not generated with reads as an instance whose `known()` is `Known._UNKNOWN` and
 * whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = SetupFeeFailureAction.Serializer::class)
class SetupFeeFailureAction private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** Continues the subscription if the initial payment for the setup fails. */
        CONTINUE,
        /** Cancels the subscription if the initial payment for the setup fails. */
        CANCEL,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<SetupFeeFailureAction>(
            KNOWN,
            { raw -> SetupFeeFailureAction(raw, Known._UNKNOWN) },
        )

    companion object {
        /** Continues the subscription if the initial payment for the setup fails. */
        @JvmField
        val CONTINUE: SetupFeeFailureAction = SetupFeeFailureAction("CONTINUE", Known.CONTINUE)

        /** Cancels the subscription if the initial payment for the setup fails. */
        @JvmField val CANCEL: SetupFeeFailureAction = SetupFeeFailureAction("CANCEL", Known.CANCEL)

        private val KNOWN: Map<String, SetupFeeFailureAction> =
            listOf(CONTINUE, CANCEL).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<SetupFeeFailureAction> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<SetupFeeFailureAction> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
