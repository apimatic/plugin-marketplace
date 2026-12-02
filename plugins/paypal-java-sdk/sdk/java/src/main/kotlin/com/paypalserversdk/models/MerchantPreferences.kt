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

/** The merchant preferences for a subscription. */
@Serializable(with = MerchantPreferences.Serializer::class)
@KeepGeneratedSerializer
class MerchantPreferences
private constructor(
    /** The URL where the customer is redirected after the customer approves the payment. */
    @SerialName("return_url") @get:JvmName("returnUrl") val returnUrl: @Contextual URI? = null,
    /** The URL where the customer is redirected after the customer cancels the payment. */
    @SerialName("cancel_url") @get:JvmName("cancelUrl") val cancelUrl: @Contextual URI? = null,
) : JsonSerializable {

    interface FinalStage {
        fun returnUrl(returnUrl: URI?): FinalStage

        fun cancelUrl(cancelUrl: URI?): FinalStage

        fun build(): MerchantPreferences
    }

    private class Builder : FinalStage {
        private var returnUrl: URI? = null
        private var cancelUrl: URI? = null

        constructor()

        constructor(from: MerchantPreferences) {
            returnUrl = from.returnUrl
            cancelUrl = from.cancelUrl
        }

        override fun returnUrl(returnUrl: URI?): Builder = apply { this.returnUrl = returnUrl }

        override fun cancelUrl(cancelUrl: URI?): Builder = apply { this.cancelUrl = cancelUrl }

        override fun build(): MerchantPreferences =
            MerchantPreferences(returnUrl = returnUrl, cancelUrl = cancelUrl)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is MerchantPreferences &&
                returnUrl == other.returnUrl &&
                cancelUrl == other.cancelUrl)

    override fun hashCode(): Int = Objects.hash(returnUrl, cancelUrl)

    override fun toString(): String =
        "MerchantPreferences{returnUrl=$returnUrl, cancelUrl=$cancelUrl}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<MerchantPreferences>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
