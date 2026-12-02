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
 * The location from which the shipping address is derived. Open: a value this SDK was not generated
 * with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire
 * text, and writes back unchanged.
 */
@Serializable(with = PayPalWalletContextShippingPreference.Serializer::class)
class PayPalWalletContextShippingPreference
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** Get the customer-provided shipping address on the PayPal site. */
        GET_FROM_FILE,
        /**
         * Removes the shipping address information from the API response and the Paypal site.
         * However, the shipping.phone_number and shipping.email_address fields will still be
         * returned to allow for digital goods delivery.
         */
        NO_SHIPPING,
        /**
         * Get the merchant-provided address. The customer cannot change this address on the PayPal
         * site. If merchant does not pass an address, customer can choose the address on PayPal
         * pages.
         */
        SET_PROVIDED_ADDRESS,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<PayPalWalletContextShippingPreference>(
            KNOWN,
            { raw -> PayPalWalletContextShippingPreference(raw, Known._UNKNOWN) },
        )

    companion object {
        /** Get the customer-provided shipping address on the PayPal site. */
        @JvmField
        val GET_FROM_FILE: PayPalWalletContextShippingPreference =
            PayPalWalletContextShippingPreference("GET_FROM_FILE", Known.GET_FROM_FILE)

        /**
         * Removes the shipping address information from the API response and the Paypal site.
         * However, the shipping.phone_number and shipping.email_address fields will still be
         * returned to allow for digital goods delivery.
         */
        @JvmField
        val NO_SHIPPING: PayPalWalletContextShippingPreference =
            PayPalWalletContextShippingPreference("NO_SHIPPING", Known.NO_SHIPPING)

        /**
         * Get the merchant-provided address. The customer cannot change this address on the PayPal
         * site. If merchant does not pass an address, customer can choose the address on PayPal
         * pages.
         */
        @JvmField
        val SET_PROVIDED_ADDRESS: PayPalWalletContextShippingPreference =
            PayPalWalletContextShippingPreference(
                "SET_PROVIDED_ADDRESS",
                Known.SET_PROVIDED_ADDRESS,
            )

        private val KNOWN: Map<String, PayPalWalletContextShippingPreference> =
            listOf(GET_FROM_FILE, NO_SHIPPING, SET_PROVIDED_ADDRESS).associateByTo(
                LinkedHashMap()
            ) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<PayPalWalletContextShippingPreference> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<PayPalWalletContextShippingPreference> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
