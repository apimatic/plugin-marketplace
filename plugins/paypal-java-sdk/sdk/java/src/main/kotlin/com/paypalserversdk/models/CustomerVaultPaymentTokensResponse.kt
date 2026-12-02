package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Collection of payment tokens saved for a given customer. */
@Serializable(with = CustomerVaultPaymentTokensResponse.Serializer::class)
@KeepGeneratedSerializer
class CustomerVaultPaymentTokensResponse
private constructor(
    /** Total number of items. */
    @SerialName("total_items") @get:JvmName("totalItems") val totalItems: Int? = null,
    /** Total number of pages. */
    @SerialName("total_pages") @get:JvmName("totalPages") val totalPages: Int? = null,
    /**
     * This object defines a customer in your system. Use it to manage customer profiles, save
     * payment methods and contact details.
     */
    @SerialName("customer") @get:JvmName("customer") val customer: VaultResponseCustomer? = null,
    @SerialName("payment_tokens")
    @get:JvmName("paymentTokens")
    val paymentTokens: List<PaymentTokenResponse>? = null,
    /** An array of related [HATEOAS links](/api/rest/responses/#hateoas). */
    @SerialName("links") @get:JvmName("links") val links: List<LinkDescription>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun totalItems(totalItems: Int?): FinalStage

        fun totalPages(totalPages: Int?): FinalStage

        fun customer(customer: VaultResponseCustomer?): FinalStage

        fun paymentTokens(paymentTokens: List<PaymentTokenResponse>?): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun build(): CustomerVaultPaymentTokensResponse
    }

    private class Builder : FinalStage {
        private var totalItems: Int? = null
        private var totalPages: Int? = null
        private var customer: VaultResponseCustomer? = null
        private var paymentTokens: List<PaymentTokenResponse>? = null
        private var links: List<LinkDescription>? = null

        constructor()

        constructor(from: CustomerVaultPaymentTokensResponse) {
            totalItems = from.totalItems
            totalPages = from.totalPages
            customer = from.customer
            paymentTokens = from.paymentTokens
            links = from.links
        }

        override fun totalItems(totalItems: Int?): Builder = apply { this.totalItems = totalItems }

        override fun totalPages(totalPages: Int?): Builder = apply { this.totalPages = totalPages }

        override fun customer(customer: VaultResponseCustomer?): Builder = apply {
            this.customer = customer
        }

        override fun paymentTokens(paymentTokens: List<PaymentTokenResponse>?): Builder = apply {
            this.paymentTokens = paymentTokens
        }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

        override fun build(): CustomerVaultPaymentTokensResponse =
            CustomerVaultPaymentTokensResponse(
                totalItems = totalItems,
                totalPages = totalPages,
                customer = customer,
                paymentTokens =
                    paymentTokens?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CustomerVaultPaymentTokensResponse &&
                totalItems == other.totalItems &&
                totalPages == other.totalPages &&
                customer == other.customer &&
                paymentTokens == other.paymentTokens &&
                links == other.links)

    override fun hashCode(): Int =
        Objects.hash(totalItems, totalPages, customer, paymentTokens, links)

    override fun toString(): String =
        "CustomerVaultPaymentTokensResponse{totalItems=$totalItems, totalPages=$totalPages, customer=$customer, paymentTokens=$paymentTokens, links=$links}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<CustomerVaultPaymentTokensResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
