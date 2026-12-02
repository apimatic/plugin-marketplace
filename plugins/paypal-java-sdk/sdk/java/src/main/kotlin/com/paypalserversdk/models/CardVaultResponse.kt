package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.VaultStatus
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The details about a saved Card payment source. */
@Serializable(with = CardVaultResponse.Serializer::class)
@KeepGeneratedSerializer
class CardVaultResponse
private constructor(
    /** The PayPal-generated ID for the saved payment source. */
    @SerialName("id") @get:JvmName("id") val id: String? = null,
    /** The vault status. */
    @SerialName("status") @get:JvmName("status") val status: VaultStatus? = null,
    /** An array of request-related HATEOAS links. */
    @SerialName("links") @get:JvmName("links") val links: List<LinkDescription>? = null,
    /** The details about a customer in PayPal's system of record. */
    @SerialName("customer") @get:JvmName("customer") val customer: CardCustomerInformation? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: String?): FinalStage

        fun status(status: VaultStatus?): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun customer(customer: CardCustomerInformation?): FinalStage

        fun build(): CardVaultResponse
    }

    private class Builder : FinalStage {
        private var id: String? = null
        private var status: VaultStatus? = null
        private var links: List<LinkDescription>? = null
        private var customer: CardCustomerInformation? = null

        constructor()

        constructor(from: CardVaultResponse) {
            id = from.id
            status = from.status
            links = from.links
            customer = from.customer
        }

        override fun id(id: String?): Builder = apply { this.id = id }

        override fun status(status: VaultStatus?): Builder = apply { this.status = status }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

        override fun customer(customer: CardCustomerInformation?): Builder = apply {
            this.customer = customer
        }

        override fun build(): CardVaultResponse =
            CardVaultResponse(
                id = id,
                status = status,
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                customer = customer,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CardVaultResponse &&
                id == other.id &&
                status == other.status &&
                links == other.links &&
                customer == other.customer)

    override fun hashCode(): Int = Objects.hash(id, status, links, customer)

    override fun toString(): String =
        "CardVaultResponse{id=$id, status=$status, links=$links, customer=$customer}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<CardVaultResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
