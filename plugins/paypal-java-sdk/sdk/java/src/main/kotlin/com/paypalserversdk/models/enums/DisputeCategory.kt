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
 * The condition that is covered for the transaction. Open: a value this SDK was not generated with
 * reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text,
 * and writes back unchanged.
 */
@Serializable(with = DisputeCategory.Serializer::class)
class DisputeCategory private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** The payer paid for an item that they did not receive. */
        ITEM_NOT_RECEIVED,
        /** The payer did not authorize the payment. */
        UNAUTHORIZED_TRANSACTION,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<DisputeCategory>(
            KNOWN,
            { raw -> DisputeCategory(raw, Known._UNKNOWN) },
        )

    companion object {
        /** The payer paid for an item that they did not receive. */
        @JvmField
        val ITEM_NOT_RECEIVED: DisputeCategory =
            DisputeCategory("ITEM_NOT_RECEIVED", Known.ITEM_NOT_RECEIVED)

        /** The payer did not authorize the payment. */
        @JvmField
        val UNAUTHORIZED_TRANSACTION: DisputeCategory =
            DisputeCategory("UNAUTHORIZED_TRANSACTION", Known.UNAUTHORIZED_TRANSACTION)

        private val KNOWN: Map<String, DisputeCategory> =
            listOf(ITEM_NOT_RECEIVED, UNAUTHORIZED_TRANSACTION).associateByTo(LinkedHashMap()) {
                constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<DisputeCategory> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<DisputeCategory> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
