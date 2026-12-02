package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Information used to pay using BLIK level_0 flow. */
@Serializable(with = BlikLevel0PaymentObject.Serializer::class)
@KeepGeneratedSerializer
class BlikLevel0PaymentObject
private constructor(
    /** The 6-digit code used to authenticate a consumer within BLIK. */
    @SerialName("auth_code") @get:JvmName("authCode") val authCode: String
) : JsonSerializable {

    interface AuthCodeStage {
        fun authCode(authCode: String): FinalStage
    }

    interface FinalStage {
        fun authCode(authCode: String): FinalStage

        fun build(): BlikLevel0PaymentObject
    }

    private class Builder : AuthCodeStage, FinalStage {
        private var authCode: String? = null

        constructor()

        constructor(from: BlikLevel0PaymentObject) {
            authCode = from.authCode
        }

        override fun authCode(authCode: String): Builder = apply { this.authCode = authCode }

        override fun build(): BlikLevel0PaymentObject =
            BlikLevel0PaymentObject(authCode = checkNotNull(authCode) { "authCode is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is BlikLevel0PaymentObject && authCode == other.authCode)

    override fun hashCode(): Int = Objects.hash(authCode)

    override fun toString(): String = "BlikLevel0PaymentObject{authCode=$authCode}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<BlikLevel0PaymentObject>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): AuthCodeStage = Builder()
    }
}
