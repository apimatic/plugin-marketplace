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
 * DEPRECATED. Configures a Continue or Pay Now checkout flow. The fields in `application_context`
 * are now available in the `experience_context` object under the `payment_source` which supports
 * them (eg. `payment_source.paypal.experience_context.user_action`). Please specify this field in
 * the `experience_context` object instead of the `application_context` object. Open: a value this
 * SDK was not generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose
 * `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = OrderApplicationContextUserAction.Serializer::class)
class OrderApplicationContextUserAction
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * After you redirect the customer to the PayPal payment page, a Continue button appears.
         * Use this option when the final amount is not known when the checkout flow is initiated
         * and you want to redirect the customer to the merchant page without processing the
         * payment.
         */
        CONTINUE,
        /**
         * After you redirect the customer to the PayPal payment page, a Pay Now button appears. Use
         * this option when the final amount is known when the checkout is initiated and you want to
         * process the payment immediately when the customer clicks Pay Now.
         */
        PAY_NOW,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<OrderApplicationContextUserAction>(
            KNOWN,
            { raw -> OrderApplicationContextUserAction(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * After you redirect the customer to the PayPal payment page, a Continue button appears.
         * Use this option when the final amount is not known when the checkout flow is initiated
         * and you want to redirect the customer to the merchant page without processing the
         * payment.
         */
        @JvmField
        val CONTINUE: OrderApplicationContextUserAction =
            OrderApplicationContextUserAction("CONTINUE", Known.CONTINUE)

        /**
         * After you redirect the customer to the PayPal payment page, a Pay Now button appears. Use
         * this option when the final amount is known when the checkout is initiated and you want to
         * process the payment immediately when the customer clicks Pay Now.
         */
        @JvmField
        val PAY_NOW: OrderApplicationContextUserAction =
            OrderApplicationContextUserAction("PAY_NOW", Known.PAY_NOW)

        private val KNOWN: Map<String, OrderApplicationContextUserAction> =
            listOf(CONTINUE, PAY_NOW).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<OrderApplicationContextUserAction> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<OrderApplicationContextUserAction> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
