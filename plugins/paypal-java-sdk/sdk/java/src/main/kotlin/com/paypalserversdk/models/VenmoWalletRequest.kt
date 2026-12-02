package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Information needed to pay using Venmo. */
@Serializable(with = VenmoWalletRequest.Serializer::class)
@KeepGeneratedSerializer
class VenmoWalletRequest
private constructor(
    /**
     * The PayPal-generated ID for the vaulted payment source. This ID should be stored on the
     * merchant's server so the saved payment source can be used for future transactions.
     */
    @SerialName("vault_id") @get:JvmName("vaultId") val vaultId: String? = null,
    /**
     * The internationalized email address. Note: Up to 64 characters are allowed before and 255
     * characters are allowed after the @ sign. However, the generally accepted maximum length for
     * an email address is 254 characters. The pattern verifies that an unquoted @ sign exists.
     */
    @SerialName("email_address") @get:JvmName("emailAddress") val emailAddress: String? = null,
    /**
     * Customizes the buyer experience during the approval process for payment with Venmo. Note:
     * Partners and Marketplaces might configure shipping_preference during partner account setup,
     * which overrides the request values.
     */
    @SerialName("experience_context")
    @get:JvmName("experienceContext")
    val experienceContext: VenmoWalletExperienceContext? = null,
    /** Additional attributes associated with the use of this Venmo Wallet. */
    @SerialName("attributes")
    @get:JvmName("attributes")
    val attributes: VenmoWalletAdditionalAttributes? = null,
) : JsonSerializable {

    interface FinalStage {
        fun vaultId(vaultId: String?): FinalStage

        fun emailAddress(emailAddress: String?): FinalStage

        fun experienceContext(experienceContext: VenmoWalletExperienceContext?): FinalStage

        fun attributes(attributes: VenmoWalletAdditionalAttributes?): FinalStage

        fun build(): VenmoWalletRequest
    }

    private class Builder : FinalStage {
        private var vaultId: String? = null
        private var emailAddress: String? = null
        private var experienceContext: VenmoWalletExperienceContext? = null
        private var attributes: VenmoWalletAdditionalAttributes? = null

        constructor()

        constructor(from: VenmoWalletRequest) {
            vaultId = from.vaultId
            emailAddress = from.emailAddress
            experienceContext = from.experienceContext
            attributes = from.attributes
        }

        override fun vaultId(vaultId: String?): Builder = apply { this.vaultId = vaultId }

        override fun emailAddress(emailAddress: String?): Builder = apply {
            this.emailAddress = emailAddress
        }

        override fun experienceContext(experienceContext: VenmoWalletExperienceContext?): Builder =
            apply {
                this.experienceContext = experienceContext
            }

        override fun attributes(attributes: VenmoWalletAdditionalAttributes?): Builder = apply {
            this.attributes = attributes
        }

        override fun build(): VenmoWalletRequest =
            VenmoWalletRequest(
                vaultId = vaultId,
                emailAddress = emailAddress,
                experienceContext = experienceContext,
                attributes = attributes,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is VenmoWalletRequest &&
                vaultId == other.vaultId &&
                emailAddress == other.emailAddress &&
                experienceContext == other.experienceContext &&
                attributes == other.attributes)

    override fun hashCode(): Int =
        Objects.hash(vaultId, emailAddress, experienceContext, attributes)

    override fun toString(): String =
        "VenmoWalletRequest{vaultId=$vaultId, emailAddress=$emailAddress, experienceContext=$experienceContext, attributes=$attributes}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<VenmoWalletRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
