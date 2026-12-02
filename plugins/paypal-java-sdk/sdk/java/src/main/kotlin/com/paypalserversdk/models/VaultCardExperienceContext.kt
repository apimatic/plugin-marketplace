package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.VaultInstructionAction
import com.paypalserversdk.models.enums.VaultUserAction
import java.net.URI
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** A resource representing an experience context of vault a card. */
@Serializable(with = VaultCardExperienceContext.Serializer::class)
@KeepGeneratedSerializer
class VaultCardExperienceContext
private constructor(
    /**
     * The label that overrides the business name in the PayPal account on the PayPal site. The
     * pattern is defined by an external party and supports Unicode.
     */
    @SerialName("brand_name") @get:JvmName("brandName") val brandName: String? = null,
    /**
     * The [language tag](https://tools.ietf.org/html/bcp47#section-2) for the language in which to
     * localize the error-related strings, such as messages, issues, and suggested actions. The tag
     * is made up of the
     * [ISO 639-2 language code](https://www.loc.gov/standards/iso639-2/php/code_list.php), the
     * optional [ISO-15924 script tag](https://www.unicode.org/iso15924/codelists.html), and the
     * [ISO-3166 alpha-2 country code](/api/rest/reference/country-codes/) or
     * [M49 region code](https://unstats.un.org/unsd/methodology/m49/).
     */
    @SerialName("locale") @get:JvmName("locale") val locale: String? = null,
    /**
     * The URL where the customer is redirected after customer approves leaves the flow. It is a
     * required field for contingency flows like PayPal wallet, 3DS.
     */
    @SerialName("return_url") @get:JvmName("returnUrl") val returnUrl: @Contextual URI? = null,
    /**
     * The URL where the customer is redirected after customer cancels or leaves the flow. It is a
     * required field for contingency flows like PayPal wallet, 3DS.
     */
    @SerialName("cancel_url") @get:JvmName("cancelUrl") val cancelUrl: @Contextual URI? = null,
    /**
     * DEPRECATED. Vault Instruction on action to be performed after a successful payer approval.
     */
    @SerialName("vault_instruction")
    @get:JvmName("vaultInstruction")
    val vaultInstruction: VaultInstructionAction? = null,
    /** User Action on action to be performed after a successful payer approval. */
    @SerialName("user_action")
    @EncodeDefault
    @get:JvmName("userAction")
    val userAction: VaultUserAction = VaultUserAction.CONTINUE,
) : JsonSerializable {

    interface FinalStage {
        fun brandName(brandName: String?): FinalStage

        fun locale(locale: String?): FinalStage

        fun returnUrl(returnUrl: URI?): FinalStage

        fun cancelUrl(cancelUrl: URI?): FinalStage

        fun vaultInstruction(vaultInstruction: VaultInstructionAction?): FinalStage

        fun userAction(userAction: VaultUserAction): FinalStage

        fun build(): VaultCardExperienceContext
    }

    private class Builder : FinalStage {
        private var brandName: String? = null
        private var locale: String? = null
        private var returnUrl: URI? = null
        private var cancelUrl: URI? = null
        private var vaultInstruction: VaultInstructionAction? = null
        private var userAction: VaultUserAction = VaultUserAction.CONTINUE

        constructor()

        constructor(from: VaultCardExperienceContext) {
            brandName = from.brandName
            locale = from.locale
            returnUrl = from.returnUrl
            cancelUrl = from.cancelUrl
            vaultInstruction = from.vaultInstruction
            userAction = from.userAction
        }

        override fun brandName(brandName: String?): Builder = apply { this.brandName = brandName }

        override fun locale(locale: String?): Builder = apply { this.locale = locale }

        override fun returnUrl(returnUrl: URI?): Builder = apply { this.returnUrl = returnUrl }

        override fun cancelUrl(cancelUrl: URI?): Builder = apply { this.cancelUrl = cancelUrl }

        override fun vaultInstruction(vaultInstruction: VaultInstructionAction?): Builder = apply {
            this.vaultInstruction = vaultInstruction
        }

        override fun userAction(userAction: VaultUserAction): Builder = apply {
            this.userAction = userAction
        }

        override fun build(): VaultCardExperienceContext =
            VaultCardExperienceContext(
                brandName = brandName,
                locale = locale,
                returnUrl = returnUrl,
                cancelUrl = cancelUrl,
                vaultInstruction = vaultInstruction,
                userAction = userAction,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is VaultCardExperienceContext &&
                brandName == other.brandName &&
                locale == other.locale &&
                returnUrl == other.returnUrl &&
                cancelUrl == other.cancelUrl &&
                vaultInstruction == other.vaultInstruction &&
                userAction == other.userAction)

    override fun hashCode(): Int =
        Objects.hash(brandName, locale, returnUrl, cancelUrl, vaultInstruction, userAction)

    override fun toString(): String =
        "VaultCardExperienceContext{brandName=$brandName, locale=$locale, returnUrl=$returnUrl, cancelUrl=$cancelUrl, vaultInstruction=$vaultInstruction, userAction=$userAction}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<VaultCardExperienceContext>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
