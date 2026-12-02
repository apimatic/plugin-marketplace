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
 * The status of the item shipment. Open: a value this SDK was not generated with reads as an
 * instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes
 * back unchanged.
 */
@Serializable(with = OrderTrackerStatus.Serializer::class)
class OrderTrackerStatus private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** The shipment was cancelled and the tracking number no longer applies. */
        CANCELLED,
        /**
         * The merchant has assigned a tracking number to the items being shipped from the Order.
         * This does not correspond to the carrier's actual status for the shipment. The latest
         * status of the parcel must be retrieved from the carrier.
         */
        SHIPPED,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<OrderTrackerStatus>(
            KNOWN,
            { raw -> OrderTrackerStatus(raw, Known._UNKNOWN) },
        )

    companion object {
        /** The shipment was cancelled and the tracking number no longer applies. */
        @JvmField
        val CANCELLED: OrderTrackerStatus = OrderTrackerStatus("CANCELLED", Known.CANCELLED)

        /**
         * The merchant has assigned a tracking number to the items being shipped from the Order.
         * This does not correspond to the carrier's actual status for the shipment. The latest
         * status of the parcel must be retrieved from the carrier.
         */
        @JvmField val SHIPPED: OrderTrackerStatus = OrderTrackerStatus("SHIPPED", Known.SHIPPED)

        private val KNOWN: Map<String, OrderTrackerStatus> =
            listOf(CANCELLED, SHIPPED).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<OrderTrackerStatus> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<OrderTrackerStatus> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
