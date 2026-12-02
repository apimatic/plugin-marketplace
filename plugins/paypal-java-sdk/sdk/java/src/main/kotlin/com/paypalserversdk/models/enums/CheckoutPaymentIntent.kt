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
 * The intent to either capture payment immediately or authorize a payment for an order after order
 * creation. Open: a value this SDK was not generated with reads as an instance whose `known()` is
 * `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = CheckoutPaymentIntent.Serializer::class)
class CheckoutPaymentIntent private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * The merchant intends to capture payment immediately after the customer makes a payment.
         */
        CAPTURE,
        /**
         * The merchant intends to authorize a payment and place funds on hold after the customer
         * makes a payment. Authorized payments are best captured within three days of authorization
         * but are available to capture for up to 29 days. After the three-day honor period, the
         * original authorized payment expires and you must re-authorize the payment. You must make
         * a separate request to capture payments on demand. This intent is not supported when you
         * have more than one `purchase_unit` within your order.
         */
        AUTHORIZE,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<CheckoutPaymentIntent>(
            KNOWN,
            { raw -> CheckoutPaymentIntent(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * The merchant intends to capture payment immediately after the customer makes a payment.
         */
        @JvmField
        val CAPTURE: CheckoutPaymentIntent = CheckoutPaymentIntent("CAPTURE", Known.CAPTURE)

        /**
         * The merchant intends to authorize a payment and place funds on hold after the customer
         * makes a payment. Authorized payments are best captured within three days of authorization
         * but are available to capture for up to 29 days. After the three-day honor period, the
         * original authorized payment expires and you must re-authorize the payment. You must make
         * a separate request to capture payments on demand. This intent is not supported when you
         * have more than one `purchase_unit` within your order.
         */
        @JvmField
        val AUTHORIZE: CheckoutPaymentIntent = CheckoutPaymentIntent("AUTHORIZE", Known.AUTHORIZE)

        private val KNOWN: Map<String, CheckoutPaymentIntent> =
            listOf(CAPTURE, AUTHORIZE).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<CheckoutPaymentIntent> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<CheckoutPaymentIntent> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
