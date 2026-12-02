package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.PaymentTokenStatus
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Minimal representation of a cached setup token. */
@Serializable(with = SetupTokenResponse.Serializer::class)
@KeepGeneratedSerializer
class SetupTokenResponse
private constructor(
    /**
     * The PayPal-generated ID for the vaulted payment source. This ID should be stored on the
     * merchant's server so the saved payment source can be used for future transactions.
     */
    @SerialName("id") @get:JvmName("id") val id: String? = null,
    /**
     * This object defines a customer in your system. Use it to manage customer profiles, save
     * payment methods and contact details.
     */
    @SerialName("customer") @get:JvmName("customer") val customer: Customer? = null,
    /** The status of the payment token. */
    @SerialName("status")
    @EncodeDefault
    @get:JvmName("status")
    val status: PaymentTokenStatus = PaymentTokenStatus.CREATED,
    /** The setup payment method details. */
    @SerialName("payment_source")
    @get:JvmName("paymentSource")
    val paymentSource: SetupTokenResponsePaymentSource? = null,
    /** An array of related [HATEOAS links](/api/rest/responses/#hateoas). */
    @SerialName("links") @get:JvmName("links") val links: List<LinkDescription>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: String?): FinalStage

        fun customer(customer: Customer?): FinalStage

        fun status(status: PaymentTokenStatus): FinalStage

        fun paymentSource(paymentSource: SetupTokenResponsePaymentSource?): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun build(): SetupTokenResponse
    }

    private class Builder : FinalStage {
        private var id: String? = null
        private var customer: Customer? = null
        private var status: PaymentTokenStatus = PaymentTokenStatus.CREATED
        private var paymentSource: SetupTokenResponsePaymentSource? = null
        private var links: List<LinkDescription>? = null

        constructor()

        constructor(from: SetupTokenResponse) {
            id = from.id
            customer = from.customer
            status = from.status
            paymentSource = from.paymentSource
            links = from.links
        }

        override fun id(id: String?): Builder = apply { this.id = id }

        override fun customer(customer: Customer?): Builder = apply { this.customer = customer }

        override fun status(status: PaymentTokenStatus): Builder = apply { this.status = status }

        override fun paymentSource(paymentSource: SetupTokenResponsePaymentSource?): Builder =
            apply {
                this.paymentSource = paymentSource
            }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

        override fun build(): SetupTokenResponse =
            SetupTokenResponse(
                id = id,
                customer = customer,
                status = status,
                paymentSource = paymentSource,
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SetupTokenResponse &&
                id == other.id &&
                customer == other.customer &&
                status == other.status &&
                paymentSource == other.paymentSource &&
                links == other.links)

    override fun hashCode(): Int = Objects.hash(id, customer, status, paymentSource, links)

    override fun toString(): String =
        "SetupTokenResponse{id=$id, customer=$customer, status=$status, paymentSource=$paymentSource, links=$links}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<SetupTokenResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
