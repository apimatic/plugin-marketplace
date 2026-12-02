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
 * The shipping preference. This only applies to PayPal payment source. Open: a value this SDK was
 * not generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value`
 * keeps the wire text, and writes back unchanged.
 */
@Serializable(with = VaultExperienceContextShippingPreference.Serializer::class)
class VaultExperienceContextShippingPreference
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** Use the payer-provided shipping address on the PayPal site. */
        GET_FROM_FILE,
        /** Redact the shipping address from the PayPal site. Recommended for digital goods. */
        NO_SHIPPING,
        /**
         * Use the merchant/platform-provided address. The payer cannot change this address on the
         * PayPal site. If the merchant does not pass an address, the customer can choose the
         * address on the PayPal site.
         */
        SET_PROVIDED_ADDRESS,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<VaultExperienceContextShippingPreference>(
            KNOWN,
            { raw -> VaultExperienceContextShippingPreference(raw, Known._UNKNOWN) },
        )

    companion object {
        /** Use the payer-provided shipping address on the PayPal site. */
        @JvmField
        val GET_FROM_FILE: VaultExperienceContextShippingPreference =
            VaultExperienceContextShippingPreference("GET_FROM_FILE", Known.GET_FROM_FILE)

        /** Redact the shipping address from the PayPal site. Recommended for digital goods. */
        @JvmField
        val NO_SHIPPING: VaultExperienceContextShippingPreference =
            VaultExperienceContextShippingPreference("NO_SHIPPING", Known.NO_SHIPPING)

        /**
         * Use the merchant/platform-provided address. The payer cannot change this address on the
         * PayPal site. If the merchant does not pass an address, the customer can choose the
         * address on the PayPal site.
         */
        @JvmField
        val SET_PROVIDED_ADDRESS: VaultExperienceContextShippingPreference =
            VaultExperienceContextShippingPreference(
                "SET_PROVIDED_ADDRESS",
                Known.SET_PROVIDED_ADDRESS,
            )

        private val KNOWN: Map<String, VaultExperienceContextShippingPreference> =
            listOf(GET_FROM_FILE, NO_SHIPPING, SET_PROVIDED_ADDRESS).associateByTo(
                LinkedHashMap()
            ) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<VaultExperienceContextShippingPreference> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<VaultExperienceContextShippingPreference> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
