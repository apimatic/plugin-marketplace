package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.net.URI
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Customizes the payer experience during the approval process for the payment. */
@Serializable(with = GooglePayExperienceContext.Serializer::class)
@KeepGeneratedSerializer
class GooglePayExperienceContext
private constructor(
    /** Describes the URL. */
    @SerialName("return_url") @get:JvmName("returnUrl") val returnUrl: @Contextual URI,
    /** Describes the URL. */
    @SerialName("cancel_url") @get:JvmName("cancelUrl") val cancelUrl: @Contextual URI,
) : JsonSerializable {

    interface ReturnUrlStage {
        fun returnUrl(returnUrl: URI): CancelUrlStage
    }

    interface CancelUrlStage {
        fun cancelUrl(cancelUrl: URI): FinalStage
    }

    interface FinalStage {
        fun returnUrl(returnUrl: URI): FinalStage

        fun cancelUrl(cancelUrl: URI): FinalStage

        fun build(): GooglePayExperienceContext
    }

    private class Builder : ReturnUrlStage, CancelUrlStage, FinalStage {
        private var returnUrl: URI? = null
        private var cancelUrl: URI? = null

        constructor()

        constructor(from: GooglePayExperienceContext) {
            returnUrl = from.returnUrl
            cancelUrl = from.cancelUrl
        }

        override fun returnUrl(returnUrl: URI): Builder = apply { this.returnUrl = returnUrl }

        override fun cancelUrl(cancelUrl: URI): Builder = apply { this.cancelUrl = cancelUrl }

        override fun build(): GooglePayExperienceContext =
            GooglePayExperienceContext(
                returnUrl = checkNotNull(returnUrl) { "returnUrl is required" },
                cancelUrl = checkNotNull(cancelUrl) { "cancelUrl is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GooglePayExperienceContext &&
                returnUrl == other.returnUrl &&
                cancelUrl == other.cancelUrl)

    override fun hashCode(): Int = Objects.hash(returnUrl, cancelUrl)

    override fun toString(): String =
        "GooglePayExperienceContext{returnUrl=$returnUrl, cancelUrl=$cancelUrl}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<GooglePayExperienceContext>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): ReturnUrlStage = Builder()
    }
}
