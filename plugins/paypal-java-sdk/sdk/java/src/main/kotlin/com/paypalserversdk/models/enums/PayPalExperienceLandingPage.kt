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
 * The type of landing page to show on the PayPal site for customer checkout. Open: a value this SDK
 * was not generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value`
 * keeps the wire text, and writes back unchanged.
 */
@Serializable(with = PayPalExperienceLandingPage.Serializer::class)
class PayPalExperienceLandingPage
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
         * purchase. This option has previously been also called as 'BILLING'
         */
        GUEST_CHECKOUT,
        /**
         * When the customer clicks PayPal Checkout, the customer is redirected to either a page to
         * log in to PayPal and approve the payment or to a page to enter credit or debit card and
         * other relevant billing information required to complete the purchase, depending on their
         * previous interaction with PayPal.
         */
        NO_PREFERENCE,
        /**
         * DEPRECATED - please use GUEST_CHECKOUT. All implementations of 'BILLING' will be routed
         * to 'GUEST_CHECKOUT'. When the customer clicks PayPal Checkout, the customer is redirected
         * to a page to enter credit or debit card and other relevant billing information required
         * to complete the purchase.
         */
        BILLING,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<PayPalExperienceLandingPage>(
            KNOWN,
            { raw -> PayPalExperienceLandingPage(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * When the customer clicks PayPal Checkout, the customer is redirected to a page to log in
         * to PayPal and approve the payment.
         */
        @JvmField
        val LOGIN: PayPalExperienceLandingPage = PayPalExperienceLandingPage("LOGIN", Known.LOGIN)

        /**
         * When the customer clicks PayPal Checkout, the customer is redirected to a page to enter
         * credit or debit card and other relevant billing information required to complete the
         * purchase. This option has previously been also called as 'BILLING'
         */
        @JvmField
        val GUEST_CHECKOUT: PayPalExperienceLandingPage =
            PayPalExperienceLandingPage("GUEST_CHECKOUT", Known.GUEST_CHECKOUT)

        /**
         * When the customer clicks PayPal Checkout, the customer is redirected to either a page to
         * log in to PayPal and approve the payment or to a page to enter credit or debit card and
         * other relevant billing information required to complete the purchase, depending on their
         * previous interaction with PayPal.
         */
        @JvmField
        val NO_PREFERENCE: PayPalExperienceLandingPage =
            PayPalExperienceLandingPage("NO_PREFERENCE", Known.NO_PREFERENCE)

        /**
         * DEPRECATED - please use GUEST_CHECKOUT. All implementations of 'BILLING' will be routed
         * to 'GUEST_CHECKOUT'. When the customer clicks PayPal Checkout, the customer is redirected
         * to a page to enter credit or debit card and other relevant billing information required
         * to complete the purchase.
         */
        @JvmField
        val BILLING: PayPalExperienceLandingPage =
            PayPalExperienceLandingPage("BILLING", Known.BILLING)

        private val KNOWN: Map<String, PayPalExperienceLandingPage> =
            listOf(LOGIN, GUEST_CHECKOUT, NO_PREFERENCE, BILLING).associateByTo(LinkedHashMap()) {
                constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<PayPalExperienceLandingPage> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<PayPalExperienceLandingPage> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
