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
 * The pricing model for the billing cycle. Open: a value this SDK was not generated with reads as
 * an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes
 * back unchanged.
 */
@Serializable(with = PricingModel.Serializer::class)
class PricingModel private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** A fixed pricing scheme where the customer is charged a fixed amount. */
        FIXED,
        /** A variable pricing scheme where the customer is charged a variable amount. */
        VARIABLE,
        /** A auto-reload pricing scheme where the customer is charged a fixed amount for reload. */
        AUTO_RELOAD,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<PricingModel>(KNOWN, { raw -> PricingModel(raw, Known._UNKNOWN) })

    companion object {
        /** A fixed pricing scheme where the customer is charged a fixed amount. */
        @JvmField val FIXED: PricingModel = PricingModel("FIXED", Known.FIXED)

        /** A variable pricing scheme where the customer is charged a variable amount. */
        @JvmField val VARIABLE: PricingModel = PricingModel("VARIABLE", Known.VARIABLE)

        /** A auto-reload pricing scheme where the customer is charged a fixed amount for reload. */
        @JvmField val AUTO_RELOAD: PricingModel = PricingModel("AUTO_RELOAD", Known.AUTO_RELOAD)

        private val KNOWN: Map<String, PricingModel> =
            listOf(FIXED, VARIABLE, AUTO_RELOAD).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<PricingModel> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<PricingModel> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
