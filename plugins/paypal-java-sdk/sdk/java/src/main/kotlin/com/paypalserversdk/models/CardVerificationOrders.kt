package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.OrdersCardVerificationMethod
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * The API caller can opt in to verify the card through PayPal offered verification services (e.g.
 * Smart Dollar Auth, 3DS).
 */
@Serializable(with = CardVerificationOrders.Serializer::class)
@KeepGeneratedSerializer
class CardVerificationOrders
private constructor(
    /** The method used for card verification. */
    @SerialName("method")
    @EncodeDefault
    @get:JvmName("method")
    val method: OrdersCardVerificationMethod = OrdersCardVerificationMethod.SCA_WHEN_REQUIRED
) : JsonSerializable {

    interface FinalStage {
        fun method(method: OrdersCardVerificationMethod): FinalStage

        fun build(): CardVerificationOrders
    }

    private class Builder : FinalStage {
        private var method: OrdersCardVerificationMethod =
            OrdersCardVerificationMethod.SCA_WHEN_REQUIRED

        constructor()

        constructor(from: CardVerificationOrders) {
            method = from.method
        }

        override fun method(method: OrdersCardVerificationMethod): Builder = apply {
            this.method = method
        }

        override fun build(): CardVerificationOrders = CardVerificationOrders(method = method)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is CardVerificationOrders && method == other.method)

    override fun hashCode(): Int = Objects.hash(method)

    override fun toString(): String = "CardVerificationOrders{method=$method}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CardVerificationOrders>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
