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
 * Expected business/pricing model for the billing agreement. Open: a value this SDK was not
 * generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps
 * the wire text, and writes back unchanged.
 */
@Serializable(with = UsagePattern.Serializer::class)
class UsagePattern private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * On-demand instant payments – non-recurring, pre-paid, variable amount, variable
         * frequency.
         */
        IMMEDIATE,
        /** Pay after use, non-recurring post-paid, variable amount, irregular frequency. */
        DEFERRED,
        /**
         * Pay upfront fixed or variable amount on a fixed date before the goods/service is
         * delivered.
         */
        RECURRING_PREPAID,
        /**
         * Pay on a fixed date based on usage or consumption after the goods/service is delivered.
         */
        RECURRING_POSTPAID,
        /**
         * Charge payer when the set amount is reached or monthly billing cycle, whichever comes
         * first, before the goods/service is delivered.
         */
        THRESHOLD_PREPAID,
        /**
         * Charge payer when the set amount is reached or monthly billing cycle, whichever comes
         * first, after the goods/service is delivered.
         */
        THRESHOLD_POSTPAID,
        /**
         * Subscription plan where the "amount due" and the "billing frequency" are fixed, and there
         * is no defined duration with the payment due before the good/service is delivered.
         */
        SUBSCRIPTION_PREPAID,
        /**
         * Subscription plan where the "amount due" and the "billing frequency" are fixed, and there
         * is no defined duration with the payment due after the goods/services are delivered.
         */
        SUBSCRIPTION_POSTPAID,
        /**
         * Unscheduled card on file plan where the merchant can bill buyer upfront based on an
         * agreed logic, but "amount due" and "frequency" can vary. Inclusive of automatic reload
         * plans.
         */
        UNSCHEDULED_PREPAID,
        /**
         * Unscheduled card on file plan where the merchant can bill buyer based on an agreed logic,
         * but "amount due" and "frequency" can vary. Inclusive of automatic reload plans.
         */
        UNSCHEDULED_POSTPAID,
        /**
         * Merchant-managed installment plan when the "amount" to be paid and the "billing
         * frequency" are fixed, but there is a defined number of payments with the payment due
         * before the good/service is delivered.
         */
        INSTALLMENT_PREPAID,
        /**
         * Merchant-managed installment plan when the "amount" to be paid and the "billing
         * frequency" are fixed, but there is a defined number of payments with the payment due
         * after the goods/services are delivered.
         */
        INSTALLMENT_POSTPAID,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<UsagePattern>(KNOWN, { raw -> UsagePattern(raw, Known._UNKNOWN) })

    companion object {
        /**
         * On-demand instant payments – non-recurring, pre-paid, variable amount, variable
         * frequency.
         */
        @JvmField val IMMEDIATE: UsagePattern = UsagePattern("IMMEDIATE", Known.IMMEDIATE)

        /** Pay after use, non-recurring post-paid, variable amount, irregular frequency. */
        @JvmField val DEFERRED: UsagePattern = UsagePattern("DEFERRED", Known.DEFERRED)

        /**
         * Pay upfront fixed or variable amount on a fixed date before the goods/service is
         * delivered.
         */
        @JvmField
        val RECURRING_PREPAID: UsagePattern =
            UsagePattern("RECURRING_PREPAID", Known.RECURRING_PREPAID)

        /**
         * Pay on a fixed date based on usage or consumption after the goods/service is delivered.
         */
        @JvmField
        val RECURRING_POSTPAID: UsagePattern =
            UsagePattern("RECURRING_POSTPAID", Known.RECURRING_POSTPAID)

        /**
         * Charge payer when the set amount is reached or monthly billing cycle, whichever comes
         * first, before the goods/service is delivered.
         */
        @JvmField
        val THRESHOLD_PREPAID: UsagePattern =
            UsagePattern("THRESHOLD_PREPAID", Known.THRESHOLD_PREPAID)

        /**
         * Charge payer when the set amount is reached or monthly billing cycle, whichever comes
         * first, after the goods/service is delivered.
         */
        @JvmField
        val THRESHOLD_POSTPAID: UsagePattern =
            UsagePattern("THRESHOLD_POSTPAID", Known.THRESHOLD_POSTPAID)

        /**
         * Subscription plan where the "amount due" and the "billing frequency" are fixed, and there
         * is no defined duration with the payment due before the good/service is delivered.
         */
        @JvmField
        val SUBSCRIPTION_PREPAID: UsagePattern =
            UsagePattern("SUBSCRIPTION_PREPAID", Known.SUBSCRIPTION_PREPAID)

        /**
         * Subscription plan where the "amount due" and the "billing frequency" are fixed, and there
         * is no defined duration with the payment due after the goods/services are delivered.
         */
        @JvmField
        val SUBSCRIPTION_POSTPAID: UsagePattern =
            UsagePattern("SUBSCRIPTION_POSTPAID", Known.SUBSCRIPTION_POSTPAID)

        /**
         * Unscheduled card on file plan where the merchant can bill buyer upfront based on an
         * agreed logic, but "amount due" and "frequency" can vary. Inclusive of automatic reload
         * plans.
         */
        @JvmField
        val UNSCHEDULED_PREPAID: UsagePattern =
            UsagePattern("UNSCHEDULED_PREPAID", Known.UNSCHEDULED_PREPAID)

        /**
         * Unscheduled card on file plan where the merchant can bill buyer based on an agreed logic,
         * but "amount due" and "frequency" can vary. Inclusive of automatic reload plans.
         */
        @JvmField
        val UNSCHEDULED_POSTPAID: UsagePattern =
            UsagePattern("UNSCHEDULED_POSTPAID", Known.UNSCHEDULED_POSTPAID)

        /**
         * Merchant-managed installment plan when the "amount" to be paid and the "billing
         * frequency" are fixed, but there is a defined number of payments with the payment due
         * before the good/service is delivered.
         */
        @JvmField
        val INSTALLMENT_PREPAID: UsagePattern =
            UsagePattern("INSTALLMENT_PREPAID", Known.INSTALLMENT_PREPAID)

        /**
         * Merchant-managed installment plan when the "amount" to be paid and the "billing
         * frequency" are fixed, but there is a defined number of payments with the payment due
         * after the goods/services are delivered.
         */
        @JvmField
        val INSTALLMENT_POSTPAID: UsagePattern =
            UsagePattern("INSTALLMENT_POSTPAID", Known.INSTALLMENT_POSTPAID)

        private val KNOWN: Map<String, UsagePattern> =
            listOf(
                    IMMEDIATE,
                    DEFERRED,
                    RECURRING_PREPAID,
                    RECURRING_POSTPAID,
                    THRESHOLD_PREPAID,
                    THRESHOLD_POSTPAID,
                    SUBSCRIPTION_PREPAID,
                    SUBSCRIPTION_POSTPAID,
                    UNSCHEDULED_PREPAID,
                    UNSCHEDULED_POSTPAID,
                    INSTALLMENT_PREPAID,
                    INSTALLMENT_POSTPAID,
                )
                .associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<UsagePattern> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<UsagePattern> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
