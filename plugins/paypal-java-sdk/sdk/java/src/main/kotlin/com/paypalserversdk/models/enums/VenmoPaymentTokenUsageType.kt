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
 * The usage type associated with the Venmo payment token. Open: a value this SDK was not generated
 * with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire
 * text, and writes back unchanged.
 */
@Serializable(with = VenmoPaymentTokenUsageType.Serializer::class)
class VenmoPaymentTokenUsageType private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** The Venmo Payment Token will be used for future transaction directly with a merchant. */
        MERCHANT,
        /**
         * The Venmo Payment Token will be used for future transaction on a platform. A platform is
         * typically a marketplace or a channel that a payer can purchase goods and services from
         * multiple merchants.
         */
        PLATFORM,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<VenmoPaymentTokenUsageType>(
            KNOWN,
            { raw -> VenmoPaymentTokenUsageType(raw, Known._UNKNOWN) },
        )

    companion object {
        /** The Venmo Payment Token will be used for future transaction directly with a merchant. */
        @JvmField
        val MERCHANT: VenmoPaymentTokenUsageType =
            VenmoPaymentTokenUsageType("MERCHANT", Known.MERCHANT)

        /**
         * The Venmo Payment Token will be used for future transaction on a platform. A platform is
         * typically a marketplace or a channel that a payer can purchase goods and services from
         * multiple merchants.
         */
        @JvmField
        val PLATFORM: VenmoPaymentTokenUsageType =
            VenmoPaymentTokenUsageType("PLATFORM", Known.PLATFORM)

        private val KNOWN: Map<String, VenmoPaymentTokenUsageType> =
            listOf(MERCHANT, PLATFORM).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<VenmoPaymentTokenUsageType> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<VenmoPaymentTokenUsageType> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
