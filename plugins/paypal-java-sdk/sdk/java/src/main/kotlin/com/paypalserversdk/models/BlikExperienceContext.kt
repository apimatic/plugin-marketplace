package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.ExperienceContextShippingPreference
import java.net.URI
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Customizes the payer experience during the approval process for the BLIK payment. */
@Serializable(with = BlikExperienceContext.Serializer::class)
@KeepGeneratedSerializer
class BlikExperienceContext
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
    /** The location from which the shipping address is derived. */
    @SerialName("shipping_preference")
    @EncodeDefault
    @get:JvmName("shippingPreference")
    val shippingPreference: ExperienceContextShippingPreference =
        ExperienceContextShippingPreference.GET_FROM_FILE,
    /** Describes the URL. */
    @SerialName("return_url") @get:JvmName("returnUrl") val returnUrl: @Contextual URI? = null,
    /** Describes the URL. */
    @SerialName("cancel_url") @get:JvmName("cancelUrl") val cancelUrl: @Contextual URI? = null,
    /**
     * An Internet Protocol address (IP address). This address assigns a numerical label to each
     * device that is connected to a computer network through the Internet Protocol. Supports IPv4
     * and IPv6 addresses.
     */
    @SerialName("consumer_ip") @get:JvmName("consumerIp") val consumerIp: String? = null,
    /**
     * The payer's User Agent. For example, Mozilla/5.0 (Macintosh; Intel Mac OS X x.y; rv:42.0).
     */
    @SerialName("consumer_user_agent")
    @get:JvmName("consumerUserAgent")
    val consumerUserAgent: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun brandName(brandName: String?): FinalStage

        fun locale(locale: String?): FinalStage

        fun shippingPreference(shippingPreference: ExperienceContextShippingPreference): FinalStage

        fun returnUrl(returnUrl: URI?): FinalStage

        fun cancelUrl(cancelUrl: URI?): FinalStage

        fun consumerIp(consumerIp: String?): FinalStage

        fun consumerUserAgent(consumerUserAgent: String?): FinalStage

        fun build(): BlikExperienceContext
    }

    private class Builder : FinalStage {
        private var brandName: String? = null
        private var locale: String? = null
        private var shippingPreference: ExperienceContextShippingPreference =
            ExperienceContextShippingPreference.GET_FROM_FILE
        private var returnUrl: URI? = null
        private var cancelUrl: URI? = null
        private var consumerIp: String? = null
        private var consumerUserAgent: String? = null

        constructor()

        constructor(from: BlikExperienceContext) {
            brandName = from.brandName
            locale = from.locale
            shippingPreference = from.shippingPreference
            returnUrl = from.returnUrl
            cancelUrl = from.cancelUrl
            consumerIp = from.consumerIp
            consumerUserAgent = from.consumerUserAgent
        }

        override fun brandName(brandName: String?): Builder = apply { this.brandName = brandName }

        override fun locale(locale: String?): Builder = apply { this.locale = locale }

        override fun shippingPreference(
            shippingPreference: ExperienceContextShippingPreference
        ): Builder = apply { this.shippingPreference = shippingPreference }

        override fun returnUrl(returnUrl: URI?): Builder = apply { this.returnUrl = returnUrl }

        override fun cancelUrl(cancelUrl: URI?): Builder = apply { this.cancelUrl = cancelUrl }

        override fun consumerIp(consumerIp: String?): Builder = apply {
            this.consumerIp = consumerIp
        }

        override fun consumerUserAgent(consumerUserAgent: String?): Builder = apply {
            this.consumerUserAgent = consumerUserAgent
        }

        override fun build(): BlikExperienceContext =
            BlikExperienceContext(
                brandName = brandName,
                locale = locale,
                shippingPreference = shippingPreference,
                returnUrl = returnUrl,
                cancelUrl = cancelUrl,
                consumerIp = consumerIp,
                consumerUserAgent = consumerUserAgent,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BlikExperienceContext &&
                brandName == other.brandName &&
                locale == other.locale &&
                shippingPreference == other.shippingPreference &&
                returnUrl == other.returnUrl &&
                cancelUrl == other.cancelUrl &&
                consumerIp == other.consumerIp &&
                consumerUserAgent == other.consumerUserAgent)

    override fun hashCode(): Int =
        Objects.hash(
            brandName,
            locale,
            shippingPreference,
            returnUrl,
            cancelUrl,
            consumerIp,
            consumerUserAgent,
        )

    override fun toString(): String =
        "BlikExperienceContext{brandName=$brandName, locale=$locale, shippingPreference=$shippingPreference, returnUrl=$returnUrl, cancelUrl=$cancelUrl, consumerIp=$consumerIp, consumerUserAgent=$consumerUserAgent}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<BlikExperienceContext>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
