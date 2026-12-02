package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.CallbackEvents
import java.net.URI
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** CallBack Configuration that the merchant can provide to PayPal/Venmo. */
@Serializable(with = CallbackConfiguration.Serializer::class)
@KeepGeneratedSerializer
class CallbackConfiguration
private constructor(
    /** An array of callback events merchant can subscribe to for the corresponding callback url. */
    @SerialName("callback_events")
    @get:JvmName("callbackEvents")
    val callbackEvents: List<CallbackEvents>,
    /**
     * Merchant provided CallBack url.PayPal/Venmo will use this url to call the merchant back when
     * the events occur .PayPal/Venmo expects a secured url usually in the https format.merchant can
     * append the cart id or other params part of the url as query or path params.
     */
    @SerialName("callback_url") @get:JvmName("callbackUrl") val callbackUrl: @Contextual URI,
) : JsonSerializable {

    interface CallbackEventsStage {
        fun callbackEvents(callbackEvents: List<CallbackEvents>): CallbackUrlStage
    }

    interface CallbackUrlStage {
        fun callbackUrl(callbackUrl: URI): FinalStage
    }

    interface FinalStage {
        fun callbackEvents(callbackEvents: List<CallbackEvents>): FinalStage

        fun callbackUrl(callbackUrl: URI): FinalStage

        fun build(): CallbackConfiguration
    }

    private class Builder : CallbackEventsStage, CallbackUrlStage, FinalStage {
        private var callbackEvents: List<CallbackEvents>? = null
        private var callbackUrl: URI? = null

        constructor()

        constructor(from: CallbackConfiguration) {
            callbackEvents = from.callbackEvents
            callbackUrl = from.callbackUrl
        }

        override fun callbackEvents(callbackEvents: List<CallbackEvents>): Builder = apply {
            this.callbackEvents = callbackEvents
        }

        override fun callbackUrl(callbackUrl: URI): Builder = apply {
            this.callbackUrl = callbackUrl
        }

        override fun build(): CallbackConfiguration =
            CallbackConfiguration(
                callbackEvents =
                    Collections.unmodifiableList(
                        ArrayList(checkNotNull(callbackEvents) { "callbackEvents is required" })
                    ),
                callbackUrl = checkNotNull(callbackUrl) { "callbackUrl is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CallbackConfiguration &&
                callbackEvents == other.callbackEvents &&
                callbackUrl == other.callbackUrl)

    override fun hashCode(): Int = Objects.hash(callbackEvents, callbackUrl)

    override fun toString(): String =
        "CallbackConfiguration{callbackEvents=$callbackEvents, callbackUrl=$callbackUrl}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<CallbackConfiguration>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CallbackEventsStage = Builder()
    }
}
