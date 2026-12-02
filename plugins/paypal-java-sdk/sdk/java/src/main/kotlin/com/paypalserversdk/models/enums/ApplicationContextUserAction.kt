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
 * Configures the label name to `Continue` or `Subscribe Now` for subscription consent experience.
 * Open: a value this SDK was not generated with reads as an instance whose `known()` is
 * `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = ApplicationContextUserAction.Serializer::class)
class ApplicationContextUserAction
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * After you redirect the customer to the PayPal subscription consent page, a Continue
         * button appears. Use this option when you want to control the activation of the
         * subscription and do not want PayPal to activate the subscription.
         */
        CONTINUE,
        /**
         * After you redirect the customer to the PayPal subscription consent page, a Subscribe Now
         * button appears. Use this option when you want PayPal to activate the subscription.
         */
        SUBSCRIBE_NOW,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<ApplicationContextUserAction>(
            KNOWN,
            { raw -> ApplicationContextUserAction(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * After you redirect the customer to the PayPal subscription consent page, a Continue
         * button appears. Use this option when you want to control the activation of the
         * subscription and do not want PayPal to activate the subscription.
         */
        @JvmField
        val CONTINUE: ApplicationContextUserAction =
            ApplicationContextUserAction("CONTINUE", Known.CONTINUE)

        /**
         * After you redirect the customer to the PayPal subscription consent page, a Subscribe Now
         * button appears. Use this option when you want PayPal to activate the subscription.
         */
        @JvmField
        val SUBSCRIBE_NOW: ApplicationContextUserAction =
            ApplicationContextUserAction("SUBSCRIBE_NOW", Known.SUBSCRIBE_NOW)

        private val KNOWN: Map<String, ApplicationContextUserAction> =
            listOf(CONTINUE, SUBSCRIBE_NOW).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<ApplicationContextUserAction> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<ApplicationContextUserAction> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
