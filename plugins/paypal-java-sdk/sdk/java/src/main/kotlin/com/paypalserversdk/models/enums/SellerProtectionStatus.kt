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
 * Indicates whether the transaction is eligible for seller protection. For information, see
 * [PayPal Seller Protection for Merchants](https://www.paypal.com/us/webapps/mpp/security/seller-protection).
 * Open: a value this SDK was not generated with reads as an instance whose `known()` is
 * `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = SellerProtectionStatus.Serializer::class)
class SellerProtectionStatus private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * Your PayPal balance remains intact if the customer claims that they did not receive an
         * item or the account holder claims that they did not authorize the payment.
         */
        ELIGIBLE,
        /**
         * Your PayPal balance remains intact if the customer claims that they did not receive an
         * item.
         */
        PARTIALLY_ELIGIBLE,
        /** This transaction is not eligible for seller protection. */
        NOT_ELIGIBLE,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<SellerProtectionStatus>(
            KNOWN,
            { raw -> SellerProtectionStatus(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * Your PayPal balance remains intact if the customer claims that they did not receive an
         * item or the account holder claims that they did not authorize the payment.
         */
        @JvmField
        val ELIGIBLE: SellerProtectionStatus = SellerProtectionStatus("ELIGIBLE", Known.ELIGIBLE)

        /**
         * Your PayPal balance remains intact if the customer claims that they did not receive an
         * item.
         */
        @JvmField
        val PARTIALLY_ELIGIBLE: SellerProtectionStatus =
            SellerProtectionStatus("PARTIALLY_ELIGIBLE", Known.PARTIALLY_ELIGIBLE)

        /** This transaction is not eligible for seller protection. */
        @JvmField
        val NOT_ELIGIBLE: SellerProtectionStatus =
            SellerProtectionStatus("NOT_ELIGIBLE", Known.NOT_ELIGIBLE)

        private val KNOWN: Map<String, SellerProtectionStatus> =
            listOf(ELIGIBLE, PARTIALLY_ELIGIBLE, NOT_ELIGIBLE).associateByTo(LinkedHashMap()) {
                constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<SellerProtectionStatus> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<SellerProtectionStatus> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
