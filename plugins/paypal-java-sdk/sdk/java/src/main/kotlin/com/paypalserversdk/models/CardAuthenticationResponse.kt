package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Results of Authentication such as 3D Secure. */
@Serializable(with = CardAuthenticationResponse.Serializer::class)
@KeepGeneratedSerializer
class CardAuthenticationResponse
private constructor(
    /** Results of 3D Secure Authentication. */
    @SerialName("three_d_secure")
    @get:JvmName("threeDSecure")
    val threeDSecure: ThreeDSecureCardAuthenticationResponse? = null
) : JsonSerializable {

    interface FinalStage {
        fun threeDSecure(threeDSecure: ThreeDSecureCardAuthenticationResponse?): FinalStage

        fun build(): CardAuthenticationResponse
    }

    private class Builder : FinalStage {
        private var threeDSecure: ThreeDSecureCardAuthenticationResponse? = null

        constructor()

        constructor(from: CardAuthenticationResponse) {
            threeDSecure = from.threeDSecure
        }

        override fun threeDSecure(threeDSecure: ThreeDSecureCardAuthenticationResponse?): Builder =
            apply {
                this.threeDSecure = threeDSecure
            }

        override fun build(): CardAuthenticationResponse =
            CardAuthenticationResponse(threeDSecure = threeDSecure)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CardAuthenticationResponse && threeDSecure == other.threeDSecure)

    override fun hashCode(): Int = Objects.hash(threeDSecure)

    override fun toString(): String = "CardAuthenticationResponse{threeDSecure=$threeDSecure}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CardAuthenticationResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
