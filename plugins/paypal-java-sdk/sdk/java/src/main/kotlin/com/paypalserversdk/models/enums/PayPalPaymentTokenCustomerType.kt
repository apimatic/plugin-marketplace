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
 * The customer type associated with the PayPal payment token. This is to indicate whether the
 * customer acting on the merchant / platform is either a business or a consumer. Open: a value this
 * SDK was not generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose
 * `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = PayPalPaymentTokenCustomerType.Serializer::class)
class PayPalPaymentTokenCustomerType
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * The customer vaulting the PayPal payment token is a consumer on the merchant / platform.
         */
        CONSUMER,
        /** The customer vaulting the PayPal payment token is a business on merchant / platform. */
        BUSINESS,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<PayPalPaymentTokenCustomerType>(
            KNOWN,
            { raw -> PayPalPaymentTokenCustomerType(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * The customer vaulting the PayPal payment token is a consumer on the merchant / platform.
         */
        @JvmField
        val CONSUMER: PayPalPaymentTokenCustomerType =
            PayPalPaymentTokenCustomerType("CONSUMER", Known.CONSUMER)

        /** The customer vaulting the PayPal payment token is a business on merchant / platform. */
        @JvmField
        val BUSINESS: PayPalPaymentTokenCustomerType =
            PayPalPaymentTokenCustomerType("BUSINESS", Known.BUSINESS)

        private val KNOWN: Map<String, PayPalPaymentTokenCustomerType> =
            listOf(CONSUMER, BUSINESS).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<PayPalPaymentTokenCustomerType> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<PayPalPaymentTokenCustomerType> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
