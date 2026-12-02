package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Additional attributes associated with the use of this PayPal Wallet. */
@Serializable(with = PayPalWalletAttributes.Serializer::class)
@KeepGeneratedSerializer
class PayPalWalletAttributes
private constructor(
    @SerialName("customer")
    @get:JvmName("customer")
    val customer: PayPalWalletCustomerRequest? = null,
    /** Resource consolidating common request and response attributes for vaulting PayPal Wallet. */
    @SerialName("vault") @get:JvmName("vault") val vault: PayPalWalletVaultInstruction? = null,
) : JsonSerializable {

    interface FinalStage {
        fun customer(customer: PayPalWalletCustomerRequest?): FinalStage

        fun vault(vault: PayPalWalletVaultInstruction?): FinalStage

        fun build(): PayPalWalletAttributes
    }

    private class Builder : FinalStage {
        private var customer: PayPalWalletCustomerRequest? = null
        private var vault: PayPalWalletVaultInstruction? = null

        constructor()

        constructor(from: PayPalWalletAttributes) {
            customer = from.customer
            vault = from.vault
        }

        override fun customer(customer: PayPalWalletCustomerRequest?): Builder = apply {
            this.customer = customer
        }

        override fun vault(vault: PayPalWalletVaultInstruction?): Builder = apply {
            this.vault = vault
        }

        override fun build(): PayPalWalletAttributes =
            PayPalWalletAttributes(customer = customer, vault = vault)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PayPalWalletAttributes && customer == other.customer && vault == other.vault)

    override fun hashCode(): Int = Objects.hash(customer, vault)

    override fun toString(): String = "PayPalWalletAttributes{customer=$customer, vault=$vault}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PayPalWalletAttributes>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
