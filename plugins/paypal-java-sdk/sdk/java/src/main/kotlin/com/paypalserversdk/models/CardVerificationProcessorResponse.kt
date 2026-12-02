package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.AvsCode
import com.paypalserversdk.models.enums.CvvCode
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * The processor response information for payment requests, such as direct credit card transactions.
 */
@Serializable(with = CardVerificationProcessorResponse.Serializer::class)
@KeepGeneratedSerializer
class CardVerificationProcessorResponse
private constructor(
    /**
     * The address verification code for Visa, Discover, Mastercard, or American Express
     * transactions.
     */
    @SerialName("avs_code") @get:JvmName("avsCode") val avsCode: AvsCode? = null,
    /** The card verification value code for for Visa, Discover, Mastercard, or American Express. */
    @SerialName("cvv_code") @get:JvmName("cvvCode") val cvvCode: CvvCode? = null,
) : JsonSerializable {

    interface FinalStage {
        fun avsCode(avsCode: AvsCode?): FinalStage

        fun cvvCode(cvvCode: CvvCode?): FinalStage

        fun build(): CardVerificationProcessorResponse
    }

    private class Builder : FinalStage {
        private var avsCode: AvsCode? = null
        private var cvvCode: CvvCode? = null

        constructor()

        constructor(from: CardVerificationProcessorResponse) {
            avsCode = from.avsCode
            cvvCode = from.cvvCode
        }

        override fun avsCode(avsCode: AvsCode?): Builder = apply { this.avsCode = avsCode }

        override fun cvvCode(cvvCode: CvvCode?): Builder = apply { this.cvvCode = cvvCode }

        override fun build(): CardVerificationProcessorResponse =
            CardVerificationProcessorResponse(avsCode = avsCode, cvvCode = cvvCode)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CardVerificationProcessorResponse &&
                avsCode == other.avsCode &&
                cvvCode == other.cvvCode)

    override fun hashCode(): Int = Objects.hash(avsCode, cvvCode)

    override fun toString(): String =
        "CardVerificationProcessorResponse{avsCode=$avsCode, cvvCode=$cvvCode}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CardVerificationProcessorResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
