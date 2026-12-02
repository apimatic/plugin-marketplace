package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Completes an capture payment for an order. */
@Serializable(with = OrderCaptureRequest.Serializer::class)
@KeepGeneratedSerializer
class OrderCaptureRequest
private constructor(
    /** The payment source definition. */
    @SerialName("payment_source")
    @get:JvmName("paymentSource")
    val paymentSource: OrderCaptureRequestPaymentSource? = null
) : JsonSerializable {

    interface FinalStage {
        fun paymentSource(paymentSource: OrderCaptureRequestPaymentSource?): FinalStage

        fun build(): OrderCaptureRequest
    }

    private class Builder : FinalStage {
        private var paymentSource: OrderCaptureRequestPaymentSource? = null

        constructor()

        constructor(from: OrderCaptureRequest) {
            paymentSource = from.paymentSource
        }

        override fun paymentSource(paymentSource: OrderCaptureRequestPaymentSource?): Builder =
            apply {
                this.paymentSource = paymentSource
            }

        override fun build(): OrderCaptureRequest =
            OrderCaptureRequest(paymentSource = paymentSource)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is OrderCaptureRequest && paymentSource == other.paymentSource)

    override fun hashCode(): Int = Objects.hash(paymentSource)

    override fun toString(): String = "OrderCaptureRequest{paymentSource=$paymentSource}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<OrderCaptureRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
