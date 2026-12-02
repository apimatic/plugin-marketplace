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
 * Indicates if this is a `first` or `subsequent` payment using a stored payment source (also
 * referred to as stored credential or card on file). Open: a value this SDK was not generated with
 * reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text,
 * and writes back unchanged.
 */
@Serializable(with = StoredPaymentSourceUsageType.Serializer::class)
class StoredPaymentSourceUsageType
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * Indicates the Initial/First payment with a payment_source that is intended to be stored
         * upon successful processing of the payment.
         */
        FIRST,
        /**
         * Indicates a payment using a stored payment_source which has been successfully used
         * previously for a payment.
         */
        SUBSEQUENT,
        /**
         * Indicates that PayPal will derive the value of `FIRST` or `SUBSEQUENT` based on data
         * available to PayPal.
         */
        DERIVED,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<StoredPaymentSourceUsageType>(
            KNOWN,
            { raw -> StoredPaymentSourceUsageType(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * Indicates the Initial/First payment with a payment_source that is intended to be stored
         * upon successful processing of the payment.
         */
        @JvmField
        val FIRST: StoredPaymentSourceUsageType = StoredPaymentSourceUsageType("FIRST", Known.FIRST)

        /**
         * Indicates a payment using a stored payment_source which has been successfully used
         * previously for a payment.
         */
        @JvmField
        val SUBSEQUENT: StoredPaymentSourceUsageType =
            StoredPaymentSourceUsageType("SUBSEQUENT", Known.SUBSEQUENT)

        /**
         * Indicates that PayPal will derive the value of `FIRST` or `SUBSEQUENT` based on data
         * available to PayPal.
         */
        @JvmField
        val DERIVED: StoredPaymentSourceUsageType =
            StoredPaymentSourceUsageType("DERIVED", Known.DERIVED)

        private val KNOWN: Map<String, StoredPaymentSourceUsageType> =
            listOf(FIRST, SUBSEQUENT, DERIVED).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<StoredPaymentSourceUsageType> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<StoredPaymentSourceUsageType> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
