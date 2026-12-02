package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.AuthorizationStatus
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The status fields and status details for an authorized payment. */
@Serializable(with = AuthorizationStatusWithDetails.Serializer::class)
@KeepGeneratedSerializer
class AuthorizationStatusWithDetails
private constructor(
    /** The status for the authorized payment. */
    @SerialName("status") @get:JvmName("status") val status: AuthorizationStatus? = null,
    /** The details of the authorized payment status. */
    @SerialName("status_details")
    @get:JvmName("statusDetails")
    val statusDetails: AuthorizationStatusDetails? = null,
) : JsonSerializable {

    interface FinalStage {
        fun status(status: AuthorizationStatus?): FinalStage

        fun statusDetails(statusDetails: AuthorizationStatusDetails?): FinalStage

        fun build(): AuthorizationStatusWithDetails
    }

    private class Builder : FinalStage {
        private var status: AuthorizationStatus? = null
        private var statusDetails: AuthorizationStatusDetails? = null

        constructor()

        constructor(from: AuthorizationStatusWithDetails) {
            status = from.status
            statusDetails = from.statusDetails
        }

        override fun status(status: AuthorizationStatus?): Builder = apply { this.status = status }

        override fun statusDetails(statusDetails: AuthorizationStatusDetails?): Builder = apply {
            this.statusDetails = statusDetails
        }

        override fun build(): AuthorizationStatusWithDetails =
            AuthorizationStatusWithDetails(status = status, statusDetails = statusDetails)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is AuthorizationStatusWithDetails &&
                status == other.status &&
                statusDetails == other.statusDetails)

    override fun hashCode(): Int = Objects.hash(status, statusDetails)

    override fun toString(): String =
        "AuthorizationStatusWithDetails{status=$status, statusDetails=$statusDetails}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<AuthorizationStatusWithDetails>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
