package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Additional attributes associated with apple pay. */
@Serializable(with = ApplePayAttributes.Serializer::class)
@KeepGeneratedSerializer
class ApplePayAttributes
private constructor(
    /**
     * This object represents a merchant’s customer, allowing them to store contact details, and
     * track all payments associated with the same customer.
     */
    @SerialName("customer") @get:JvmName("customer") val customer: CustomerInformation? = null,
    /**
     * Base vaulting specification. The object can be extended for specific use cases within each
     * payment_source that supports vaulting.
     */
    @SerialName("vault") @get:JvmName("vault") val vault: VaultInstruction? = null,
) : JsonSerializable {

    interface FinalStage {
        fun customer(customer: CustomerInformation?): FinalStage

        fun vault(vault: VaultInstruction?): FinalStage

        fun build(): ApplePayAttributes
    }

    private class Builder : FinalStage {
        private var customer: CustomerInformation? = null
        private var vault: VaultInstruction? = null

        constructor()

        constructor(from: ApplePayAttributes) {
            customer = from.customer
            vault = from.vault
        }

        override fun customer(customer: CustomerInformation?): Builder = apply {
            this.customer = customer
        }

        override fun vault(vault: VaultInstruction?): Builder = apply { this.vault = vault }

        override fun build(): ApplePayAttributes =
            ApplePayAttributes(customer = customer, vault = vault)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ApplePayAttributes && customer == other.customer && vault == other.vault)

    override fun hashCode(): Int = Objects.hash(customer, vault)

    override fun toString(): String = "ApplePayAttributes{customer=$customer, vault=$vault}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ApplePayAttributes>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
