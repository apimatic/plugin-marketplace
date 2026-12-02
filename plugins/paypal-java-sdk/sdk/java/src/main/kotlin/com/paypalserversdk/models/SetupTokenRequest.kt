package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Setup Token Request where the `source` defines the type of instrument to be stored. */
@Serializable(with = SetupTokenRequest.Serializer::class)
@KeepGeneratedSerializer
class SetupTokenRequest
private constructor(
    /**
     * This object defines a customer in your system. Use it to manage customer profiles, save
     * payment methods and contact details.
     */
    @SerialName("customer") @get:JvmName("customer") val customer: Customer? = null,
    /** The payment method to vault with the instrument details. */
    @SerialName("payment_source")
    @get:JvmName("paymentSource")
    val paymentSource: SetupTokenRequestPaymentSource,
) : JsonSerializable {

    interface PaymentSourceStage {
        fun paymentSource(paymentSource: SetupTokenRequestPaymentSource): FinalStage
    }

    interface FinalStage {
        fun customer(customer: Customer?): FinalStage

        fun paymentSource(paymentSource: SetupTokenRequestPaymentSource): FinalStage

        fun build(): SetupTokenRequest
    }

    private class Builder : PaymentSourceStage, FinalStage {
        private var customer: Customer? = null
        private var paymentSource: SetupTokenRequestPaymentSource? = null

        constructor()

        constructor(from: SetupTokenRequest) {
            customer = from.customer
            paymentSource = from.paymentSource
        }

        override fun customer(customer: Customer?): Builder = apply { this.customer = customer }

        override fun paymentSource(paymentSource: SetupTokenRequestPaymentSource): Builder = apply {
            this.paymentSource = paymentSource
        }

        override fun build(): SetupTokenRequest =
            SetupTokenRequest(
                customer = customer,
                paymentSource = checkNotNull(paymentSource) { "paymentSource is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SetupTokenRequest &&
                customer == other.customer &&
                paymentSource == other.paymentSource)

    override fun hashCode(): Int = Objects.hash(customer, paymentSource)

    override fun toString(): String =
        "SetupTokenRequest{customer=$customer, paymentSource=$paymentSource}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SetupTokenRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): PaymentSourceStage = Builder()
    }
}
