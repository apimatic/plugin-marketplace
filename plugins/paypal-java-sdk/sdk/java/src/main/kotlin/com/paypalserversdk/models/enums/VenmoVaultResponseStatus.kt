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
 * The vault status. Open: a value this SDK was not generated with reads as an instance whose
 * `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = VenmoVaultResponseStatus.Serializer::class)
class VenmoVaultResponseStatus private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * The payment source has been saved in your customer's vault. This vault status reflects
         * `/v3/vault` status.
         */
        VAULTED,
        /**
         * DEPRECATED. The payment source has been saved in your customer's vault. This status
         * applies to deprecated integration patterns and will not be returned for v3/vault
         * integrations.
         */
        CREATED,
        /**
         * Customer has approved the action of saving the specified payment_source into their vault.
         * Use v3/vault/payment-tokens with given setup_token to save the payment source in the
         * vault
         */
        APPROVED,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<VenmoVaultResponseStatus>(
            KNOWN,
            { raw -> VenmoVaultResponseStatus(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * The payment source has been saved in your customer's vault. This vault status reflects
         * `/v3/vault` status.
         */
        @JvmField
        val VAULTED: VenmoVaultResponseStatus = VenmoVaultResponseStatus("VAULTED", Known.VAULTED)

        /**
         * DEPRECATED. The payment source has been saved in your customer's vault. This status
         * applies to deprecated integration patterns and will not be returned for v3/vault
         * integrations.
         */
        @JvmField
        val CREATED: VenmoVaultResponseStatus = VenmoVaultResponseStatus("CREATED", Known.CREATED)

        /**
         * Customer has approved the action of saving the specified payment_source into their vault.
         * Use v3/vault/payment-tokens with given setup_token to save the payment source in the
         * vault
         */
        @JvmField
        val APPROVED: VenmoVaultResponseStatus =
            VenmoVaultResponseStatus("APPROVED", Known.APPROVED)

        private val KNOWN: Map<String, VenmoVaultResponseStatus> =
            listOf(VAULTED, CREATED, APPROVED).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<VenmoVaultResponseStatus> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<VenmoVaultResponseStatus> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
