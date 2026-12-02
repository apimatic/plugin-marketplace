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
@Serializable(with = VenmoPaymentTokenUsagePattern.Serializer::class)
class VenmoPaymentTokenUsagePattern
private constructor(value: String, private val knownValue: Known) :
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
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<VenmoPaymentTokenUsagePattern>(
            KNOWN,
            { raw -> VenmoPaymentTokenUsagePattern(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * On-demand instant payments – non-recurring, pre-paid, variable amount, variable
         * frequency.
         */
        @JvmField
        val IMMEDIATE: VenmoPaymentTokenUsagePattern =
            VenmoPaymentTokenUsagePattern("IMMEDIATE", Known.IMMEDIATE)

        /** Pay after use, non-recurring post-paid, variable amount, irregular frequency. */
        @JvmField
        val DEFERRED: VenmoPaymentTokenUsagePattern =
            VenmoPaymentTokenUsagePattern("DEFERRED", Known.DEFERRED)

        /**
         * Pay upfront fixed or variable amount on a fixed date before the goods/service is
         * delivered.
         */
        @JvmField
        val RECURRING_PREPAID: VenmoPaymentTokenUsagePattern =
            VenmoPaymentTokenUsagePattern("RECURRING_PREPAID", Known.RECURRING_PREPAID)

        /**
         * Pay on a fixed date based on usage or consumption after the goods/service is delivered.
         */
        @JvmField
        val RECURRING_POSTPAID: VenmoPaymentTokenUsagePattern =
            VenmoPaymentTokenUsagePattern("RECURRING_POSTPAID", Known.RECURRING_POSTPAID)

        /**
         * Charge payer when the set amount is reached or monthly billing cycle, whichever comes
         * first, before the goods/service is delivered.
         */
        @JvmField
        val THRESHOLD_PREPAID: VenmoPaymentTokenUsagePattern =
            VenmoPaymentTokenUsagePattern("THRESHOLD_PREPAID", Known.THRESHOLD_PREPAID)

        /**
         * Charge payer when the set amount is reached or monthly billing cycle, whichever comes
         * first, after the goods/service is delivered.
         */
        @JvmField
        val THRESHOLD_POSTPAID: VenmoPaymentTokenUsagePattern =
            VenmoPaymentTokenUsagePattern("THRESHOLD_POSTPAID", Known.THRESHOLD_POSTPAID)

        private val KNOWN: Map<String, VenmoPaymentTokenUsagePattern> =
            listOf(
                    IMMEDIATE,
                    DEFERRED,
                    RECURRING_PREPAID,
                    RECURRING_POSTPAID,
                    THRESHOLD_PREPAID,
                    THRESHOLD_POSTPAID,
                )
                .associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<VenmoPaymentTokenUsagePattern> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<VenmoPaymentTokenUsagePattern> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
