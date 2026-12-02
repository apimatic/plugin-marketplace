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
 * Information about the decrypted apple pay payment data for the token like cryptogram, eci
 * indicator.
 */
@Serializable(with = ApplePayPaymentData.Serializer::class)
@KeepGeneratedSerializer
class ApplePayPaymentData
private constructor(
    /**
     * Online payment cryptogram, as defined by 3D Secure. The pattern is defined by an external
     * party and supports Unicode.
     */
    @SerialName("cryptogram") @get:JvmName("cryptogram") val cryptogram: String? = null,
    /**
     * ECI indicator, as defined by 3- Secure. The pattern is defined by an external party and
     * supports Unicode.
     */
    @SerialName("eci_indicator") @get:JvmName("eciIndicator") val eciIndicator: String? = null,
    /**
     * Encoded Apple Pay EMV Payment Structure used for payments in China. The pattern is defined by
     * an external party and supports Unicode.
     */
    @SerialName("emv_data") @get:JvmName("emvData") val emvData: String? = null,
    /**
     * Bank Key encrypted Apple Pay PIN. The pattern is defined by an external party and supports
     * Unicode.
     */
    @SerialName("pin") @get:JvmName("pin") val pin: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun cryptogram(cryptogram: String?): FinalStage

        fun eciIndicator(eciIndicator: String?): FinalStage

        fun emvData(emvData: String?): FinalStage

        fun pin(pin: String?): FinalStage

        fun build(): ApplePayPaymentData
    }

    private class Builder : FinalStage {
        private var cryptogram: String? = null
        private var eciIndicator: String? = null
        private var emvData: String? = null
        private var pin: String? = null

        constructor()

        constructor(from: ApplePayPaymentData) {
            cryptogram = from.cryptogram
            eciIndicator = from.eciIndicator
            emvData = from.emvData
            pin = from.pin
        }

        override fun cryptogram(cryptogram: String?): Builder = apply {
            this.cryptogram = cryptogram
        }

        override fun eciIndicator(eciIndicator: String?): Builder = apply {
            this.eciIndicator = eciIndicator
        }

        override fun emvData(emvData: String?): Builder = apply { this.emvData = emvData }

        override fun pin(pin: String?): Builder = apply { this.pin = pin }

        override fun build(): ApplePayPaymentData =
            ApplePayPaymentData(
                cryptogram = cryptogram,
                eciIndicator = eciIndicator,
                emvData = emvData,
                pin = pin,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ApplePayPaymentData &&
                cryptogram == other.cryptogram &&
                eciIndicator == other.eciIndicator &&
                emvData == other.emvData &&
                pin == other.pin)

    override fun hashCode(): Int = Objects.hash(cryptogram, eciIndicator, emvData, pin)

    override fun toString(): String =
        "ApplePayPaymentData{cryptogram=$cryptogram, eciIndicator=$eciIndicator, emvData=$emvData, pin=$pin}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ApplePayPaymentData>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
