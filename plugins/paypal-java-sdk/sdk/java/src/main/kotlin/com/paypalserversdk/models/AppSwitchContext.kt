package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Merchant provided details of the native app or mobile web browser to facilitate buyer's app
 * switch to the PayPal consumer app.
 */
@Serializable(with = AppSwitchContext.Serializer::class)
@KeepGeneratedSerializer
class AppSwitchContext
private constructor(
    /**
     * Merchant provided, buyer's native app preferences to app switch to the PayPal consumer app.
     */
    @SerialName("native_app") @get:JvmName("nativeApp") val nativeApp: NativeAppContext? = null,
    /** Buyer's mobile web browser context to app switch to the PayPal consumer app. */
    @SerialName("mobile_web") @get:JvmName("mobileWeb") val mobileWeb: MobileWebContext? = null,
) : JsonSerializable {

    interface FinalStage {
        fun nativeApp(nativeApp: NativeAppContext?): FinalStage

        fun mobileWeb(mobileWeb: MobileWebContext?): FinalStage

        fun build(): AppSwitchContext
    }

    private class Builder : FinalStage {
        private var nativeApp: NativeAppContext? = null
        private var mobileWeb: MobileWebContext? = null

        constructor()

        constructor(from: AppSwitchContext) {
            nativeApp = from.nativeApp
            mobileWeb = from.mobileWeb
        }

        override fun nativeApp(nativeApp: NativeAppContext?): Builder = apply {
            this.nativeApp = nativeApp
        }

        override fun mobileWeb(mobileWeb: MobileWebContext?): Builder = apply {
            this.mobileWeb = mobileWeb
        }

        override fun build(): AppSwitchContext =
            AppSwitchContext(nativeApp = nativeApp, mobileWeb = mobileWeb)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is AppSwitchContext &&
                nativeApp == other.nativeApp &&
                mobileWeb == other.mobileWeb)

    override fun hashCode(): Int = Objects.hash(nativeApp, mobileWeb)

    override fun toString(): String = "AppSwitchContext{nativeApp=$nativeApp, mobileWeb=$mobileWeb}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<AppSwitchContext>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
