package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Representation of card details as received in the request. */
@Serializable(with = CardFromRequest.Serializer::class)
@KeepGeneratedSerializer
class CardFromRequest
private constructor(
    /**
     * The year and month, in ISO-8601 `YYYY-MM` date format. See
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6).
     */
    @SerialName("expiry") @get:JvmName("expiry") val expiry: String? = null,
    /** The last digits of the payment card. */
    @SerialName("last_digits") @get:JvmName("lastDigits") val lastDigits: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun expiry(expiry: String?): FinalStage

        fun lastDigits(lastDigits: String?): FinalStage

        fun build(): CardFromRequest
    }

    private class Builder : FinalStage {
        private var expiry: String? = null
        private var lastDigits: String? = null

        constructor()

        constructor(from: CardFromRequest) {
            expiry = from.expiry
            lastDigits = from.lastDigits
        }

        override fun expiry(expiry: String?): Builder = apply { this.expiry = expiry }

        override fun lastDigits(lastDigits: String?): Builder = apply {
            this.lastDigits = lastDigits
        }

        override fun build(): CardFromRequest =
            CardFromRequest(expiry = expiry, lastDigits = lastDigits)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CardFromRequest && expiry == other.expiry && lastDigits == other.lastDigits)

    override fun hashCode(): Int = Objects.hash(expiry, lastDigits)

    override fun toString(): String = "CardFromRequest{expiry=$expiry, lastDigits=$lastDigits}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CardFromRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
