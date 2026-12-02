package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Information used to pay using BLIK one-click flow. */
@Serializable(with = BlikOneClickPaymentObject.Serializer::class)
@KeepGeneratedSerializer
class BlikOneClickPaymentObject
private constructor(
    /**
     * The merchant generated, unique reference serving as a primary identifier for accounts
     * connected between Blik and a merchant.
     */
    @SerialName("consumer_reference")
    @get:JvmName("consumerReference")
    val consumerReference: String? = null
) : JsonSerializable {

    interface FinalStage {
        fun consumerReference(consumerReference: String?): FinalStage

        fun build(): BlikOneClickPaymentObject
    }

    private class Builder : FinalStage {
        private var consumerReference: String? = null

        constructor()

        constructor(from: BlikOneClickPaymentObject) {
            consumerReference = from.consumerReference
        }

        override fun consumerReference(consumerReference: String?): Builder = apply {
            this.consumerReference = consumerReference
        }

        override fun build(): BlikOneClickPaymentObject =
            BlikOneClickPaymentObject(consumerReference = consumerReference)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BlikOneClickPaymentObject && consumerReference == other.consumerReference)

    override fun hashCode(): Int = Objects.hash(consumerReference)

    override fun toString(): String =
        "BlikOneClickPaymentObject{consumerReference=$consumerReference}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<BlikOneClickPaymentObject>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
