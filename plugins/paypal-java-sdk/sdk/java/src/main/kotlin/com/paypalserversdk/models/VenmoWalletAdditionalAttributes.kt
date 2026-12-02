package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Additional attributes associated with the use of this Venmo Wallet. */
@Serializable(with = VenmoWalletAdditionalAttributes.Serializer::class)
@KeepGeneratedSerializer
class VenmoWalletAdditionalAttributes
private constructor(
    /** The details about a customer in PayPal's system of record. */
    @SerialName("customer")
    @get:JvmName("customer")
    val customer: VenmoWalletCustomerInformation? = null,
    /** Resource consolidating common request and response attirbutes for vaulting Venmo Wallet. */
    @SerialName("vault") @get:JvmName("vault") val vault: VenmoWalletVaultAttributes? = null,
) : JsonSerializable {

    interface FinalStage {
        fun customer(customer: VenmoWalletCustomerInformation?): FinalStage

        fun vault(vault: VenmoWalletVaultAttributes?): FinalStage

        fun build(): VenmoWalletAdditionalAttributes
    }

    private class Builder : FinalStage {
        private var customer: VenmoWalletCustomerInformation? = null
        private var vault: VenmoWalletVaultAttributes? = null

        constructor()

        constructor(from: VenmoWalletAdditionalAttributes) {
            customer = from.customer
            vault = from.vault
        }

        override fun customer(customer: VenmoWalletCustomerInformation?): Builder = apply {
            this.customer = customer
        }

        override fun vault(vault: VenmoWalletVaultAttributes?): Builder = apply {
            this.vault = vault
        }

        override fun build(): VenmoWalletAdditionalAttributes =
            VenmoWalletAdditionalAttributes(customer = customer, vault = vault)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is VenmoWalletAdditionalAttributes &&
                customer == other.customer &&
                vault == other.vault)

    override fun hashCode(): Int = Objects.hash(customer, vault)

    override fun toString(): String =
        "VenmoWalletAdditionalAttributes{customer=$customer, vault=$vault}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<VenmoWalletAdditionalAttributes>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
