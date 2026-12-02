package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.RefundIncompleteReason
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The details of the refund status. */
@Serializable(with = RefundStatusDetails.Serializer::class)
@KeepGeneratedSerializer
class RefundStatusDetails
private constructor(
    /** The reason why the refund has the `PENDING` or `FAILED` status. */
    @SerialName("reason") @get:JvmName("reason") val reason: RefundIncompleteReason? = null
) : JsonSerializable {

    interface FinalStage {
        fun reason(reason: RefundIncompleteReason?): FinalStage

        fun build(): RefundStatusDetails
    }

    private class Builder : FinalStage {
        private var reason: RefundIncompleteReason? = null

        constructor()

        constructor(from: RefundStatusDetails) {
            reason = from.reason
        }

        override fun reason(reason: RefundIncompleteReason?): Builder = apply {
            this.reason = reason
        }

        override fun build(): RefundStatusDetails = RefundStatusDetails(reason = reason)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is RefundStatusDetails && reason == other.reason)

    override fun hashCode(): Int = Objects.hash(reason)

    override fun toString(): String = "RefundStatusDetails{reason=$reason}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<RefundStatusDetails>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
