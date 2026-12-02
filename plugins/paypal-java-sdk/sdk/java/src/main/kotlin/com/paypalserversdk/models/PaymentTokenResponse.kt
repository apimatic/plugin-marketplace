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

/** Full representation of a saved payment token. */
@Serializable(with = PaymentTokenResponse.Serializer::class)
@KeepGeneratedSerializer
class PaymentTokenResponse
private constructor(
    /**
     * The PayPal-generated ID for the vaulted payment source. This ID should be stored on the
     * merchant's server so the saved payment source can be used for future transactions.
     */
    @SerialName("id") @get:JvmName("id") val id: String? = null,
    /** Customer in merchant's or partner's system of records. */
    @SerialName("customer") @get:JvmName("customer") val customer: CustomerResponse? = null,
    /** The vaulted payment method details. */
    @SerialName("payment_source")
    @get:JvmName("paymentSource")
    val paymentSource: PaymentTokenResponsePaymentSource? = null,
    /** An array of related [HATEOAS links](/api/rest/responses/#hateoas). */
    @SerialName("links") @get:JvmName("links") val links: List<LinkDescription>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: String?): FinalStage

        fun customer(customer: CustomerResponse?): FinalStage

        fun paymentSource(paymentSource: PaymentTokenResponsePaymentSource?): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun build(): PaymentTokenResponse
    }

    private class Builder : FinalStage {
        private var id: String? = null
        private var customer: CustomerResponse? = null
        private var paymentSource: PaymentTokenResponsePaymentSource? = null
        private var links: List<LinkDescription>? = null

        constructor()

        constructor(from: PaymentTokenResponse) {
            id = from.id
            customer = from.customer
            paymentSource = from.paymentSource
            links = from.links
        }

        override fun id(id: String?): Builder = apply { this.id = id }

        override fun customer(customer: CustomerResponse?): Builder = apply {
            this.customer = customer
        }

        override fun paymentSource(paymentSource: PaymentTokenResponsePaymentSource?): Builder =
            apply {
                this.paymentSource = paymentSource
            }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

        override fun build(): PaymentTokenResponse =
            PaymentTokenResponse(
                id = id,
                customer = customer,
                paymentSource = paymentSource,
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PaymentTokenResponse &&
                id == other.id &&
                customer == other.customer &&
                paymentSource == other.paymentSource &&
                links == other.links)

    override fun hashCode(): Int = Objects.hash(id, customer, paymentSource, links)

    override fun toString(): String =
        "PaymentTokenResponse{id=$id, customer=$customer, paymentSource=$paymentSource, links=$links}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<PaymentTokenResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
