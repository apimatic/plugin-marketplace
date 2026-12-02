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
 * User Action on action to be performed after a successful payer approval. Open: a value this SDK
 * was not generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value`
 * keeps the wire text, and writes back unchanged.
 */
@Serializable(with = VaultUserAction.Serializer::class)
class VaultUserAction private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * After you redirect the customer to the PayPal payment page, a Setup Now button appears.
         * Use this option when no additional inputs are needed from merchant site and to create the
         * billing agreement immediately when the customer clicks Setup Now.
         */
        SETUP_NOW,
        /**
         * After you redirect the customer to the PayPal payment page, a Continue button appears.
         * Use this option when you want to redirect the customer from the completed payment page to
         * the merchant site for additional inputs without immediately creating the billing
         * agreement.
         */
        CONTINUE,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<VaultUserAction>(
            KNOWN,
            { raw -> VaultUserAction(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * After you redirect the customer to the PayPal payment page, a Setup Now button appears.
         * Use this option when no additional inputs are needed from merchant site and to create the
         * billing agreement immediately when the customer clicks Setup Now.
         */
        @JvmField val SETUP_NOW: VaultUserAction = VaultUserAction("SETUP_NOW", Known.SETUP_NOW)

        /**
         * After you redirect the customer to the PayPal payment page, a Continue button appears.
         * Use this option when you want to redirect the customer from the completed payment page to
         * the merchant site for additional inputs without immediately creating the billing
         * agreement.
         */
        @JvmField val CONTINUE: VaultUserAction = VaultUserAction("CONTINUE", Known.CONTINUE)

        private val KNOWN: Map<String, VaultUserAction> =
            listOf(SETUP_NOW, CONTINUE).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<VaultUserAction> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<VaultUserAction> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
