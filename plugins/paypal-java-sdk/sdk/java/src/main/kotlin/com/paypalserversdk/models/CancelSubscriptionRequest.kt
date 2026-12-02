package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The cancel subscription request details. */
@Serializable(with = CancelSubscriptionRequest.Serializer::class)
@KeepGeneratedSerializer
class CancelSubscriptionRequest
private constructor(
    /** The reason for the cancellation of a subscription. */
    @SerialName("reason") @get:JvmName("reason") val reason: String
) : JsonSerializable {

    interface ReasonStage {
        fun reason(reason: String): FinalStage
    }

    interface FinalStage {
        fun reason(reason: String): FinalStage

        fun build(): CancelSubscriptionRequest
    }

    private class Builder : ReasonStage, FinalStage {
        private var reason: String? = null

        constructor()

        constructor(from: CancelSubscriptionRequest) {
            reason = from.reason
        }

        override fun reason(reason: String): Builder = apply { this.reason = reason }

        override fun build(): CancelSubscriptionRequest =
            CancelSubscriptionRequest(reason = checkNotNull(reason) { "reason is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is CancelSubscriptionRequest && reason == other.reason)

    override fun hashCode(): Int = Objects.hash(reason)

    override fun toString(): String = "CancelSubscriptionRequest{reason=$reason}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CancelSubscriptionRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): ReasonStage = Builder()
    }
}
