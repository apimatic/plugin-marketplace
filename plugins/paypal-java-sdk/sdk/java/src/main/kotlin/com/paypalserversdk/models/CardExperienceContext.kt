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

/** Customizes the payer experience during the 3DS Approval for payment. */
@Serializable(with = CardExperienceContext.Serializer::class)
@KeepGeneratedSerializer
class CardExperienceContext
private constructor(
    /** Describes the URL. */
    @SerialName("return_url") @get:JvmName("returnUrl") val returnUrl: @Contextual URI? = null,
    /** Describes the URL. */
    @SerialName("cancel_url") @get:JvmName("cancelUrl") val cancelUrl: @Contextual URI? = null,
) : JsonSerializable {

    interface FinalStage {
        fun returnUrl(returnUrl: URI?): FinalStage

        fun cancelUrl(cancelUrl: URI?): FinalStage

        fun build(): CardExperienceContext
    }

    private class Builder : FinalStage {
        private var returnUrl: URI? = null
        private var cancelUrl: URI? = null

        constructor()

        constructor(from: CardExperienceContext) {
            returnUrl = from.returnUrl
            cancelUrl = from.cancelUrl
        }

        override fun returnUrl(returnUrl: URI?): Builder = apply { this.returnUrl = returnUrl }

        override fun cancelUrl(cancelUrl: URI?): Builder = apply { this.cancelUrl = cancelUrl }

        override fun build(): CardExperienceContext =
            CardExperienceContext(returnUrl = returnUrl, cancelUrl = cancelUrl)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CardExperienceContext &&
                returnUrl == other.returnUrl &&
                cancelUrl == other.cancelUrl)

    override fun hashCode(): Int = Objects.hash(returnUrl, cancelUrl)

    override fun toString(): String =
        "CardExperienceContext{returnUrl=$returnUrl, cancelUrl=$cancelUrl}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CardExperienceContext>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
