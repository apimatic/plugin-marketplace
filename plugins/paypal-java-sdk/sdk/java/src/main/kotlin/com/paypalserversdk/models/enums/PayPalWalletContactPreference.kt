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
 * The preference to display the contact information (buyer’s shipping email & phone number) on
 * PayPal's checkout for easy merchant-buyer communication. Open: a value this SDK was not generated
 * with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire
 * text, and writes back unchanged.
 */
@Serializable(with = PayPalWalletContactPreference.Serializer::class)
class PayPalWalletContactPreference
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** The merchant can opt out of showing buyer's contact information on PayPal checkout. */
        NO_CONTACT_INFO,
        /**
         * The merchant allows buyer to add or update shipping contact information on the PayPal
         * checkout. Please ensure to use this updated information returned in
         * shipping.email_address and shipping.phone_number to contact your buyers.
         */
        UPDATE_CONTACT_INFO,
        /**
         * The buyer can only see but can not override merchant passed contact information
         * (shipping.email_address and shipping.phone_number) on PayPal checkout. NOTE: If you don't
         * pass the contact information, the behavior is the same as NO_CONTACT_INFO preference.
         */
        RETAIN_CONTACT_INFO,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<PayPalWalletContactPreference>(
            KNOWN,
            { raw -> PayPalWalletContactPreference(raw, Known._UNKNOWN) },
        )

    companion object {
        /** The merchant can opt out of showing buyer's contact information on PayPal checkout. */
        @JvmField
        val NO_CONTACT_INFO: PayPalWalletContactPreference =
            PayPalWalletContactPreference("NO_CONTACT_INFO", Known.NO_CONTACT_INFO)

        /**
         * The merchant allows buyer to add or update shipping contact information on the PayPal
         * checkout. Please ensure to use this updated information returned in
         * shipping.email_address and shipping.phone_number to contact your buyers.
         */
        @JvmField
        val UPDATE_CONTACT_INFO: PayPalWalletContactPreference =
            PayPalWalletContactPreference("UPDATE_CONTACT_INFO", Known.UPDATE_CONTACT_INFO)

        /**
         * The buyer can only see but can not override merchant passed contact information
         * (shipping.email_address and shipping.phone_number) on PayPal checkout. NOTE: If you don't
         * pass the contact information, the behavior is the same as NO_CONTACT_INFO preference.
         */
        @JvmField
        val RETAIN_CONTACT_INFO: PayPalWalletContactPreference =
            PayPalWalletContactPreference("RETAIN_CONTACT_INFO", Known.RETAIN_CONTACT_INFO)

        private val KNOWN: Map<String, PayPalWalletContactPreference> =
            listOf(NO_CONTACT_INFO, UPDATE_CONTACT_INFO, RETAIN_CONTACT_INFO).associateByTo(
                LinkedHashMap()
            ) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<PayPalWalletContactPreference> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<PayPalWalletContactPreference> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
