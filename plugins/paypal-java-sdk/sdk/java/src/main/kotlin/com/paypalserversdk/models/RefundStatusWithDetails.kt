package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.RefundStatus
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The refund status with details. */
@Serializable(with = RefundStatusWithDetails.Serializer::class)
@KeepGeneratedSerializer
class RefundStatusWithDetails
private constructor(
    /** The status of the refund. */
    @SerialName("status") @get:JvmName("status") val status: RefundStatus? = null,
    /** The details of the refund status. */
    @SerialName("status_details")
    @get:JvmName("statusDetails")
    val statusDetails: RefundStatusDetails? = null,
) : JsonSerializable {

    interface FinalStage {
        fun status(status: RefundStatus?): FinalStage

        fun statusDetails(statusDetails: RefundStatusDetails?): FinalStage

        fun build(): RefundStatusWithDetails
    }

    private class Builder : FinalStage {
        private var status: RefundStatus? = null
        private var statusDetails: RefundStatusDetails? = null

        constructor()

        constructor(from: RefundStatusWithDetails) {
            status = from.status
            statusDetails = from.statusDetails
        }

        override fun status(status: RefundStatus?): Builder = apply { this.status = status }

        override fun statusDetails(statusDetails: RefundStatusDetails?): Builder = apply {
            this.statusDetails = statusDetails
        }

        override fun build(): RefundStatusWithDetails =
            RefundStatusWithDetails(status = status, statusDetails = statusDetails)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is RefundStatusWithDetails &&
                status == other.status &&
                statusDetails == other.statusDetails)

    override fun hashCode(): Int = Objects.hash(status, statusDetails)

    override fun toString(): String =
        "RefundStatusWithDetails{status=$status, statusDetails=$statusDetails}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<RefundStatusWithDetails>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
