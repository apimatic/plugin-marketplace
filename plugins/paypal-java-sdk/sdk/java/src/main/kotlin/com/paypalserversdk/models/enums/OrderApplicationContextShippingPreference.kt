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
 * DEPRECATED. DEPRECATED. The shipping preference: Displays the shipping address to the customer.
 * Enables the customer to choose an address on the PayPal site. Restricts the customer from
 * changing the address during the payment-approval process. . The fields in `application_context`
 * are now available in the `experience_context` object under the `payment_source` which supports
 * them (eg. `payment_source.paypal.experience_context.shipping_preference`). Please specify this
 * field in the `experience_context` object instead of the `application_context` object. Open: a
 * value this SDK was not generated with reads as an instance whose `known()` is `Known._UNKNOWN`
 * and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = OrderApplicationContextShippingPreference.Serializer::class)
class OrderApplicationContextShippingPreference
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** Use the customer-provided shipping address on the PayPal site. */
        GET_FROM_FILE,
        /** Redact the shipping address from the PayPal site. Recommended for digital goods. */
        NO_SHIPPING,
        /**
         * Use the merchant-provided address. The customer cannot change this address on the PayPal
         * site.
         */
        SET_PROVIDED_ADDRESS,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<OrderApplicationContextShippingPreference>(
            KNOWN,
            { raw -> OrderApplicationContextShippingPreference(raw, Known._UNKNOWN) },
        )

    companion object {
        /** Use the customer-provided shipping address on the PayPal site. */
        @JvmField
        val GET_FROM_FILE: OrderApplicationContextShippingPreference =
            OrderApplicationContextShippingPreference("GET_FROM_FILE", Known.GET_FROM_FILE)

        /** Redact the shipping address from the PayPal site. Recommended for digital goods. */
        @JvmField
        val NO_SHIPPING: OrderApplicationContextShippingPreference =
            OrderApplicationContextShippingPreference("NO_SHIPPING", Known.NO_SHIPPING)

        /**
         * Use the merchant-provided address. The customer cannot change this address on the PayPal
         * site.
         */
        @JvmField
        val SET_PROVIDED_ADDRESS: OrderApplicationContextShippingPreference =
            OrderApplicationContextShippingPreference(
                "SET_PROVIDED_ADDRESS",
                Known.SET_PROVIDED_ADDRESS,
            )

        private val KNOWN: Map<String, OrderApplicationContextShippingPreference> =
            listOf(GET_FROM_FILE, NO_SHIPPING, SET_PROVIDED_ADDRESS).associateByTo(
                LinkedHashMap()
            ) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<OrderApplicationContextShippingPreference> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<OrderApplicationContextShippingPreference> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
