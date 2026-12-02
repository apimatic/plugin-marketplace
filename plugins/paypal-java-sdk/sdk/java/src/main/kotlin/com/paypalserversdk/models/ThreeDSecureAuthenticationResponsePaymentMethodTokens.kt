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
@Serializable(with = ThreeDSecureAuthenticationResponsePaymentMethodTokens.Serializer::class)
@KeepGeneratedSerializer
class ThreeDSecureAuthenticationResponsePaymentMethodTokens
private constructor(
    /** Transactions status result identifier. The outcome of the issuer's authentication. */
    @SerialName("authentication_status")
    @get:JvmName("authenticationStatus")
    val authenticationStatus: PaResStatus? = null,
    /** Status of Authentication eligibility. */
    @SerialName("enrollment_status")
    @get:JvmName("enrollmentStatus")
    val enrollmentStatus: AuthenticationEligibilityStatus? = null,
) : JsonSerializable {

    interface FinalStage {
        fun authenticationStatus(authenticationStatus: PaResStatus?): FinalStage

        fun enrollmentStatus(enrollmentStatus: AuthenticationEligibilityStatus?): FinalStage

        fun build(): ThreeDSecureAuthenticationResponsePaymentMethodTokens
    }

    private class Builder : FinalStage {
        private var authenticationStatus: PaResStatus? = null
        private var enrollmentStatus: AuthenticationEligibilityStatus? = null

        constructor()

        constructor(from: ThreeDSecureAuthenticationResponsePaymentMethodTokens) {
            authenticationStatus = from.authenticationStatus
            enrollmentStatus = from.enrollmentStatus
        }

        override fun authenticationStatus(authenticationStatus: PaResStatus?): Builder = apply {
            this.authenticationStatus = authenticationStatus
        }

        override fun enrollmentStatus(enrollmentStatus: AuthenticationEligibilityStatus?): Builder =
            apply {
                this.enrollmentStatus = enrollmentStatus
            }

        override fun build(): ThreeDSecureAuthenticationResponsePaymentMethodTokens =
            ThreeDSecureAuthenticationResponsePaymentMethodTokens(
                authenticationStatus = authenticationStatus,
                enrollmentStatus = enrollmentStatus,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ThreeDSecureAuthenticationResponsePaymentMethodTokens &&
                authenticationStatus == other.authenticationStatus &&
                enrollmentStatus == other.enrollmentStatus)

    override fun hashCode(): Int = Objects.hash(authenticationStatus, enrollmentStatus)

    override fun toString(): String =
        "ThreeDSecureAuthenticationResponsePaymentMethodTokens{authenticationStatus=$authenticationStatus, enrollmentStatus=$enrollmentStatus}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ThreeDSecureAuthenticationResponsePaymentMethodTokens>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
