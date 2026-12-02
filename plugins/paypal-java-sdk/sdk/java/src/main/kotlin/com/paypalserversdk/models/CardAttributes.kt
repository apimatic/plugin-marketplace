package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Additional attributes associated with the use of this card. */
@Serializable(with = CardAttributes.Serializer::class)
@KeepGeneratedSerializer
class CardAttributes
private constructor(
    /** The details about a customer in PayPal's system of record. */
    @SerialName("customer") @get:JvmName("customer") val customer: CardCustomerInformation? = null,
    /**
     * Basic vault instruction specification that can be extended by specific payment sources that
     * supports vaulting.
     */
    @SerialName("vault") @get:JvmName("vault") val vault: VaultInstructionBase? = null,
    /**
     * The API caller can opt in to verify the card through PayPal offered verification services
     * (e.g. Smart Dollar Auth, 3DS).
     */
    @SerialName("verification")
    @get:JvmName("verification")
    val verification: CardVerificationOrders? = null,
) : JsonSerializable {

    interface FinalStage {
        fun customer(customer: CardCustomerInformation?): FinalStage

        fun vault(vault: VaultInstructionBase?): FinalStage

        fun verification(verification: CardVerificationOrders?): FinalStage

        fun build(): CardAttributes
    }

    private class Builder : FinalStage {
        private var customer: CardCustomerInformation? = null
        private var vault: VaultInstructionBase? = null
        private var verification: CardVerificationOrders? = null

        constructor()

        constructor(from: CardAttributes) {
            customer = from.customer
            vault = from.vault
            verification = from.verification
        }

        override fun customer(customer: CardCustomerInformation?): Builder = apply {
            this.customer = customer
        }

        override fun vault(vault: VaultInstructionBase?): Builder = apply { this.vault = vault }

        override fun verification(verification: CardVerificationOrders?): Builder = apply {
            this.verification = verification
        }

        override fun build(): CardAttributes =
            CardAttributes(customer = customer, vault = vault, verification = verification)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CardAttributes &&
                customer == other.customer &&
                vault == other.vault &&
                verification == other.verification)

    override fun hashCode(): Int = Objects.hash(customer, vault, verification)

    override fun toString(): String =
        "CardAttributes{customer=$customer, vault=$vault, verification=$verification}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CardAttributes>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
