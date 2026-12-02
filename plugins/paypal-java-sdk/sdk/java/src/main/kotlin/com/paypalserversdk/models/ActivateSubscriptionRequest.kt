package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The activate subscription request details. */
@Serializable(with = ActivateSubscriptionRequest.Serializer::class)
@KeepGeneratedSerializer
class ActivateSubscriptionRequest
private constructor(
    /** The reason for activation of a subscription. Required to reactivate the subscription. */
    @SerialName("reason") @get:JvmName("reason") val reason: String? = null
) : JsonSerializable {

    interface FinalStage {
        fun reason(reason: String?): FinalStage

        fun build(): ActivateSubscriptionRequest
    }

    private class Builder : FinalStage {
        private var reason: String? = null

        constructor()

        constructor(from: ActivateSubscriptionRequest) {
            reason = from.reason
        }

        override fun reason(reason: String?): Builder = apply { this.reason = reason }

        override fun build(): ActivateSubscriptionRequest =
            ActivateSubscriptionRequest(reason = reason)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is ActivateSubscriptionRequest && reason == other.reason)

    override fun hashCode(): Int = Objects.hash(reason)

    override fun toString(): String = "ActivateSubscriptionRequest{reason=$reason}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ActivateSubscriptionRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
