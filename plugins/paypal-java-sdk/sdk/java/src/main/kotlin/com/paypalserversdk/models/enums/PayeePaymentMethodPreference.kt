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
 * The merchant-preferred payment methods. Open: a value this SDK was not generated with reads as an
 * instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes
 * back unchanged.
 */
@Serializable(with = PayeePaymentMethodPreference.Serializer::class)
class PayeePaymentMethodPreference
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** Accepts any type of payment from the customer. */
        UNRESTRICTED,
        /**
         * Accepts only immediate payment from the customer. For example, credit card, PayPal
         * balance, or instant ACH. Ensures that at the time of capture, the payment does not have
         * the `pending` status.
         */
        IMMEDIATE_PAYMENT_REQUIRED,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<PayeePaymentMethodPreference>(
            KNOWN,
            { raw -> PayeePaymentMethodPreference(raw, Known._UNKNOWN) },
        )

    companion object {
        /** Accepts any type of payment from the customer. */
        @JvmField
        val UNRESTRICTED: PayeePaymentMethodPreference =
            PayeePaymentMethodPreference("UNRESTRICTED", Known.UNRESTRICTED)

        /**
         * Accepts only immediate payment from the customer. For example, credit card, PayPal
         * balance, or instant ACH. Ensures that at the time of capture, the payment does not have
         * the `pending` status.
         */
        @JvmField
        val IMMEDIATE_PAYMENT_REQUIRED: PayeePaymentMethodPreference =
            PayeePaymentMethodPreference(
                "IMMEDIATE_PAYMENT_REQUIRED",
                Known.IMMEDIATE_PAYMENT_REQUIRED,
            )

        private val KNOWN: Map<String, PayeePaymentMethodPreference> =
            listOf(UNRESTRICTED, IMMEDIATE_PAYMENT_REQUIRED).associateByTo(LinkedHashMap()) {
                constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<PayeePaymentMethodPreference> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<PayeePaymentMethodPreference> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
