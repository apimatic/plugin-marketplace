package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Payment Token Request where the `source` defines the type of instrument to be stored. */
@Serializable(with = PaymentTokenRequest.Serializer::class)
@KeepGeneratedSerializer
class PaymentTokenRequest
private constructor(
    /**
     * This object defines a customer in your system. Use it to manage customer profiles, save
     * payment methods and contact details.
     */
    @SerialName("customer") @get:JvmName("customer") val customer: Customer? = null,
    /** The payment method to vault with the instrument details. */
    @SerialName("payment_source")
    @get:JvmName("paymentSource")
    val paymentSource: PaymentTokenRequestPaymentSource,
) : JsonSerializable {

    interface PaymentSourceStage {
        fun paymentSource(paymentSource: PaymentTokenRequestPaymentSource): FinalStage
    }

    interface FinalStage {
        fun customer(customer: Customer?): FinalStage

        fun paymentSource(paymentSource: PaymentTokenRequestPaymentSource): FinalStage

        fun build(): PaymentTokenRequest
    }

    private class Builder : PaymentSourceStage, FinalStage {
        private var customer: Customer? = null
        private var paymentSource: PaymentTokenRequestPaymentSource? = null

        constructor()

        constructor(from: PaymentTokenRequest) {
            customer = from.customer
            paymentSource = from.paymentSource
        }

        override fun customer(customer: Customer?): Builder = apply { this.customer = customer }

        override fun paymentSource(paymentSource: PaymentTokenRequestPaymentSource): Builder =
            apply {
                this.paymentSource = paymentSource
            }

        override fun build(): PaymentTokenRequest =
            PaymentTokenRequest(
                customer = customer,
                paymentSource = checkNotNull(paymentSource) { "paymentSource is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PaymentTokenRequest &&
                customer == other.customer &&
                paymentSource == other.paymentSource)

    override fun hashCode(): Int = Objects.hash(customer, paymentSource)

    override fun toString(): String =
        "PaymentTokenRequest{customer=$customer, paymentSource=$paymentSource}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PaymentTokenRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): PaymentSourceStage = Builder()
    }
}
