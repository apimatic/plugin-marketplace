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
 * The status of the payment token. Open: a value this SDK was not generated with reads as an
 * instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes
 * back unchanged.
 */
@Serializable(with = PaymentTokenStatus.Serializer::class)
class PaymentTokenStatus private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * A setup token is initialized with minimal information, more data must be added to the
         * setup-token to be vaulted
         */
        CREATED,
        /** A contingency on payer approval is required before the payment method can be saved. */
        PAYER_ACTION_REQUIRED,
        /**
         * Setup token is ready to be vaulted. If a buyer approval contigency was returned, it is
         * has been approved.
         */
        APPROVED,
        /** The payment token has been vaulted. */
        VAULTED,
        /** A vaulted payment method token has been tokenized for short term (one time) use. */
        TOKENIZED,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<PaymentTokenStatus>(
            KNOWN,
            { raw -> PaymentTokenStatus(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * A setup token is initialized with minimal information, more data must be added to the
         * setup-token to be vaulted
         */
        @JvmField val CREATED: PaymentTokenStatus = PaymentTokenStatus("CREATED", Known.CREATED)

        /** A contingency on payer approval is required before the payment method can be saved. */
        @JvmField
        val PAYER_ACTION_REQUIRED: PaymentTokenStatus =
            PaymentTokenStatus("PAYER_ACTION_REQUIRED", Known.PAYER_ACTION_REQUIRED)

        /**
         * Setup token is ready to be vaulted. If a buyer approval contigency was returned, it is
         * has been approved.
         */
        @JvmField val APPROVED: PaymentTokenStatus = PaymentTokenStatus("APPROVED", Known.APPROVED)

        /** The payment token has been vaulted. */
        @JvmField val VAULTED: PaymentTokenStatus = PaymentTokenStatus("VAULTED", Known.VAULTED)

        /** A vaulted payment method token has been tokenized for short term (one time) use. */
        @JvmField
        val TOKENIZED: PaymentTokenStatus = PaymentTokenStatus("TOKENIZED", Known.TOKENIZED)

        private val KNOWN: Map<String, PaymentTokenStatus> =
            listOf(CREATED, PAYER_ACTION_REQUIRED, APPROVED, VAULTED, TOKENIZED).associateByTo(
                LinkedHashMap()
            ) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<PaymentTokenStatus> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<PaymentTokenStatus> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
