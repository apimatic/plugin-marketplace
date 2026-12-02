package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.EciFlag
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The Third Party Network token used to fund a payment. */
@Serializable(with = NetworkToken.Serializer::class)
@KeepGeneratedSerializer
class NetworkToken
private constructor(
    /** Third party network token number. */
    @SerialName("number") @get:JvmName("number") val number: String,
    /**
     * The year and month, in ISO-8601 `YYYY-MM` date format. See
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6).
     */
    @SerialName("expiry") @get:JvmName("expiry") val expiry: String,
    /**
     * An Encrypted one-time use value that's sent along with Network Token. This field is not
     * required to be present for recurring transactions.
     */
    @SerialName("cryptogram") @get:JvmName("cryptogram") val cryptogram: String? = null,
    /**
     * Electronic Commerce Indicator (ECI). The ECI value is part of the 2 data elements that
     * indicate the transaction was processed electronically. This should be passed on the
     * authorization transaction to the Gateway/Processor.
     */
    @SerialName("eci_flag") @get:JvmName("eciFlag") val eciFlag: EciFlag? = null,
    /**
     * A TRID, or a Token Requestor ID, is an identifier used by merchants to request network tokens
     * from card networks. A TRID is a precursor to obtaining a network token for a credit card
     * primary account number (PAN), and will aid in enabling secure card on file (COF) payments and
     * reducing fraud.
     */
    @SerialName("token_requestor_id")
    @get:JvmName("tokenRequestorId")
    val tokenRequestorId: String? = null,
) : JsonSerializable {

    interface NumberStage {
        fun number(number: String): ExpiryStage
    }

    interface ExpiryStage {
        fun expiry(expiry: String): FinalStage
    }

    interface FinalStage {
        fun number(number: String): FinalStage

        fun expiry(expiry: String): FinalStage

        fun cryptogram(cryptogram: String?): FinalStage

        fun eciFlag(eciFlag: EciFlag?): FinalStage

        fun tokenRequestorId(tokenRequestorId: String?): FinalStage

        fun build(): NetworkToken
    }

    private class Builder : NumberStage, ExpiryStage, FinalStage {
        private var number: String? = null
        private var expiry: String? = null
        private var cryptogram: String? = null
        private var eciFlag: EciFlag? = null
        private var tokenRequestorId: String? = null

        constructor()

        constructor(from: NetworkToken) {
            number = from.number
            expiry = from.expiry
            cryptogram = from.cryptogram
            eciFlag = from.eciFlag
            tokenRequestorId = from.tokenRequestorId
        }

        override fun number(number: String): Builder = apply { this.number = number }

        override fun expiry(expiry: String): Builder = apply { this.expiry = expiry }

        override fun cryptogram(cryptogram: String?): Builder = apply {
            this.cryptogram = cryptogram
        }

        override fun eciFlag(eciFlag: EciFlag?): Builder = apply { this.eciFlag = eciFlag }

        override fun tokenRequestorId(tokenRequestorId: String?): Builder = apply {
            this.tokenRequestorId = tokenRequestorId
        }

        override fun build(): NetworkToken =
            NetworkToken(
                number = checkNotNull(number) { "number is required" },
                expiry = checkNotNull(expiry) { "expiry is required" },
                cryptogram = cryptogram,
                eciFlag = eciFlag,
                tokenRequestorId = tokenRequestorId,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is NetworkToken &&
                number == other.number &&
                expiry == other.expiry &&
                cryptogram == other.cryptogram &&
                eciFlag == other.eciFlag &&
                tokenRequestorId == other.tokenRequestorId)

    override fun hashCode(): Int =
        Objects.hash(number, expiry, cryptogram, eciFlag, tokenRequestorId)

    override fun toString(): String =
        "NetworkToken{number=$number, expiry=$expiry, cryptogram=$cryptogram, eciFlag=$eciFlag, tokenRequestorId=$tokenRequestorId}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<NetworkToken>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): NumberStage = Builder()
    }
}
