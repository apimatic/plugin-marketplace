package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.LiabilityShiftIndicator
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Results of Authentication such as 3D Secure. */
@Serializable(with = AuthenticationResponse.Serializer::class)
@KeepGeneratedSerializer
class AuthenticationResponse
private constructor(
    /** Liability shift indicator. The outcome of the issuer's authentication. */
    @SerialName("liability_shift")
    @get:JvmName("liabilityShift")
    val liabilityShift: LiabilityShiftIndicator? = null,
    /** Results of 3D Secure Authentication. */
    @SerialName("three_d_secure")
    @get:JvmName("threeDSecure")
    val threeDSecure: ThreeDSecureAuthenticationResponse? = null,
) : JsonSerializable {

    interface FinalStage {
        fun liabilityShift(liabilityShift: LiabilityShiftIndicator?): FinalStage

        fun threeDSecure(threeDSecure: ThreeDSecureAuthenticationResponse?): FinalStage

        fun build(): AuthenticationResponse
    }

    private class Builder : FinalStage {
        private var liabilityShift: LiabilityShiftIndicator? = null
        private var threeDSecure: ThreeDSecureAuthenticationResponse? = null

        constructor()

        constructor(from: AuthenticationResponse) {
            liabilityShift = from.liabilityShift
            threeDSecure = from.threeDSecure
        }

        override fun liabilityShift(liabilityShift: LiabilityShiftIndicator?): Builder = apply {
            this.liabilityShift = liabilityShift
        }

        override fun threeDSecure(threeDSecure: ThreeDSecureAuthenticationResponse?): Builder =
            apply {
                this.threeDSecure = threeDSecure
            }

        override fun build(): AuthenticationResponse =
            AuthenticationResponse(liabilityShift = liabilityShift, threeDSecure = threeDSecure)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is AuthenticationResponse &&
                liabilityShift == other.liabilityShift &&
                threeDSecure == other.threeDSecure)

    override fun hashCode(): Int = Objects.hash(liabilityShift, threeDSecure)

    override fun toString(): String =
        "AuthenticationResponse{liabilityShift=$liabilityShift, threeDSecure=$threeDSecure}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<AuthenticationResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
