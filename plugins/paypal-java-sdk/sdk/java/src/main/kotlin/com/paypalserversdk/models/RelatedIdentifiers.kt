package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Identifiers related to a specific resource. */
@Serializable(with = RelatedIdentifiers.Serializer::class)
@KeepGeneratedSerializer
class RelatedIdentifiers
private constructor(
    /** Order ID related to the resource. */
    @SerialName("order_id") @get:JvmName("orderId") val orderId: String? = null,
    /** Authorization ID related to the resource. */
    @SerialName("authorization_id")
    @get:JvmName("authorizationId")
    val authorizationId: String? = null,
    /** Capture ID related to the resource. */
    @SerialName("capture_id") @get:JvmName("captureId") val captureId: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun orderId(orderId: String?): FinalStage

        fun authorizationId(authorizationId: String?): FinalStage

        fun captureId(captureId: String?): FinalStage

        fun build(): RelatedIdentifiers
    }

    private class Builder : FinalStage {
        private var orderId: String? = null
        private var authorizationId: String? = null
        private var captureId: String? = null

        constructor()

        constructor(from: RelatedIdentifiers) {
            orderId = from.orderId
            authorizationId = from.authorizationId
            captureId = from.captureId
        }

        override fun orderId(orderId: String?): Builder = apply { this.orderId = orderId }

        override fun authorizationId(authorizationId: String?): Builder = apply {
            this.authorizationId = authorizationId
        }

        override fun captureId(captureId: String?): Builder = apply { this.captureId = captureId }

        override fun build(): RelatedIdentifiers =
            RelatedIdentifiers(
                orderId = orderId,
                authorizationId = authorizationId,
                captureId = captureId,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is RelatedIdentifiers &&
                orderId == other.orderId &&
                authorizationId == other.authorizationId &&
                captureId == other.captureId)

    override fun hashCode(): Int = Objects.hash(orderId, authorizationId, captureId)

    override fun toString(): String =
        "RelatedIdentifiers{orderId=$orderId, authorizationId=$authorizationId, captureId=$captureId}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<RelatedIdentifiers>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
