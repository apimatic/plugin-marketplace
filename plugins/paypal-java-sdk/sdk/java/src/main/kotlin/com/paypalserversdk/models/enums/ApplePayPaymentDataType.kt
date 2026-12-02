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
 * Indicates the type of payment data passed, in case of Non China the payment data is 3DSECURE and
 * for China it is EMV. Open: a value this SDK was not generated with reads as an instance whose
 * `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = ApplePayPaymentDataType.Serializer::class)
class ApplePayPaymentDataType private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * The card was authenticated using 3D Secure (3DS) authentication scheme. While using this
         * value make sure to populate cryptogram and eci_indicator as part of payment data..
         */
        _3_DSECURE,
        /**
         * The card was authenticated using EMV method, which is applicable for China. While using
         * this value make sure to pass emv_data and pin as part of payment data.
         */
        EMV,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<ApplePayPaymentDataType>(
            KNOWN,
            { raw -> ApplePayPaymentDataType(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * The card was authenticated using 3D Secure (3DS) authentication scheme. While using this
         * value make sure to populate cryptogram and eci_indicator as part of payment data..
         */
        @JvmField
        val _3_DSECURE: ApplePayPaymentDataType =
            ApplePayPaymentDataType("3DSECURE", Known._3_DSECURE)

        /**
         * The card was authenticated using EMV method, which is applicable for China. While using
         * this value make sure to pass emv_data and pin as part of payment data.
         */
        @JvmField val EMV: ApplePayPaymentDataType = ApplePayPaymentDataType("EMV", Known.EMV)

        private val KNOWN: Map<String, ApplePayPaymentDataType> =
            listOf(_3_DSECURE, EMV).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<ApplePayPaymentDataType> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<ApplePayPaymentDataType> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
