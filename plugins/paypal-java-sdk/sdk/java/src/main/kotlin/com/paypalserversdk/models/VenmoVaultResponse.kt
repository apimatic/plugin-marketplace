package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.VenmoVaultResponseStatus
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The details about a saved venmo payment source. */
@Serializable(with = VenmoVaultResponse.Serializer::class)
@KeepGeneratedSerializer
class VenmoVaultResponse
private constructor(
    /** The PayPal-generated ID for the saved payment source. */
    @SerialName("id") @get:JvmName("id") val id: String? = null,
    /** The vault status. */
    @SerialName("status") @get:JvmName("status") val status: VenmoVaultResponseStatus? = null,
    /** An array of request-related HATEOAS links. */
    @SerialName("links") @get:JvmName("links") val links: List<LinkDescription>? = null,
    /**
     * This object represents a merchant’s customer, allowing them to store contact details, and
     * track all payments associated with the same customer.
     */
    @SerialName("customer") @get:JvmName("customer") val customer: CustomerInformation? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: String?): FinalStage

        fun status(status: VenmoVaultResponseStatus?): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun customer(customer: CustomerInformation?): FinalStage

        fun build(): VenmoVaultResponse
    }

    private class Builder : FinalStage {
        private var id: String? = null
        private var status: VenmoVaultResponseStatus? = null
        private var links: List<LinkDescription>? = null
        private var customer: CustomerInformation? = null

        constructor()

        constructor(from: VenmoVaultResponse) {
            id = from.id
            status = from.status
            links = from.links
            customer = from.customer
        }

        override fun id(id: String?): Builder = apply { this.id = id }

        override fun status(status: VenmoVaultResponseStatus?): Builder = apply {
            this.status = status
        }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

        override fun customer(customer: CustomerInformation?): Builder = apply {
            this.customer = customer
        }

        override fun build(): VenmoVaultResponse =
            VenmoVaultResponse(
                id = id,
                status = status,
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                customer = customer,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is VenmoVaultResponse &&
                id == other.id &&
                status == other.status &&
                links == other.links &&
                customer == other.customer)

    override fun hashCode(): Int = Objects.hash(id, status, links, customer)

    override fun toString(): String =
        "VenmoVaultResponse{id=$id, status=$status, links=$links, customer=$customer}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<VenmoVaultResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
