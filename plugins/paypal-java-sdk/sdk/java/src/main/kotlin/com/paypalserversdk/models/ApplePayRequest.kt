package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Information needed to pay using ApplePay. */
@Serializable(with = ApplePayRequest.Serializer::class)
@KeepGeneratedSerializer
class ApplePayRequest
private constructor(
    /**
     * ApplePay transaction identifier, this will be the unique identifier for this transaction
     * provided by Apple. The pattern is defined by an external party and supports Unicode.
     */
    @SerialName("id") @get:JvmName("id") val id: String? = null,
    /** The full name representation like Mr J Smith. */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    /**
     * The internationalized email address. Note: Up to 64 characters are allowed before and 255
     * characters are allowed after the @ sign. However, the generally accepted maximum length for
     * an email address is 254 characters. The pattern verifies that an unquoted @ sign exists.
     */
    @SerialName("email_address") @get:JvmName("emailAddress") val emailAddress: String? = null,
    /**
     * The phone number in its canonical international
     * [E.164 numbering plan format](https://www.itu.int/rec/T-REC-E.164/en).
     */
    @SerialName("phone_number")
    @get:JvmName("phoneNumber")
    val phoneNumber: PhoneNumberOrders? = null,
    /** Information about the Payment data obtained by decrypting Apple Pay token. */
    @SerialName("decrypted_token")
    @get:JvmName("decryptedToken")
    val decryptedToken: ApplePayDecryptedTokenData? = null,
    /**
     * Provides additional details to process a payment using a `card` that has been stored or is
     * intended to be stored (also referred to as stored_credential or card-on-file). Parameter
     * compatibility: `payment_type=ONE_TIME` is compatible only with `payment_initiator=CUSTOMER`.
     * `usage=FIRST` is compatible only with `payment_initiator=CUSTOMER`.
     * `previous_transaction_reference` or `previous_network_transaction_reference` is compatible
     * only with `payment_initiator=MERCHANT`. Only one of the parameters -
     * `previous_transaction_reference` and `previous_network_transaction_reference` - can be
     * present in the request.
     */
    @SerialName("stored_credential")
    @get:JvmName("storedCredential")
    val storedCredential: CardStoredCredential? = null,
    /**
     * The PayPal-generated ID for the vaulted payment source. This ID should be stored on the
     * merchant's server so the saved payment source can be used for future transactions.
     */
    @SerialName("vault_id") @get:JvmName("vaultId") val vaultId: String? = null,
    /** Additional attributes associated with apple pay. */
    @SerialName("attributes") @get:JvmName("attributes") val attributes: ApplePayAttributes? = null,
    /** Customizes the payer experience during the approval process for the payment. */
    @SerialName("experience_context")
    @get:JvmName("experienceContext")
    val experienceContext: ApplePayExperienceContext? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: String?): FinalStage

        fun name(name: String?): FinalStage

        fun emailAddress(emailAddress: String?): FinalStage

        fun phoneNumber(phoneNumber: PhoneNumberOrders?): FinalStage

        fun decryptedToken(decryptedToken: ApplePayDecryptedTokenData?): FinalStage

        fun storedCredential(storedCredential: CardStoredCredential?): FinalStage

        fun vaultId(vaultId: String?): FinalStage

        fun attributes(attributes: ApplePayAttributes?): FinalStage

        fun experienceContext(experienceContext: ApplePayExperienceContext?): FinalStage

        fun build(): ApplePayRequest
    }

    private class Builder : FinalStage {
        private var id: String? = null
        private var name: String? = null
        private var emailAddress: String? = null
        private var phoneNumber: PhoneNumberOrders? = null
        private var decryptedToken: ApplePayDecryptedTokenData? = null
        private var storedCredential: CardStoredCredential? = null
        private var vaultId: String? = null
        private var attributes: ApplePayAttributes? = null
        private var experienceContext: ApplePayExperienceContext? = null

        constructor()

        constructor(from: ApplePayRequest) {
            id = from.id
            name = from.name
            emailAddress = from.emailAddress
            phoneNumber = from.phoneNumber
            decryptedToken = from.decryptedToken
            storedCredential = from.storedCredential
            vaultId = from.vaultId
            attributes = from.attributes
            experienceContext = from.experienceContext
        }

        override fun id(id: String?): Builder = apply { this.id = id }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun emailAddress(emailAddress: String?): Builder = apply {
            this.emailAddress = emailAddress
        }

        override fun phoneNumber(phoneNumber: PhoneNumberOrders?): Builder = apply {
            this.phoneNumber = phoneNumber
        }

        override fun decryptedToken(decryptedToken: ApplePayDecryptedTokenData?): Builder = apply {
            this.decryptedToken = decryptedToken
        }

        override fun storedCredential(storedCredential: CardStoredCredential?): Builder = apply {
            this.storedCredential = storedCredential
        }

        override fun vaultId(vaultId: String?): Builder = apply { this.vaultId = vaultId }

        override fun attributes(attributes: ApplePayAttributes?): Builder = apply {
            this.attributes = attributes
        }

        override fun experienceContext(experienceContext: ApplePayExperienceContext?): Builder =
            apply {
                this.experienceContext = experienceContext
            }

        override fun build(): ApplePayRequest =
            ApplePayRequest(
                id = id,
                name = name,
                emailAddress = emailAddress,
                phoneNumber = phoneNumber,
                decryptedToken = decryptedToken,
                storedCredential = storedCredential,
                vaultId = vaultId,
                attributes = attributes,
                experienceContext = experienceContext,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ApplePayRequest &&
                id == other.id &&
                name == other.name &&
                emailAddress == other.emailAddress &&
                phoneNumber == other.phoneNumber &&
                decryptedToken == other.decryptedToken &&
                storedCredential == other.storedCredential &&
                vaultId == other.vaultId &&
                attributes == other.attributes &&
                experienceContext == other.experienceContext)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            name,
            emailAddress,
            phoneNumber,
            decryptedToken,
            storedCredential,
            vaultId,
            attributes,
            experienceContext,
        )

    override fun toString(): String =
        "ApplePayRequest{id=$id, name=$name, emailAddress=$emailAddress, phoneNumber=$phoneNumber, decryptedToken=$decryptedToken, storedCredential=$storedCredential, vaultId=$vaultId, attributes=$attributes, experienceContext=$experienceContext}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ApplePayRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
