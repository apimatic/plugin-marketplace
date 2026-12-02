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
 * The location from which the shipping address is derived. Open: a value this SDK was not generated
 * with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire
 * text, and writes back unchanged.
 */
@Serializable(with = ExperienceContextShippingPreference.Serializer::class)
class ExperienceContextShippingPreference
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** Get the customer-provided shipping address on the PayPal site. */
        GET_FROM_FILE,
        /** Redacts the shipping address from the PayPal site. Recommended for digital goods. */
        NO_SHIPPING,
        /**
         * Merchant sends the shipping address using purchase_units.shipping.address. The customer
         * cannot change this address on the PayPal site.
         */
        SET_PROVIDED_ADDRESS,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<ExperienceContextShippingPreference>(
            KNOWN,
            { raw -> ExperienceContextShippingPreference(raw, Known._UNKNOWN) },
        )

    companion object {
        /** Get the customer-provided shipping address on the PayPal site. */
        @JvmField
        val GET_FROM_FILE: ExperienceContextShippingPreference =
            ExperienceContextShippingPreference("GET_FROM_FILE", Known.GET_FROM_FILE)

        /** Redacts the shipping address from the PayPal site. Recommended for digital goods. */
        @JvmField
        val NO_SHIPPING: ExperienceContextShippingPreference =
            ExperienceContextShippingPreference("NO_SHIPPING", Known.NO_SHIPPING)

        /**
         * Merchant sends the shipping address using purchase_units.shipping.address. The customer
         * cannot change this address on the PayPal site.
         */
        @JvmField
        val SET_PROVIDED_ADDRESS: ExperienceContextShippingPreference =
            ExperienceContextShippingPreference("SET_PROVIDED_ADDRESS", Known.SET_PROVIDED_ADDRESS)

        private val KNOWN: Map<String, ExperienceContextShippingPreference> =
            listOf(GET_FROM_FILE, NO_SHIPPING, SET_PROVIDED_ADDRESS).associateByTo(
                LinkedHashMap()
            ) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<ExperienceContextShippingPreference> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<ExperienceContextShippingPreference> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
