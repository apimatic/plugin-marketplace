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
 * DEPRECATED. DEPRECATED. The type of landing page to show on the PayPal site for customer
 * checkout. The fields in `application_context` are now available in the `experience_context`
 * object under the `payment_source` which supports them (eg.
 * `payment_source.paypal.experience_context.landing_page`). Please specify this field in the
 * `experience_context` object instead of the `application_context` object. Open: a value this SDK
 * was not generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value`
 * keeps the wire text, and writes back unchanged.
 */
@Serializable(with = OrderApplicationContextLandingPage.Serializer::class)
class OrderApplicationContextLandingPage
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * When the customer clicks PayPal Checkout, the customer is redirected to a page to log in
         * to PayPal and approve the payment.
         */
        LOGIN,
        /**
         * When the customer clicks PayPal Checkout, the customer is redirected to a page to enter
         * credit or debit card and other relevant billing information required to complete the
         * purchase.
         */
        BILLING,
        /**
         * When the customer clicks PayPal Checkout, the customer is redirected to either a page to
         * log in to PayPal and approve the payment or to a page to enter credit or debit card and
         * other relevant billing information required to complete the purchase, depending on their
         * previous interaction with PayPal.
         */
        NO_PREFERENCE,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<OrderApplicationContextLandingPage>(
            KNOWN,
            { raw -> OrderApplicationContextLandingPage(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * When the customer clicks PayPal Checkout, the customer is redirected to a page to log in
         * to PayPal and approve the payment.
         */
        @JvmField
        val LOGIN: OrderApplicationContextLandingPage =
            OrderApplicationContextLandingPage("LOGIN", Known.LOGIN)

        /**
         * When the customer clicks PayPal Checkout, the customer is redirected to a page to enter
         * credit or debit card and other relevant billing information required to complete the
         * purchase.
         */
        @JvmField
        val BILLING: OrderApplicationContextLandingPage =
            OrderApplicationContextLandingPage("BILLING", Known.BILLING)

        /**
         * When the customer clicks PayPal Checkout, the customer is redirected to either a page to
         * log in to PayPal and approve the payment or to a page to enter credit or debit card and
         * other relevant billing information required to complete the purchase, depending on their
         * previous interaction with PayPal.
         */
        @JvmField
        val NO_PREFERENCE: OrderApplicationContextLandingPage =
            OrderApplicationContextLandingPage("NO_PREFERENCE", Known.NO_PREFERENCE)

        private val KNOWN: Map<String, OrderApplicationContextLandingPage> =
            listOf(LOGIN, BILLING, NO_PREFERENCE).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<OrderApplicationContextLandingPage> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<OrderApplicationContextLandingPage> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
