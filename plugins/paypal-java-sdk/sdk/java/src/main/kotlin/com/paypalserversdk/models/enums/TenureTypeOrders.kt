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
 * The tenure type of the billing cycle identifies if the billing cycle is a trial(free or
 * discounted) or regular billing cycle. Open: a value this SDK was not generated with reads as an
 * instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes
 * back unchanged.
 */
@Serializable(with = TenureTypeOrders.Serializer::class)
class TenureTypeOrders private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** A regular billing cycle to identify recurring charges for the billing agreement. */
        REGULAR,
        /**
         * A trial billing cycle to identify free or discounted charge for the billing agreement.
         * Free trails will not have a price object in pricing scheme where as a discounted trial
         * would have a discounted price compared to regular billing cycle.
         */
        TRIAL,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<TenureTypeOrders>(
            KNOWN,
            { raw -> TenureTypeOrders(raw, Known._UNKNOWN) },
        )

    companion object {
        /** A regular billing cycle to identify recurring charges for the billing agreement. */
        @JvmField val REGULAR: TenureTypeOrders = TenureTypeOrders("REGULAR", Known.REGULAR)

        /**
         * A trial billing cycle to identify free or discounted charge for the billing agreement.
         * Free trails will not have a price object in pricing scheme where as a discounted trial
         * would have a discounted price compared to regular billing cycle.
         */
        @JvmField val TRIAL: TenureTypeOrders = TenureTypeOrders("TRIAL", Known.TRIAL)

        private val KNOWN: Map<String, TenureTypeOrders> =
            listOf(REGULAR, TRIAL).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<TenureTypeOrders> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<TenureTypeOrders> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
