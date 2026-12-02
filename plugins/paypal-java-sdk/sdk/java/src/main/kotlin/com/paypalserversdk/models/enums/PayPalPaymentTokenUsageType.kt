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
 * The usage type associated with the PayPal payment token. Open: a value this SDK was not generated
 * with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire
 * text, and writes back unchanged.
 */
@Serializable(with = PayPalPaymentTokenUsageType.Serializer::class)
class PayPalPaymentTokenUsageType
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * The PayPal Payment Token will be used for future transaction directly with a merchant.
         */
        MERCHANT,
        /**
         * The PayPal Payment Token will be used for future transaction on a platform. A platform is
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
        StringEnumSerializer<PayPalPaymentTokenUsageType>(
            KNOWN,
            { raw -> PayPalPaymentTokenUsageType(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * The PayPal Payment Token will be used for future transaction directly with a merchant.
         */
        @JvmField
        val MERCHANT: PayPalPaymentTokenUsageType =
            PayPalPaymentTokenUsageType("MERCHANT", Known.MERCHANT)

        /**
         * The PayPal Payment Token will be used for future transaction on a platform. A platform is
         * typically a marketplace or a channel that a payer can purchase goods and services from
         * multiple merchants.
         */
        @JvmField
        val PLATFORM: PayPalPaymentTokenUsageType =
            PayPalPaymentTokenUsageType("PLATFORM", Known.PLATFORM)

        private val KNOWN: Map<String, PayPalPaymentTokenUsageType> =
            listOf(MERCHANT, PLATFORM).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<PayPalPaymentTokenUsageType> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<PayPalPaymentTokenUsageType> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
