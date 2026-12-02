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
 * The item category type. Open: a value this SDK was not generated with reads as an instance whose
 * `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = ItemCategory.Serializer::class)
class ItemCategory private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * Goods that are stored, delivered, and used in their electronic format. This value is not
         * currently supported for API callers that leverage the PayPal for Commerce Platform
         * product.
         */
        DIGITAL_GOODS,
        /** A tangible item that can be shipped with proof of delivery. */
        PHYSICAL_GOODS,
        /**
         * A contribution or gift for which no good or service is exchanged, usually to a not for
         * profit organization.
         */
        DONATION,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<ItemCategory>(KNOWN, { raw -> ItemCategory(raw, Known._UNKNOWN) })

    companion object {
        /**
         * Goods that are stored, delivered, and used in their electronic format. This value is not
         * currently supported for API callers that leverage the PayPal for Commerce Platform
         * product.
         */
        @JvmField
        val DIGITAL_GOODS: ItemCategory = ItemCategory("DIGITAL_GOODS", Known.DIGITAL_GOODS)

        /** A tangible item that can be shipped with proof of delivery. */
        @JvmField
        val PHYSICAL_GOODS: ItemCategory = ItemCategory("PHYSICAL_GOODS", Known.PHYSICAL_GOODS)

        /**
         * A contribution or gift for which no good or service is exchanged, usually to a not for
         * profit organization.
         */
        @JvmField val DONATION: ItemCategory = ItemCategory("DONATION", Known.DONATION)

        private val KNOWN: Map<String, ItemCategory> =
            listOf(DIGITAL_GOODS, PHYSICAL_GOODS, DONATION).associateByTo(LinkedHashMap()) {
                constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<ItemCategory> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<ItemCategory> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
