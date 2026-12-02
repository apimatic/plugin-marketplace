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
 * Status of Authentication eligibility. Open: a value this SDK was not generated with reads as an
 * instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes
 * back unchanged.
 */
@Serializable(with = AuthenticationEligibilityStatus.Serializer::class)
class AuthenticationEligibilityStatus
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** Yes. The bank is participating in 3-D Secure protocol and will return the ACSUrl. */
        Y,
        /** No. The bank is not participating in 3-D Secure protocol. */
        N,
        /**
         * Unavailable. The DS or ACS is not available for authentication at the time of the
         * request.
         */
        U,
        /** Bypass. The merchant authentication rule is triggered to bypass authentication. */
        B,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<AuthenticationEligibilityStatus>(
            KNOWN,
            { raw -> AuthenticationEligibilityStatus(raw, Known._UNKNOWN) },
        )

    companion object {
        /** Yes. The bank is participating in 3-D Secure protocol and will return the ACSUrl. */
        @JvmField
        val Y: AuthenticationEligibilityStatus = AuthenticationEligibilityStatus("Y", Known.Y)

        /** No. The bank is not participating in 3-D Secure protocol. */
        @JvmField
        val N: AuthenticationEligibilityStatus = AuthenticationEligibilityStatus("N", Known.N)

        /**
         * Unavailable. The DS or ACS is not available for authentication at the time of the
         * request.
         */
        @JvmField
        val U: AuthenticationEligibilityStatus = AuthenticationEligibilityStatus("U", Known.U)

        /** Bypass. The merchant authentication rule is triggered to bypass authentication. */
        @JvmField
        val B: AuthenticationEligibilityStatus = AuthenticationEligibilityStatus("B", Known.B)

        private val KNOWN: Map<String, AuthenticationEligibilityStatus> =
            listOf(Y, N, U, B).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<AuthenticationEligibilityStatus> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<AuthenticationEligibilityStatus> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
