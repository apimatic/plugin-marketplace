package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.OsType
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Merchant provided, buyer's native app preferences to app switch to the PayPal consumer app. */
@Serializable(with = NativeAppContext.Serializer::class)
@KeepGeneratedSerializer
class NativeAppContext
private constructor(
    /** Operating System type of the device that the buyer is using. */
    @SerialName("os_type") @get:JvmName("osType") val osType: OsType? = null,
    /** Operating System version of the device that the buyer is using. */
    @SerialName("os_version") @get:JvmName("osVersion") val osVersion: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun osType(osType: OsType?): FinalStage

        fun osVersion(osVersion: String?): FinalStage

        fun build(): NativeAppContext
    }

    private class Builder : FinalStage {
        private var osType: OsType? = null
        private var osVersion: String? = null

        constructor()

        constructor(from: NativeAppContext) {
            osType = from.osType
            osVersion = from.osVersion
        }

        override fun osType(osType: OsType?): Builder = apply { this.osType = osType }

        override fun osVersion(osVersion: String?): Builder = apply { this.osVersion = osVersion }

        override fun build(): NativeAppContext =
            NativeAppContext(osType = osType, osVersion = osVersion)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is NativeAppContext && osType == other.osType && osVersion == other.osVersion)

    override fun hashCode(): Int = Objects.hash(osType, osVersion)

    override fun toString(): String = "NativeAppContext{osType=$osType, osVersion=$osVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<NativeAppContext>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
