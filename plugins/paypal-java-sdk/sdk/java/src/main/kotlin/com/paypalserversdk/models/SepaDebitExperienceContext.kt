package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.net.URI
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Customizes the payer experience during the approval process for the SEPA Debit payment. */
@Serializable(with = SepaDebitExperienceContext.Serializer::class)
@KeepGeneratedSerializer
class SepaDebitExperienceContext
private constructor(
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
    /** Describes the URL. */
    @SerialName("return_url") @get:JvmName("returnUrl") val returnUrl: @Contextual URI,
    /** Describes the URL. */
    @SerialName("cancel_url") @get:JvmName("cancelUrl") val cancelUrl: @Contextual URI,
) : JsonSerializable {

    interface ReturnUrlStage {
        fun returnUrl(returnUrl: URI): CancelUrlStage
    }

    interface CancelUrlStage {
        fun cancelUrl(cancelUrl: URI): FinalStage
    }

    interface FinalStage {
        fun locale(locale: String?): FinalStage

        fun returnUrl(returnUrl: URI): FinalStage

        fun cancelUrl(cancelUrl: URI): FinalStage

        fun build(): SepaDebitExperienceContext
    }

    private class Builder : ReturnUrlStage, CancelUrlStage, FinalStage {
        private var locale: String? = null
        private var returnUrl: URI? = null
        private var cancelUrl: URI? = null

        constructor()

        constructor(from: SepaDebitExperienceContext) {
            locale = from.locale
            returnUrl = from.returnUrl
            cancelUrl = from.cancelUrl
        }

        override fun locale(locale: String?): Builder = apply { this.locale = locale }

        override fun returnUrl(returnUrl: URI): Builder = apply { this.returnUrl = returnUrl }

        override fun cancelUrl(cancelUrl: URI): Builder = apply { this.cancelUrl = cancelUrl }

        override fun build(): SepaDebitExperienceContext =
            SepaDebitExperienceContext(
                locale = locale,
                returnUrl = checkNotNull(returnUrl) { "returnUrl is required" },
                cancelUrl = checkNotNull(cancelUrl) { "cancelUrl is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SepaDebitExperienceContext &&
                locale == other.locale &&
                returnUrl == other.returnUrl &&
                cancelUrl == other.cancelUrl)

    override fun hashCode(): Int = Objects.hash(locale, returnUrl, cancelUrl)

    override fun toString(): String =
        "SepaDebitExperienceContext{locale=$locale, returnUrl=$returnUrl, cancelUrl=$cancelUrl}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SepaDebitExperienceContext>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): ReturnUrlStage = Builder()
    }
}
