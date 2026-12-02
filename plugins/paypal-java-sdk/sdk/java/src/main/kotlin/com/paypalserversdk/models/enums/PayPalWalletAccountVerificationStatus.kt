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
 * The account status indicates whether the buyer has verified the financial details associated with
 * their PayPal account. Open: a value this SDK was not generated with reads as an instance whose
 * `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = PayPalWalletAccountVerificationStatus.Serializer::class)
class PayPalWalletAccountVerificationStatus
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * The buyer has completed the verification of the financial details associated with this
         * PayPal account. For example: confirming their bank account.
         */
        VERIFIED,
        /**
         * The buyer has not completed the verification of the financial details associated with
         * this PayPal account. For example: confirming their bank account.
         */
        UNVERIFIED,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<PayPalWalletAccountVerificationStatus>(
            KNOWN,
            { raw -> PayPalWalletAccountVerificationStatus(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * The buyer has completed the verification of the financial details associated with this
         * PayPal account. For example: confirming their bank account.
         */
        @JvmField
        val VERIFIED: PayPalWalletAccountVerificationStatus =
            PayPalWalletAccountVerificationStatus("VERIFIED", Known.VERIFIED)

        /**
         * The buyer has not completed the verification of the financial details associated with
         * this PayPal account. For example: confirming their bank account.
         */
        @JvmField
        val UNVERIFIED: PayPalWalletAccountVerificationStatus =
            PayPalWalletAccountVerificationStatus("UNVERIFIED", Known.UNVERIFIED)

        private val KNOWN: Map<String, PayPalWalletAccountVerificationStatus> =
            listOf(VERIFIED, UNVERIFIED).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<PayPalWalletAccountVerificationStatus> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<PayPalWalletAccountVerificationStatus> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
