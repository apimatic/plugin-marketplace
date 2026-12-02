package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.CaptureIncompleteReason
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The details of the captured payment status. */
@Serializable(with = CaptureStatusDetails.Serializer::class)
@KeepGeneratedSerializer
class CaptureStatusDetails
private constructor(
    /** The reason why the captured payment status is `PENDING` or `DENIED`. */
    @SerialName("reason") @get:JvmName("reason") val reason: CaptureIncompleteReason? = null
) : JsonSerializable {

    interface FinalStage {
        fun reason(reason: CaptureIncompleteReason?): FinalStage

        fun build(): CaptureStatusDetails
    }

    private class Builder : FinalStage {
        private var reason: CaptureIncompleteReason? = null

        constructor()

        constructor(from: CaptureStatusDetails) {
            reason = from.reason
        }

        override fun reason(reason: CaptureIncompleteReason?): Builder = apply {
            this.reason = reason
        }

        override fun build(): CaptureStatusDetails = CaptureStatusDetails(reason = reason)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is CaptureStatusDetails && reason == other.reason)

    override fun hashCode(): Int = Objects.hash(reason)

    override fun toString(): String = "CaptureStatusDetails{reason=$reason}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CaptureStatusDetails>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
