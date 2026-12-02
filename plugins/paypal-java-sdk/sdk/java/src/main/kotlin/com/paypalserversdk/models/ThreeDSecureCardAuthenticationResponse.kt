package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.AuthenticationEligibilityStatus
import com.paypalserversdk.models.enums.PaResStatus
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Results of 3D Secure Authentication. */
@Serializable(with = ThreeDSecureCardAuthenticationResponse.Serializer::class)
@KeepGeneratedSerializer
class ThreeDSecureCardAuthenticationResponse
private constructor(
    /** Transactions status result identifier. The outcome of the issuer's authentication. */
    @SerialName("authentication_status")
    @get:JvmName("authenticationStatus")
    val authenticationStatus: PaResStatus? = null,
    /** Status of Authentication eligibility. */
    @SerialName("enrollment_status")
    @get:JvmName("enrollmentStatus")
    val enrollmentStatus: AuthenticationEligibilityStatus? = null,
    /**
     * The externally received 3ds authentication id, to be returned in card detokenization
     * response.
     */
    @SerialName("authentication_id")
    @get:JvmName("authenticationId")
    val authenticationId: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun authenticationStatus(authenticationStatus: PaResStatus?): FinalStage

        fun enrollmentStatus(enrollmentStatus: AuthenticationEligibilityStatus?): FinalStage

        fun authenticationId(authenticationId: String?): FinalStage

        fun build(): ThreeDSecureCardAuthenticationResponse
    }

    private class Builder : FinalStage {
        private var authenticationStatus: PaResStatus? = null
        private var enrollmentStatus: AuthenticationEligibilityStatus? = null
        private var authenticationId: String? = null

        constructor()

        constructor(from: ThreeDSecureCardAuthenticationResponse) {
            authenticationStatus = from.authenticationStatus
            enrollmentStatus = from.enrollmentStatus
            authenticationId = from.authenticationId
        }

        override fun authenticationStatus(authenticationStatus: PaResStatus?): Builder = apply {
            this.authenticationStatus = authenticationStatus
        }

        override fun enrollmentStatus(enrollmentStatus: AuthenticationEligibilityStatus?): Builder =
            apply {
                this.enrollmentStatus = enrollmentStatus
            }

        override fun authenticationId(authenticationId: String?): Builder = apply {
            this.authenticationId = authenticationId
        }

        override fun build(): ThreeDSecureCardAuthenticationResponse =
            ThreeDSecureCardAuthenticationResponse(
                authenticationStatus = authenticationStatus,
                enrollmentStatus = enrollmentStatus,
                authenticationId = authenticationId,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ThreeDSecureCardAuthenticationResponse &&
                authenticationStatus == other.authenticationStatus &&
                enrollmentStatus == other.enrollmentStatus &&
                authenticationId == other.authenticationId)

    override fun hashCode(): Int =
        Objects.hash(authenticationStatus, enrollmentStatus, authenticationId)

    override fun toString(): String =
        "ThreeDSecureCardAuthenticationResponse{authenticationStatus=$authenticationStatus, enrollmentStatus=$enrollmentStatus, authenticationId=$authenticationId}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ThreeDSecureCardAuthenticationResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
