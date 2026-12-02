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
 * Indicates the type of the stored payment_source payment. Open: a value this SDK was not generated
 * with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire
 * text, and writes back unchanged.
 */
@Serializable(with = StoredPaymentSourcePaymentType.Serializer::class)
class StoredPaymentSourcePaymentType
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** One Time payment such as online purchase or donation. (e.g. Checkout with one-click). */
        ONE_TIME,
        /**
         * Payment which is part of a series of payments with fixed or variable amounts, following a
         * fixed time interval. (e.g. Subscription payments).
         */
        RECURRING,
        /**
         * Payment which is part of a series of payments that occur on a non-fixed schedule and/or
         * have variable amounts. (e.g. Account Topup payments).
         */
        UNSCHEDULED,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<StoredPaymentSourcePaymentType>(
            KNOWN,
            { raw -> StoredPaymentSourcePaymentType(raw, Known._UNKNOWN) },
        )

    companion object {
        /** One Time payment such as online purchase or donation. (e.g. Checkout with one-click). */
        @JvmField
        val ONE_TIME: StoredPaymentSourcePaymentType =
            StoredPaymentSourcePaymentType("ONE_TIME", Known.ONE_TIME)

        /**
         * Payment which is part of a series of payments with fixed or variable amounts, following a
         * fixed time interval. (e.g. Subscription payments).
         */
        @JvmField
        val RECURRING: StoredPaymentSourcePaymentType =
            StoredPaymentSourcePaymentType("RECURRING", Known.RECURRING)

        /**
         * Payment which is part of a series of payments that occur on a non-fixed schedule and/or
         * have variable amounts. (e.g. Account Topup payments).
         */
        @JvmField
        val UNSCHEDULED: StoredPaymentSourcePaymentType =
            StoredPaymentSourcePaymentType("UNSCHEDULED", Known.UNSCHEDULED)

        private val KNOWN: Map<String, StoredPaymentSourcePaymentType> =
            listOf(ONE_TIME, RECURRING, UNSCHEDULED).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<StoredPaymentSourcePaymentType> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<StoredPaymentSourcePaymentType> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
