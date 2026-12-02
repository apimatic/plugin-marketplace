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
 * Authentication Method which is used for the card transaction. Open: a value this SDK was not
 * generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps
 * the wire text, and writes back unchanged.
 */
@Serializable(with = GooglePayAuthenticationMethod.Serializer::class)
class GooglePayAuthenticationMethod
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * This authentication method is associated with payment cards stored on file with the
         * user's Google Account. Returned payment data includes primary account number (PAN) with
         * the expiration month and the expiration year.
         */
        PAN_ONLY,
        /**
         * Returned payment data includes a 3-D Secure (3DS) cryptogram generated on the device. ->
         * If authentication_method=CRYPTOGRAM, it is required that 'cryptogram' parameter in the
         * request has a valid 3-D Secure (3DS) cryptogram generated on the device.
         */
        CRYPTOGRAM_3_DS,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<GooglePayAuthenticationMethod>(
            KNOWN,
            { raw -> GooglePayAuthenticationMethod(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * This authentication method is associated with payment cards stored on file with the
         * user's Google Account. Returned payment data includes primary account number (PAN) with
         * the expiration month and the expiration year.
         */
        @JvmField
        val PAN_ONLY: GooglePayAuthenticationMethod =
            GooglePayAuthenticationMethod("PAN_ONLY", Known.PAN_ONLY)

        /**
         * Returned payment data includes a 3-D Secure (3DS) cryptogram generated on the device. ->
         * If authentication_method=CRYPTOGRAM, it is required that 'cryptogram' parameter in the
         * request has a valid 3-D Secure (3DS) cryptogram generated on the device.
         */
        @JvmField
        val CRYPTOGRAM_3_DS: GooglePayAuthenticationMethod =
            GooglePayAuthenticationMethod("CRYPTOGRAM_3DS", Known.CRYPTOGRAM_3_DS)

        private val KNOWN: Map<String, GooglePayAuthenticationMethod> =
            listOf(PAN_ONLY, CRYPTOGRAM_3_DS).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<GooglePayAuthenticationMethod> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<GooglePayAuthenticationMethod> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
