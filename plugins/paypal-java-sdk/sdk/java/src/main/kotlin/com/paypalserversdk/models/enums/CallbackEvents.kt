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
 * CallBack event. Open: a value this SDK was not generated with reads as an instance whose
 * `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = CallbackEvents.Serializer::class)
class CallbackEvents private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * When Buyer changes or selects the shipping address on the PayPal/Venmo buyer approval
         * flow , PayPal/Venmo will call merchant with the callback URL to update order totals.
         */
        SHIPPING_ADDRESS,
        /**
         * When Buyer changes or selects the shipping options on the PayPal/Venmo buyer approval
         * flow , PayPal/Venmo will call merchant with the callback URL to update order totals.
         */
        SHIPPING_OPTIONS,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<CallbackEvents>(KNOWN, { raw -> CallbackEvents(raw, Known._UNKNOWN) })

    companion object {
        /**
         * When Buyer changes or selects the shipping address on the PayPal/Venmo buyer approval
         * flow , PayPal/Venmo will call merchant with the callback URL to update order totals.
         */
        @JvmField
        val SHIPPING_ADDRESS: CallbackEvents =
            CallbackEvents("SHIPPING_ADDRESS", Known.SHIPPING_ADDRESS)

        /**
         * When Buyer changes or selects the shipping options on the PayPal/Venmo buyer approval
         * flow , PayPal/Venmo will call merchant with the callback URL to update order totals.
         */
        @JvmField
        val SHIPPING_OPTIONS: CallbackEvents =
            CallbackEvents("SHIPPING_OPTIONS", Known.SHIPPING_OPTIONS)

        private val KNOWN: Map<String, CallbackEvents> =
            listOf(SHIPPING_ADDRESS, SHIPPING_OPTIONS).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<CallbackEvents> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<CallbackEvents> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
