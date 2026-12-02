package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.PayPalExperienceLandingPage
import com.paypalserversdk.models.enums.PayPalExperienceUserAction
import com.paypalserversdk.models.enums.PayPalWalletContactPreference
import com.paypalserversdk.models.enums.PayPalWalletContextShippingPreference
import com.paypalserversdk.models.enums.PayeePaymentMethodPreference
import java.net.URI
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Customizes the payer experience during the approval process for payment with PayPal. Note:
 * Partners and Marketplaces might configure brand_name and shipping_preference during partner
 * account setup, which overrides the request values.
 */
@Serializable(with = PayPalWalletExperienceContext.Serializer::class)
@KeepGeneratedSerializer
class PayPalWalletExperienceContext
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
    val shippingPreference: PayPalWalletContextShippingPreference =
        PayPalWalletContextShippingPreference.GET_FROM_FILE,
    /**
     * The preference to display the contact information (buyer’s shipping email & phone number) on
     * PayPal's checkout for easy merchant-buyer communication.
     */
    @SerialName("contact_preference")
    @EncodeDefault
    @get:JvmName("contactPreference")
    val contactPreference: PayPalWalletContactPreference =
        PayPalWalletContactPreference.NO_CONTACT_INFO,
    /** Describes the URL. */
    @SerialName("return_url") @get:JvmName("returnUrl") val returnUrl: @Contextual URI? = null,
    /** Describes the URL. */
    @SerialName("cancel_url") @get:JvmName("cancelUrl") val cancelUrl: @Contextual URI? = null,
    /**
     * Merchant provided details of the native app or mobile web browser to facilitate buyer's app
     * switch to the PayPal consumer app.
     */
    @SerialName("app_switch_context")
    @get:JvmName("appSwitchContext")
    val appSwitchContext: AppSwitchContext? = null,
    /** The type of landing page to show on the PayPal site for customer checkout. */
    @SerialName("landing_page")
    @EncodeDefault
    @get:JvmName("landingPage")
    val landingPage: PayPalExperienceLandingPage = PayPalExperienceLandingPage.NO_PREFERENCE,
    /** Configures a Continue or Pay Now checkout flow. */
    @SerialName("user_action")
    @EncodeDefault
    @get:JvmName("userAction")
    val userAction: PayPalExperienceUserAction = PayPalExperienceUserAction.CONTINUE,
    /** The merchant-preferred payment methods. */
    @SerialName("payment_method_preference")
    @EncodeDefault
    @get:JvmName("paymentMethodPreference")
    val paymentMethodPreference: PayeePaymentMethodPreference =
        PayeePaymentMethodPreference.UNRESTRICTED,
    /** CallBack Configuration that the merchant can provide to PayPal/Venmo. */
    @SerialName("order_update_callback_config")
    @get:JvmName("orderUpdateCallbackConfig")
    val orderUpdateCallbackConfig: CallbackConfiguration? = null,
) : JsonSerializable {

    interface FinalStage {
        fun brandName(brandName: String?): FinalStage

        fun locale(locale: String?): FinalStage

        fun shippingPreference(
            shippingPreference: PayPalWalletContextShippingPreference
        ): FinalStage

        fun contactPreference(contactPreference: PayPalWalletContactPreference): FinalStage

        fun returnUrl(returnUrl: URI?): FinalStage

        fun cancelUrl(cancelUrl: URI?): FinalStage

        fun appSwitchContext(appSwitchContext: AppSwitchContext?): FinalStage

        fun landingPage(landingPage: PayPalExperienceLandingPage): FinalStage

        fun userAction(userAction: PayPalExperienceUserAction): FinalStage

        fun paymentMethodPreference(
            paymentMethodPreference: PayeePaymentMethodPreference
        ): FinalStage

        fun orderUpdateCallbackConfig(orderUpdateCallbackConfig: CallbackConfiguration?): FinalStage

        fun build(): PayPalWalletExperienceContext
    }

    private class Builder : FinalStage {
        private var brandName: String? = null
        private var locale: String? = null
        private var shippingPreference: PayPalWalletContextShippingPreference =
            PayPalWalletContextShippingPreference.GET_FROM_FILE
        private var contactPreference: PayPalWalletContactPreference =
            PayPalWalletContactPreference.NO_CONTACT_INFO
        private var returnUrl: URI? = null
        private var cancelUrl: URI? = null
        private var appSwitchContext: AppSwitchContext? = null
        private var landingPage: PayPalExperienceLandingPage =
            PayPalExperienceLandingPage.NO_PREFERENCE
        private var userAction: PayPalExperienceUserAction = PayPalExperienceUserAction.CONTINUE
        private var paymentMethodPreference: PayeePaymentMethodPreference =
            PayeePaymentMethodPreference.UNRESTRICTED
        private var orderUpdateCallbackConfig: CallbackConfiguration? = null

        constructor()

        constructor(from: PayPalWalletExperienceContext) {
            brandName = from.brandName
            locale = from.locale
            shippingPreference = from.shippingPreference
            contactPreference = from.contactPreference
            returnUrl = from.returnUrl
            cancelUrl = from.cancelUrl
            appSwitchContext = from.appSwitchContext
            landingPage = from.landingPage
            userAction = from.userAction
            paymentMethodPreference = from.paymentMethodPreference
            orderUpdateCallbackConfig = from.orderUpdateCallbackConfig
        }

        override fun brandName(brandName: String?): Builder = apply { this.brandName = brandName }

        override fun locale(locale: String?): Builder = apply { this.locale = locale }

        override fun shippingPreference(
            shippingPreference: PayPalWalletContextShippingPreference
        ): Builder = apply { this.shippingPreference = shippingPreference }

        override fun contactPreference(contactPreference: PayPalWalletContactPreference): Builder =
            apply {
                this.contactPreference = contactPreference
            }

        override fun returnUrl(returnUrl: URI?): Builder = apply { this.returnUrl = returnUrl }

        override fun cancelUrl(cancelUrl: URI?): Builder = apply { this.cancelUrl = cancelUrl }

        override fun appSwitchContext(appSwitchContext: AppSwitchContext?): Builder = apply {
            this.appSwitchContext = appSwitchContext
        }

        override fun landingPage(landingPage: PayPalExperienceLandingPage): Builder = apply {
            this.landingPage = landingPage
        }

        override fun userAction(userAction: PayPalExperienceUserAction): Builder = apply {
            this.userAction = userAction
        }

        override fun paymentMethodPreference(
            paymentMethodPreference: PayeePaymentMethodPreference
        ): Builder = apply { this.paymentMethodPreference = paymentMethodPreference }

        override fun orderUpdateCallbackConfig(
            orderUpdateCallbackConfig: CallbackConfiguration?
        ): Builder = apply { this.orderUpdateCallbackConfig = orderUpdateCallbackConfig }

        override fun build(): PayPalWalletExperienceContext =
            PayPalWalletExperienceContext(
                brandName = brandName,
                locale = locale,
                shippingPreference = shippingPreference,
                contactPreference = contactPreference,
                returnUrl = returnUrl,
                cancelUrl = cancelUrl,
                appSwitchContext = appSwitchContext,
                landingPage = landingPage,
                userAction = userAction,
                paymentMethodPreference = paymentMethodPreference,
                orderUpdateCallbackConfig = orderUpdateCallbackConfig,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PayPalWalletExperienceContext &&
                brandName == other.brandName &&
                locale == other.locale &&
                shippingPreference == other.shippingPreference &&
                contactPreference == other.contactPreference &&
                returnUrl == other.returnUrl &&
                cancelUrl == other.cancelUrl &&
                appSwitchContext == other.appSwitchContext &&
                landingPage == other.landingPage &&
                userAction == other.userAction &&
                paymentMethodPreference == other.paymentMethodPreference &&
                orderUpdateCallbackConfig == other.orderUpdateCallbackConfig)

    override fun hashCode(): Int =
        Objects.hash(
            brandName,
            locale,
            shippingPreference,
            contactPreference,
            returnUrl,
            cancelUrl,
            appSwitchContext,
            landingPage,
            userAction,
            paymentMethodPreference,
            orderUpdateCallbackConfig,
        )

    override fun toString(): String =
        "PayPalWalletExperienceContext{brandName=$brandName, locale=$locale, shippingPreference=$shippingPreference, contactPreference=$contactPreference, returnUrl=$returnUrl, cancelUrl=$cancelUrl, appSwitchContext=$appSwitchContext, landingPage=$landingPage, userAction=$userAction, paymentMethodPreference=$paymentMethodPreference, orderUpdateCallbackConfig=$orderUpdateCallbackConfig}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PayPalWalletExperienceContext>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
