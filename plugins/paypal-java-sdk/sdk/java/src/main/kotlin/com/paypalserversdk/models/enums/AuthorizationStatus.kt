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
 * The status for the authorized payment. Open: a value this SDK was not generated with reads as an
 * instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes
 * back unchanged.
 */
@Serializable(with = AuthorizationStatus.Serializer::class)
class AuthorizationStatus private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * The authorized payment is created. No captured payments have been made for this
         * authorized payment.
         */
        CREATED,
        /**
         * The authorized payment has one or more captures against it. The sum of these captured
         * payments is greater than the amount of the original authorized payment.
         */
        CAPTURED,
        /** PayPal cannot authorize funds for this authorized payment. */
        DENIED,
        /**
         * A captured payment was made for the authorized payment for an amount that is less than
         * the amount of the original authorized payment.
         */
        PARTIALLY_CAPTURED,
        /**
         * The authorized payment was voided. No more captured payments can be made against this
         * authorized payment.
         */
        VOIDED,
        /**
         * The created authorization is in pending state. For more information, see status.details.
         */
        PENDING,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<AuthorizationStatus>(
            KNOWN,
            { raw -> AuthorizationStatus(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * The authorized payment is created. No captured payments have been made for this
         * authorized payment.
         */
        @JvmField val CREATED: AuthorizationStatus = AuthorizationStatus("CREATED", Known.CREATED)

        /**
         * The authorized payment has one or more captures against it. The sum of these captured
         * payments is greater than the amount of the original authorized payment.
         */
        @JvmField
        val CAPTURED: AuthorizationStatus = AuthorizationStatus("CAPTURED", Known.CAPTURED)

        /** PayPal cannot authorize funds for this authorized payment. */
        @JvmField val DENIED: AuthorizationStatus = AuthorizationStatus("DENIED", Known.DENIED)

        /**
         * A captured payment was made for the authorized payment for an amount that is less than
         * the amount of the original authorized payment.
         */
        @JvmField
        val PARTIALLY_CAPTURED: AuthorizationStatus =
            AuthorizationStatus("PARTIALLY_CAPTURED", Known.PARTIALLY_CAPTURED)

        /**
         * The authorized payment was voided. No more captured payments can be made against this
         * authorized payment.
         */
        @JvmField val VOIDED: AuthorizationStatus = AuthorizationStatus("VOIDED", Known.VOIDED)

        /**
         * The created authorization is in pending state. For more information, see status.details.
         */
        @JvmField val PENDING: AuthorizationStatus = AuthorizationStatus("PENDING", Known.PENDING)

        private val KNOWN: Map<String, AuthorizationStatus> =
            listOf(CREATED, CAPTURED, DENIED, PARTIALLY_CAPTURED, VOIDED, PENDING).associateByTo(
                LinkedHashMap()
            ) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<AuthorizationStatus> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<AuthorizationStatus> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
