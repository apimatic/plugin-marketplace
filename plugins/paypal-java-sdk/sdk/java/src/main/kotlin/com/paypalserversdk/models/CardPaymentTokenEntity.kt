package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.CardBrand
import com.paypalserversdk.models.enums.CardType
import com.paypalserversdk.models.enums.CardVerificationStatus
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Full representation of a Card Payment Token. */
@Serializable(with = CardPaymentTokenEntity.Serializer::class)
@KeepGeneratedSerializer
class CardPaymentTokenEntity
private constructor(
    /** The card holder's name as it appears on the card. */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    /** The last digits of the payment card. */
    @SerialName("last_digits") @get:JvmName("lastDigits") val lastDigits: String? = null,
    /** The card network or brand. Applies to credit, debit, gift, and payment cards. */
    @SerialName("brand") @get:JvmName("brand") val brand: CardBrand? = null,
    /**
     * The year and month, in ISO-8601 `YYYY-MM` date format. See
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6).
     */
    @SerialName("expiry") @get:JvmName("expiry") val expiry: String? = null,
    /** Address request details. */
    @SerialName("billing_address")
    @get:JvmName("billingAddress")
    val billingAddress: CardResponseAddress? = null,
    /** Verification status of Card. */
    @SerialName("verification_status")
    @get:JvmName("verificationStatus")
    val verificationStatus: CardVerificationStatus? = null,
    /** Card Verification details including the authorization details and 3D SECURE details. */
    @SerialName("verification")
    @get:JvmName("verification")
    val verification: CardVerificationDetails? = null,
    /** Previous network transaction reference including id in response. */
    @SerialName("network_transaction_reference")
    @get:JvmName("networkTransactionReference")
    val networkTransactionReference: NetworkTransactionReferenceEntity? = null,
    /** Results of Authentication such as 3D Secure. */
    @SerialName("authentication_result")
    @get:JvmName("authenticationResult")
    val authenticationResult: CardAuthenticationResponse? = null,
    /** Bank Identification Number (BIN) details used to fund a payment. */
    @SerialName("bin_details") @get:JvmName("binDetails") val binDetails: BinDetails? = null,
    /** Type of card. i.e Credit, Debit and so on. */
    @SerialName("type") @get:JvmName("type") val type: CardType? = null,
) : JsonSerializable {

    interface FinalStage {
        fun name(name: String?): FinalStage

        fun lastDigits(lastDigits: String?): FinalStage

        fun brand(brand: CardBrand?): FinalStage

        fun expiry(expiry: String?): FinalStage

        fun billingAddress(billingAddress: CardResponseAddress?): FinalStage

        fun verificationStatus(verificationStatus: CardVerificationStatus?): FinalStage

        fun verification(verification: CardVerificationDetails?): FinalStage

        fun networkTransactionReference(
            networkTransactionReference: NetworkTransactionReferenceEntity?
        ): FinalStage

        fun authenticationResult(authenticationResult: CardAuthenticationResponse?): FinalStage

        fun binDetails(binDetails: BinDetails?): FinalStage

        fun type(type: CardType?): FinalStage

        fun build(): CardPaymentTokenEntity
    }

    private class Builder : FinalStage {
        private var name: String? = null
        private var lastDigits: String? = null
        private var brand: CardBrand? = null
        private var expiry: String? = null
        private var billingAddress: CardResponseAddress? = null
        private var verificationStatus: CardVerificationStatus? = null
        private var verification: CardVerificationDetails? = null
        private var networkTransactionReference: NetworkTransactionReferenceEntity? = null
        private var authenticationResult: CardAuthenticationResponse? = null
        private var binDetails: BinDetails? = null
        private var type: CardType? = null

        constructor()

        constructor(from: CardPaymentTokenEntity) {
            name = from.name
            lastDigits = from.lastDigits
            brand = from.brand
            expiry = from.expiry
            billingAddress = from.billingAddress
            verificationStatus = from.verificationStatus
            verification = from.verification
            networkTransactionReference = from.networkTransactionReference
            authenticationResult = from.authenticationResult
            binDetails = from.binDetails
            type = from.type
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun lastDigits(lastDigits: String?): Builder = apply {
            this.lastDigits = lastDigits
        }

        override fun brand(brand: CardBrand?): Builder = apply { this.brand = brand }

        override fun expiry(expiry: String?): Builder = apply { this.expiry = expiry }

        override fun billingAddress(billingAddress: CardResponseAddress?): Builder = apply {
            this.billingAddress = billingAddress
        }

        override fun verificationStatus(verificationStatus: CardVerificationStatus?): Builder =
            apply {
                this.verificationStatus = verificationStatus
            }

        override fun verification(verification: CardVerificationDetails?): Builder = apply {
            this.verification = verification
        }

        override fun networkTransactionReference(
            networkTransactionReference: NetworkTransactionReferenceEntity?
        ): Builder = apply { this.networkTransactionReference = networkTransactionReference }

        override fun authenticationResult(
            authenticationResult: CardAuthenticationResponse?
        ): Builder = apply { this.authenticationResult = authenticationResult }

        override fun binDetails(binDetails: BinDetails?): Builder = apply {
            this.binDetails = binDetails
        }

        override fun type(type: CardType?): Builder = apply { this.type = type }

        override fun build(): CardPaymentTokenEntity =
            CardPaymentTokenEntity(
                name = name,
                lastDigits = lastDigits,
                brand = brand,
                expiry = expiry,
                billingAddress = billingAddress,
                verificationStatus = verificationStatus,
                verification = verification,
                networkTransactionReference = networkTransactionReference,
                authenticationResult = authenticationResult,
                binDetails = binDetails,
                type = type,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CardPaymentTokenEntity &&
                name == other.name &&
                lastDigits == other.lastDigits &&
                brand == other.brand &&
                expiry == other.expiry &&
                billingAddress == other.billingAddress &&
                verificationStatus == other.verificationStatus &&
                verification == other.verification &&
                networkTransactionReference == other.networkTransactionReference &&
                authenticationResult == other.authenticationResult &&
                binDetails == other.binDetails &&
                type == other.type)

    override fun hashCode(): Int =
        Objects.hash(
            name,
            lastDigits,
            brand,
            expiry,
            billingAddress,
            verificationStatus,
            verification,
            networkTransactionReference,
            authenticationResult,
            binDetails,
            type,
        )

    override fun toString(): String =
        "CardPaymentTokenEntity{name=$name, lastDigits=$lastDigits, brand=$brand, expiry=$expiry, billingAddress=$billingAddress, verificationStatus=$verificationStatus, verification=$verification, networkTransactionReference=$networkTransactionReference, authenticationResult=$authenticationResult, binDetails=$binDetails, type=$type}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CardPaymentTokenEntity>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
