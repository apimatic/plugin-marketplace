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
 * The PayPal reference ID type. Open: a value this SDK was not generated with reads as an instance
 * whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back
 * unchanged.
 */
@Serializable(with = PayPalReferenceIdType.Serializer::class)
class PayPalReferenceIdType private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** An order ID. */
        ODR,
        /** A transaction ID. */
        TXN,
        /** A subscription ID. */
        SUB,
        /** A pre-approved payment ID. */
        PAP,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<PayPalReferenceIdType>(
            KNOWN,
            { raw -> PayPalReferenceIdType(raw, Known._UNKNOWN) },
        )

    companion object {
        /** An order ID. */
        @JvmField val ODR: PayPalReferenceIdType = PayPalReferenceIdType("ODR", Known.ODR)

        /** A transaction ID. */
        @JvmField val TXN: PayPalReferenceIdType = PayPalReferenceIdType("TXN", Known.TXN)

        /** A subscription ID. */
        @JvmField val SUB: PayPalReferenceIdType = PayPalReferenceIdType("SUB", Known.SUB)

        /** A pre-approved payment ID. */
        @JvmField val PAP: PayPalReferenceIdType = PayPalReferenceIdType("PAP", Known.PAP)

        private val KNOWN: Map<String, PayPalReferenceIdType> =
            listOf(ODR, TXN, SUB, PAP).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<PayPalReferenceIdType> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<PayPalReferenceIdType> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
