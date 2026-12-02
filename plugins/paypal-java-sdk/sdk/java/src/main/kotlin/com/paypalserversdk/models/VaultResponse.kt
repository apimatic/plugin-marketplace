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

/** The details about a saved payment source. */
@Serializable(with = VaultResponse.Serializer::class)
@KeepGeneratedSerializer
class VaultResponse
private constructor(
    /** The PayPal-generated ID for the saved payment source. */
    @SerialName("id") @get:JvmName("id") val id: String? = null,
    /** The vault status. */
    @SerialName("status") @get:JvmName("status") val status: VaultStatus? = null,
    /**
     * This object represents a merchant’s customer, allowing them to store contact details, and
     * track all payments associated with the same customer.
     */
    @SerialName("customer") @get:JvmName("customer") val customer: VaultCustomer? = null,
    /** An array of request-related HATEOAS links. */
    @SerialName("links") @get:JvmName("links") val links: List<LinkDescription>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: String?): FinalStage

        fun status(status: VaultStatus?): FinalStage

        fun customer(customer: VaultCustomer?): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun build(): VaultResponse
    }

    private class Builder : FinalStage {
        private var id: String? = null
        private var status: VaultStatus? = null
        private var customer: VaultCustomer? = null
        private var links: List<LinkDescription>? = null

        constructor()

        constructor(from: VaultResponse) {
            id = from.id
            status = from.status
            customer = from.customer
            links = from.links
        }

        override fun id(id: String?): Builder = apply { this.id = id }

        override fun status(status: VaultStatus?): Builder = apply { this.status = status }

        override fun customer(customer: VaultCustomer?): Builder = apply {
            this.customer = customer
        }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

        override fun build(): VaultResponse =
            VaultResponse(
                id = id,
                status = status,
                customer = customer,
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is VaultResponse &&
                id == other.id &&
                status == other.status &&
                customer == other.customer &&
                links == other.links)

    override fun hashCode(): Int = Objects.hash(id, status, customer, links)

    override fun toString(): String =
        "VaultResponse{id=$id, status=$status, customer=$customer, links=$links}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<VaultResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
