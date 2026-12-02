package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.CaptureStatus
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The status and status details of a captured payment. */
@Serializable(with = CaptureStatusWithDetails.Serializer::class)
@KeepGeneratedSerializer
class CaptureStatusWithDetails
private constructor(
    /** The status of the captured payment. */
    @SerialName("status") @get:JvmName("status") val status: CaptureStatus? = null,
    /** The details of the captured payment status. */
    @SerialName("status_details")
    @get:JvmName("statusDetails")
    val statusDetails: CaptureStatusDetails? = null,
) : JsonSerializable {

    interface FinalStage {
        fun status(status: CaptureStatus?): FinalStage

        fun statusDetails(statusDetails: CaptureStatusDetails?): FinalStage

        fun build(): CaptureStatusWithDetails
    }

    private class Builder : FinalStage {
        private var status: CaptureStatus? = null
        private var statusDetails: CaptureStatusDetails? = null

        constructor()

        constructor(from: CaptureStatusWithDetails) {
            status = from.status
            statusDetails = from.statusDetails
        }

        override fun status(status: CaptureStatus?): Builder = apply { this.status = status }

        override fun statusDetails(statusDetails: CaptureStatusDetails?): Builder = apply {
            this.statusDetails = statusDetails
        }

        override fun build(): CaptureStatusWithDetails =
            CaptureStatusWithDetails(status = status, statusDetails = statusDetails)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CaptureStatusWithDetails &&
                status == other.status &&
                statusDetails == other.statusDetails)

    override fun hashCode(): Int = Objects.hash(status, statusDetails)

    override fun toString(): String =
        "CaptureStatusWithDetails{status=$status, statusDetails=$statusDetails}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CaptureStatusWithDetails>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
