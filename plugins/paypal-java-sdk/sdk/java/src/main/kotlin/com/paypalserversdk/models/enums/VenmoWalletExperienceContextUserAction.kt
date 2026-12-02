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
 * Configures a Continue or Pay Now checkout flow. Open: a value this SDK was not generated with
 * reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text,
 * and writes back unchanged.
 */
@Serializable(with = VenmoWalletExperienceContextUserAction.Serializer::class)
class VenmoWalletExperienceContextUserAction
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * After you redirect the customer to the Venmo payment page, a Continue button appears. Use
         * this option when the final amount is not known when the checkout flow is initiated and
         * you want to redirect the customer to the merchant page without processing the payment.
         */
        CONTINUE,
        /**
         * After you redirect the customer to the Venmo payment page, a Pay Now button appears. Use
         * this option when the final amount is known when the checkout is initiated and you want to
         * process the payment immediately when the customer clicks Pay Now.
         */
        PAY_NOW,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<VenmoWalletExperienceContextUserAction>(
            KNOWN,
            { raw -> VenmoWalletExperienceContextUserAction(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * After you redirect the customer to the Venmo payment page, a Continue button appears. Use
         * this option when the final amount is not known when the checkout flow is initiated and
         * you want to redirect the customer to the merchant page without processing the payment.
         */
        @JvmField
        val CONTINUE: VenmoWalletExperienceContextUserAction =
            VenmoWalletExperienceContextUserAction("CONTINUE", Known.CONTINUE)

        /**
         * After you redirect the customer to the Venmo payment page, a Pay Now button appears. Use
         * this option when the final amount is known when the checkout is initiated and you want to
         * process the payment immediately when the customer clicks Pay Now.
         */
        @JvmField
        val PAY_NOW: VenmoWalletExperienceContextUserAction =
            VenmoWalletExperienceContextUserAction("PAY_NOW", Known.PAY_NOW)

        private val KNOWN: Map<String, VenmoWalletExperienceContextUserAction> =
            listOf(CONTINUE, PAY_NOW).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<VenmoWalletExperienceContextUserAction> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<VenmoWalletExperienceContextUserAction> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
