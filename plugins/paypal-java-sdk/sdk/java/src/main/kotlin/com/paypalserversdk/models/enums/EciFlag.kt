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
 * Electronic Commerce Indicator (ECI). The ECI value is part of the 2 data elements that indicate
 * the transaction was processed electronically. This should be passed on the authorization
 * transaction to the Gateway/Processor. Open: a value this SDK was not generated with reads as an
 * instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes
 * back unchanged.
 */
@Serializable(with = EciFlag.Serializer::class)
class EciFlag private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** Mastercard non-3-D Secure transaction. */
        MASTERCARD_NON_3_D_SECURE_TRANSACTION,
        /** Mastercard attempted authentication transaction. */
        MASTERCARD_ATTEMPTED_AUTHENTICATION_TRANSACTION,
        /** Mastercard fully authenticated transaction. */
        MASTERCARD_FULLY_AUTHENTICATED_TRANSACTION,
        /** VISA, AMEX, JCB, DINERS CLUB fully authenticated transaction. */
        FULLY_AUTHENTICATED_TRANSACTION,
        /** VISA, AMEX, JCB, DINERS CLUB attempted authentication transaction. */
        ATTEMPTED_AUTHENTICATION_TRANSACTION,
        /** VISA, AMEX, JCB, DINERS CLUB non-3-D Secure transaction. */
        NON_3_D_SECURE_TRANSACTION,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<EciFlag>(KNOWN, { raw -> EciFlag(raw, Known._UNKNOWN) })

    companion object {
        /** Mastercard non-3-D Secure transaction. */
        @JvmField
        val MASTERCARD_NON_3_D_SECURE_TRANSACTION: EciFlag =
            EciFlag(
                "MASTERCARD_NON_3D_SECURE_TRANSACTION",
                Known.MASTERCARD_NON_3_D_SECURE_TRANSACTION,
            )

        /** Mastercard attempted authentication transaction. */
        @JvmField
        val MASTERCARD_ATTEMPTED_AUTHENTICATION_TRANSACTION: EciFlag =
            EciFlag(
                "MASTERCARD_ATTEMPTED_AUTHENTICATION_TRANSACTION",
                Known.MASTERCARD_ATTEMPTED_AUTHENTICATION_TRANSACTION,
            )

        /** Mastercard fully authenticated transaction. */
        @JvmField
        val MASTERCARD_FULLY_AUTHENTICATED_TRANSACTION: EciFlag =
            EciFlag(
                "MASTERCARD_FULLY_AUTHENTICATED_TRANSACTION",
                Known.MASTERCARD_FULLY_AUTHENTICATED_TRANSACTION,
            )

        /** VISA, AMEX, JCB, DINERS CLUB fully authenticated transaction. */
        @JvmField
        val FULLY_AUTHENTICATED_TRANSACTION: EciFlag =
            EciFlag("FULLY_AUTHENTICATED_TRANSACTION", Known.FULLY_AUTHENTICATED_TRANSACTION)

        /** VISA, AMEX, JCB, DINERS CLUB attempted authentication transaction. */
        @JvmField
        val ATTEMPTED_AUTHENTICATION_TRANSACTION: EciFlag =
            EciFlag(
                "ATTEMPTED_AUTHENTICATION_TRANSACTION",
                Known.ATTEMPTED_AUTHENTICATION_TRANSACTION,
            )

        /** VISA, AMEX, JCB, DINERS CLUB non-3-D Secure transaction. */
        @JvmField
        val NON_3_D_SECURE_TRANSACTION: EciFlag =
            EciFlag("NON_3D_SECURE_TRANSACTION", Known.NON_3_D_SECURE_TRANSACTION)

        private val KNOWN: Map<String, EciFlag> =
            listOf(
                    MASTERCARD_NON_3_D_SECURE_TRANSACTION,
                    MASTERCARD_ATTEMPTED_AUTHENTICATION_TRANSACTION,
                    MASTERCARD_FULLY_AUTHENTICATED_TRANSACTION,
                    FULLY_AUTHENTICATED_TRANSACTION,
                    ATTEMPTED_AUTHENTICATION_TRANSACTION,
                    NON_3_D_SECURE_TRANSACTION,
                )
                .associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<EciFlag> = Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<EciFlag> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
