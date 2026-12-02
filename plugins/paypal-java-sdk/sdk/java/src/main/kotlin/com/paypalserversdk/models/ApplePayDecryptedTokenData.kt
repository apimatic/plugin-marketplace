package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.ApplePayPaymentDataType
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Information about the Payment data obtained by decrypting Apple Pay token. */
@Serializable(with = ApplePayDecryptedTokenData.Serializer::class)
@KeepGeneratedSerializer
class ApplePayDecryptedTokenData
private constructor(
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("transaction_amount")
    @get:JvmName("transactionAmount")
    val transactionAmount: Money? = null,
    /** The payment card to use to fund a payment. Can be a credit or debit card. */
    @SerialName("tokenized_card")
    @get:JvmName("tokenizedCard")
    val tokenizedCard: ApplePayTokenizedCard,
    /**
     * Apple Pay Hex-encoded device manufacturer identifier. The pattern is defined by an external
     * party and supports Unicode.
     */
    @SerialName("device_manufacturer_id")
    @get:JvmName("deviceManufacturerId")
    val deviceManufacturerId: String? = null,
    /**
     * Indicates the type of payment data passed, in case of Non China the payment data is 3DSECURE
     * and for China it is EMV.
     */
    @SerialName("payment_data_type")
    @get:JvmName("paymentDataType")
    val paymentDataType: ApplePayPaymentDataType? = null,
    /**
     * Information about the decrypted apple pay payment data for the token like cryptogram, eci
     * indicator.
     */
    @SerialName("payment_data")
    @get:JvmName("paymentData")
    val paymentData: ApplePayPaymentData? = null,
) : JsonSerializable {

    interface TokenizedCardStage {
        fun tokenizedCard(tokenizedCard: ApplePayTokenizedCard): FinalStage
    }

    interface FinalStage {
        fun transactionAmount(transactionAmount: Money?): FinalStage

        fun tokenizedCard(tokenizedCard: ApplePayTokenizedCard): FinalStage

        fun deviceManufacturerId(deviceManufacturerId: String?): FinalStage

        fun paymentDataType(paymentDataType: ApplePayPaymentDataType?): FinalStage

        fun paymentData(paymentData: ApplePayPaymentData?): FinalStage

        fun build(): ApplePayDecryptedTokenData
    }

    private class Builder : TokenizedCardStage, FinalStage {
        private var transactionAmount: Money? = null
        private var tokenizedCard: ApplePayTokenizedCard? = null
        private var deviceManufacturerId: String? = null
        private var paymentDataType: ApplePayPaymentDataType? = null
        private var paymentData: ApplePayPaymentData? = null

        constructor()

        constructor(from: ApplePayDecryptedTokenData) {
            transactionAmount = from.transactionAmount
            tokenizedCard = from.tokenizedCard
            deviceManufacturerId = from.deviceManufacturerId
            paymentDataType = from.paymentDataType
            paymentData = from.paymentData
        }

        override fun transactionAmount(transactionAmount: Money?): Builder = apply {
            this.transactionAmount = transactionAmount
        }

        override fun tokenizedCard(tokenizedCard: ApplePayTokenizedCard): Builder = apply {
            this.tokenizedCard = tokenizedCard
        }

        override fun deviceManufacturerId(deviceManufacturerId: String?): Builder = apply {
            this.deviceManufacturerId = deviceManufacturerId
        }

        override fun paymentDataType(paymentDataType: ApplePayPaymentDataType?): Builder = apply {
            this.paymentDataType = paymentDataType
        }

        override fun paymentData(paymentData: ApplePayPaymentData?): Builder = apply {
            this.paymentData = paymentData
        }

        override fun build(): ApplePayDecryptedTokenData =
            ApplePayDecryptedTokenData(
                transactionAmount = transactionAmount,
                tokenizedCard = checkNotNull(tokenizedCard) { "tokenizedCard is required" },
                deviceManufacturerId = deviceManufacturerId,
                paymentDataType = paymentDataType,
                paymentData = paymentData,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ApplePayDecryptedTokenData &&
                transactionAmount == other.transactionAmount &&
                tokenizedCard == other.tokenizedCard &&
                deviceManufacturerId == other.deviceManufacturerId &&
                paymentDataType == other.paymentDataType &&
                paymentData == other.paymentData)

    override fun hashCode(): Int =
        Objects.hash(
            transactionAmount,
            tokenizedCard,
            deviceManufacturerId,
            paymentDataType,
            paymentData,
        )

    override fun toString(): String =
        "ApplePayDecryptedTokenData{transactionAmount=$transactionAmount, tokenizedCard=$tokenizedCard, deviceManufacturerId=$deviceManufacturerId, paymentDataType=$paymentDataType, paymentData=$paymentData}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ApplePayDecryptedTokenData>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): TokenizedCardStage = Builder()
    }
}
