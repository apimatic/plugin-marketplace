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
 * Merchant preference on how the buyer can navigate back to merchant website post approving the
 * transaction on the PayPal App. Open: a value this SDK was not generated with reads as an instance
 * whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back
 * unchanged.
 */
@Serializable(with = ReturnFlowPaymentMethodTokens.Serializer::class)
class ReturnFlowPaymentMethodTokens
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * After payment approval in the PayPal App, buyer will automatically be redirected to the
         * merchant website.
         */
        AUTO,
        /**
         * After payment approval in the PayPal App, buyer will be asked to manually navigate back
         * to the merchant website where they started the transaction from. The buyer is shown a
         * message like 'Return to Merchant' to return to the source where the transaction actually
         * started.
         */
        MANUAL,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<ReturnFlowPaymentMethodTokens>(
            KNOWN,
            { raw -> ReturnFlowPaymentMethodTokens(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * After payment approval in the PayPal App, buyer will automatically be redirected to the
         * merchant website.
         */
        @JvmField
        val AUTO: ReturnFlowPaymentMethodTokens = ReturnFlowPaymentMethodTokens("AUTO", Known.AUTO)

        /**
         * After payment approval in the PayPal App, buyer will be asked to manually navigate back
         * to the merchant website where they started the transaction from. The buyer is shown a
         * message like 'Return to Merchant' to return to the source where the transaction actually
         * started.
         */
        @JvmField
        val MANUAL: ReturnFlowPaymentMethodTokens =
            ReturnFlowPaymentMethodTokens("MANUAL", Known.MANUAL)

        private val KNOWN: Map<String, ReturnFlowPaymentMethodTokens> =
            listOf(AUTO, MANUAL).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<ReturnFlowPaymentMethodTokens> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<ReturnFlowPaymentMethodTokens> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
