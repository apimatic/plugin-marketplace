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
 * The person or party who initiated or triggered the payment. Open: a value this SDK was not
 * generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps
 * the wire text, and writes back unchanged.
 */
@Serializable(with = PaymentInitiator.Serializer::class)
class PaymentInitiator private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * Payment is initiated with the active engagement of the customer. e.g. a customer checking
         * out on a merchant website.
         */
        CUSTOMER,
        /**
         * Payment is initiated by merchant on behalf of the customer without the active engagement
         * of customer. e.g. a merchant charging the monthly payment of a subscription to the
         * customer.
         */
        MERCHANT,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<PaymentInitiator>(
            KNOWN,
            { raw -> PaymentInitiator(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * Payment is initiated with the active engagement of the customer. e.g. a customer checking
         * out on a merchant website.
         */
        @JvmField val CUSTOMER: PaymentInitiator = PaymentInitiator("CUSTOMER", Known.CUSTOMER)

        /**
         * Payment is initiated by merchant on behalf of the customer without the active engagement
         * of customer. e.g. a merchant charging the monthly payment of a subscription to the
         * customer.
         */
        @JvmField val MERCHANT: PaymentInitiator = PaymentInitiator("MERCHANT", Known.MERCHANT)

        private val KNOWN: Map<String, PaymentInitiator> =
            listOf(CUSTOMER, MERCHANT).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<PaymentInitiator> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<PaymentInitiator> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
