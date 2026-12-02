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
 * The pricing model for tiered plan. The `tiers` parameter is required. Open: a value this SDK was
 * not generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value`
 * keeps the wire text, and writes back unchanged.
 */
@Serializable(with = SubscriptionPricingModel.Serializer::class)
class SubscriptionPricingModel private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** A volume pricing model. */
        VOLUME,
        /** A tiered pricing model. */
        TIERED,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<SubscriptionPricingModel>(
            KNOWN,
            { raw -> SubscriptionPricingModel(raw, Known._UNKNOWN) },
        )

    companion object {
        /** A volume pricing model. */
        @JvmField
        val VOLUME: SubscriptionPricingModel = SubscriptionPricingModel("VOLUME", Known.VOLUME)

        /** A tiered pricing model. */
        @JvmField
        val TIERED: SubscriptionPricingModel = SubscriptionPricingModel("TIERED", Known.TIERED)

        private val KNOWN: Map<String, SubscriptionPricingModel> =
            listOf(VOLUME, TIERED).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<SubscriptionPricingModel> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<SubscriptionPricingModel> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
