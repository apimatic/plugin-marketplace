package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.SubscriptionCardVerificationMethod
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
@Serializable(with = CardVerification.Serializer::class)
@KeepGeneratedSerializer
class CardVerification
private constructor(
    /** The method used for card verification. */
    @SerialName("method")
    @EncodeDefault
    @get:JvmName("method")
    val method: SubscriptionCardVerificationMethod =
        SubscriptionCardVerificationMethod.SCA_WHEN_REQUIRED
) : JsonSerializable {

    interface FinalStage {
        fun method(method: SubscriptionCardVerificationMethod): FinalStage

        fun build(): CardVerification
    }

    private class Builder : FinalStage {
        private var method: SubscriptionCardVerificationMethod =
            SubscriptionCardVerificationMethod.SCA_WHEN_REQUIRED

        constructor()

        constructor(from: CardVerification) {
            method = from.method
        }

        override fun method(method: SubscriptionCardVerificationMethod): Builder = apply {
            this.method = method
        }

        override fun build(): CardVerification = CardVerification(method = method)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is CardVerification && method == other.method)

    override fun hashCode(): Int = Objects.hash(method)

    override fun toString(): String = "CardVerification{method=$method}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CardVerification>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
