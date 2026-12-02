package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The authorization of an order request. */
@Serializable(with = OrderAuthorizeRequest.Serializer::class)
@KeepGeneratedSerializer
class OrderAuthorizeRequest
private constructor(
    /** The payment source definition. */
    @SerialName("payment_source")
    @get:JvmName("paymentSource")
    val paymentSource: OrderAuthorizeRequestPaymentSource? = null
) : JsonSerializable {

    interface FinalStage {
        fun paymentSource(paymentSource: OrderAuthorizeRequestPaymentSource?): FinalStage

        fun build(): OrderAuthorizeRequest
    }

    private class Builder : FinalStage {
        private var paymentSource: OrderAuthorizeRequestPaymentSource? = null

        constructor()

        constructor(from: OrderAuthorizeRequest) {
            paymentSource = from.paymentSource
        }

        override fun paymentSource(paymentSource: OrderAuthorizeRequestPaymentSource?): Builder =
            apply {
                this.paymentSource = paymentSource
            }

        override fun build(): OrderAuthorizeRequest =
            OrderAuthorizeRequest(paymentSource = paymentSource)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is OrderAuthorizeRequest && paymentSource == other.paymentSource)

    override fun hashCode(): Int = Objects.hash(paymentSource)

    override fun toString(): String = "OrderAuthorizeRequest{paymentSource=$paymentSource}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<OrderAuthorizeRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
