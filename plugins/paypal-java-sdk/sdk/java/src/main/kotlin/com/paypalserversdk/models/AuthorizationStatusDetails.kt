package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.AuthorizationIncompleteReason
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The details of the authorized payment status. */
@Serializable(with = AuthorizationStatusDetails.Serializer::class)
@KeepGeneratedSerializer
class AuthorizationStatusDetails
private constructor(
    /** The reason why the authorized status is `PENDING`. */
    @SerialName("reason") @get:JvmName("reason") val reason: AuthorizationIncompleteReason? = null
) : JsonSerializable {

    interface FinalStage {
        fun reason(reason: AuthorizationIncompleteReason?): FinalStage

        fun build(): AuthorizationStatusDetails
    }

    private class Builder : FinalStage {
        private var reason: AuthorizationIncompleteReason? = null

        constructor()

        constructor(from: AuthorizationStatusDetails) {
            reason = from.reason
        }

        override fun reason(reason: AuthorizationIncompleteReason?): Builder = apply {
            this.reason = reason
        }

        override fun build(): AuthorizationStatusDetails =
            AuthorizationStatusDetails(reason = reason)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is AuthorizationStatusDetails && reason == other.reason)

    override fun hashCode(): Int = Objects.hash(reason)

    override fun toString(): String = "AuthorizationStatusDetails{reason=$reason}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<AuthorizationStatusDetails>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
