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
 * A classification for the method of purchase fulfillment. Open: a value this SDK was not generated
 * with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire
 * text, and writes back unchanged.
 */
@Serializable(with = ShippingType.Serializer::class)
class ShippingType private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** The payer intends to receive the items at a specified address. */
        SHIPPING,
        /**
         * DEPRECATED. To ensure that seller protection is correctly assigned, please use
         * 'PICKUP_IN_STORE' or 'PICKUP_FROM_PERSON' instead. Currently, this field indicates that
         * the payer intends to pick up the items at a specified address (ie. a store address).
         */
        PICKUP,
        /**
         * The payer intends to pick up the item(s) from the payee's physical store. Also termed as
         * BOPIS, "Buy Online, Pick-up in Store". Seller protection is provided with this option.
         */
        PICKUP_IN_STORE,
        /**
         * The payer intends to pick up the item(s) from the payee in person. Also termed as BOPIP,
         * "Buy Online, Pick-up in Person". Seller protection is not available, since the payer is
         * receiving the item from the payee in person, and can validate the item prior to payment.
         */
        PICKUP_FROM_PERSON,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<ShippingType>(KNOWN, { raw -> ShippingType(raw, Known._UNKNOWN) })

    companion object {
        /** The payer intends to receive the items at a specified address. */
        @JvmField val SHIPPING: ShippingType = ShippingType("SHIPPING", Known.SHIPPING)

        /**
         * DEPRECATED. To ensure that seller protection is correctly assigned, please use
         * 'PICKUP_IN_STORE' or 'PICKUP_FROM_PERSON' instead. Currently, this field indicates that
         * the payer intends to pick up the items at a specified address (ie. a store address).
         */
        @JvmField val PICKUP: ShippingType = ShippingType("PICKUP", Known.PICKUP)

        /**
         * The payer intends to pick up the item(s) from the payee's physical store. Also termed as
         * BOPIS, "Buy Online, Pick-up in Store". Seller protection is provided with this option.
         */
        @JvmField
        val PICKUP_IN_STORE: ShippingType = ShippingType("PICKUP_IN_STORE", Known.PICKUP_IN_STORE)

        /**
         * The payer intends to pick up the item(s) from the payee in person. Also termed as BOPIP,
         * "Buy Online, Pick-up in Person". Seller protection is not available, since the payer is
         * receiving the item from the payee in person, and can validate the item prior to payment.
         */
        @JvmField
        val PICKUP_FROM_PERSON: ShippingType =
            ShippingType("PICKUP_FROM_PERSON", Known.PICKUP_FROM_PERSON)

        private val KNOWN: Map<String, ShippingType> =
            listOf(SHIPPING, PICKUP, PICKUP_IN_STORE, PICKUP_FROM_PERSON).associateByTo(
                LinkedHashMap()
            ) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<ShippingType> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<ShippingType> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
