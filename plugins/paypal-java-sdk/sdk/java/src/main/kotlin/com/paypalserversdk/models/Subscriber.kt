package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The subscriber response information. */
@Serializable(with = Subscriber.Serializer::class)
@KeepGeneratedSerializer
class Subscriber
private constructor(
    /** The name of the party. */
    @SerialName("name") @get:JvmName("name") val name: Name? = null,
    /** The shipping details. */
    @SerialName("shipping_address")
    @get:JvmName("shippingAddress")
    val shippingAddress: ShippingDetails? = null,
    /** The payment source used to fund the payment. */
    @SerialName("payment_source")
    @get:JvmName("paymentSource")
    val paymentSource: SubscriptionPaymentSourceResponse? = null,
) : JsonSerializable {

    interface FinalStage {
        fun name(name: Name?): FinalStage

        fun shippingAddress(shippingAddress: ShippingDetails?): FinalStage

        fun paymentSource(paymentSource: SubscriptionPaymentSourceResponse?): FinalStage

        fun build(): Subscriber
    }

    private class Builder : FinalStage {
        private var name: Name? = null
        private var shippingAddress: ShippingDetails? = null
        private var paymentSource: SubscriptionPaymentSourceResponse? = null

        constructor()

        constructor(from: Subscriber) {
            name = from.name
            shippingAddress = from.shippingAddress
            paymentSource = from.paymentSource
        }

        override fun name(name: Name?): Builder = apply { this.name = name }

        override fun shippingAddress(shippingAddress: ShippingDetails?): Builder = apply {
            this.shippingAddress = shippingAddress
        }

        override fun paymentSource(paymentSource: SubscriptionPaymentSourceResponse?): Builder =
            apply {
                this.paymentSource = paymentSource
            }

        override fun build(): Subscriber =
            Subscriber(
                name = name,
                shippingAddress = shippingAddress,
                paymentSource = paymentSource,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is Subscriber &&
                name == other.name &&
                shippingAddress == other.shippingAddress &&
                paymentSource == other.paymentSource)

    override fun hashCode(): Int = Objects.hash(name, shippingAddress, paymentSource)

    override fun toString(): String =
        "Subscriber{name=$name, shippingAddress=$shippingAddress, paymentSource=$paymentSource}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<Subscriber>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
