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
 * Vault Instruction on action to be performed after a successful payer approval. Open: a value this
 * SDK was not generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose
 * `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = VaultInstructionAction.Serializer::class)
class VaultInstructionAction private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * Vault the payment method after API caller performs a successful POST on Payment Tokens.
         */
        ON_CREATE_PAYMENT_TOKENS,
        /** Vault the payment method on successful payer authentication and approval. */
        ON_PAYER_APPROVAL,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<VaultInstructionAction>(
            KNOWN,
            { raw -> VaultInstructionAction(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * Vault the payment method after API caller performs a successful POST on Payment Tokens.
         */
        @JvmField
        val ON_CREATE_PAYMENT_TOKENS: VaultInstructionAction =
            VaultInstructionAction("ON_CREATE_PAYMENT_TOKENS", Known.ON_CREATE_PAYMENT_TOKENS)

        /** Vault the payment method on successful payer authentication and approval. */
        @JvmField
        val ON_PAYER_APPROVAL: VaultInstructionAction =
            VaultInstructionAction("ON_PAYER_APPROVAL", Known.ON_PAYER_APPROVAL)

        private val KNOWN: Map<String, VaultInstructionAction> =
            listOf(ON_CREATE_PAYMENT_TOKENS, ON_PAYER_APPROVAL).associateByTo(LinkedHashMap()) {
                constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<VaultInstructionAction> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<VaultInstructionAction> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
