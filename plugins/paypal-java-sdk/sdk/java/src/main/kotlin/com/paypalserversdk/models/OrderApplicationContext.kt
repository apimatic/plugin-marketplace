package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.OrderApplicationContextLandingPage
import com.paypalserversdk.models.enums.OrderApplicationContextShippingPreference
import com.paypalserversdk.models.enums.OrderApplicationContextUserAction
import java.net.URI
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Customizes the payer experience during the approval process for the payment with PayPal. Note:
 * Partners and Marketplaces might configure brand_name and shipping_preference during partner
 * account setup, which overrides the request values.
 */
@Serializable(with = OrderApplicationContext.Serializer::class)
@KeepGeneratedSerializer
class OrderApplicationContext
private constructor(
    /**
     * DEPRECATED. The label that overrides the business name in the PayPal account on the PayPal
     * site. The fields in `application_context` are now available in the `experience_context`
     * object under the `payment_source` which supports them (eg.
     * `payment_source.paypal.experience_context.brand_name`). Please specify this field in the
     * `experience_context` object instead of the `application_context` object.
     */
    @SerialName("brand_name") @get:JvmName("brandName") val brandName: String? = null,
    /**
     * DEPRECATED. The BCP 47-formatted locale of pages that the PayPal payment experience shows.
     * PayPal supports a five-character code. For example, `da-DK`, `he-IL`, `id-ID`, `ja-JP`,
     * `no-NO`, `pt-BR`, `ru-RU`, `sv-SE`, `th-TH`, `zh-CN`, `zh-HK`, or `zh-TW`. The fields in
     * `application_context` are now available in the `experience_context` object under the
     * `payment_source` which supports them (eg. `payment_source.paypal.experience_context.locale`).
     * Please specify this field in the `experience_context` object instead of the
     * `application_context` object.
     */
    @SerialName("locale") @get:JvmName("locale") val locale: String? = null,
    /**
     * DEPRECATED. DEPRECATED. The type of landing page to show on the PayPal site for customer
     * checkout. The fields in `application_context` are now available in the `experience_context`
     * object under the `payment_source` which supports them (eg.
     * `payment_source.paypal.experience_context.landing_page`). Please specify this field in the
     * `experience_context` object instead of the `application_context` object.
     */
    @SerialName("landing_page")
    @EncodeDefault
    @get:JvmName("landingPage")
    val landingPage: OrderApplicationContextLandingPage =
        OrderApplicationContextLandingPage.NO_PREFERENCE,
    /**
     * DEPRECATED. DEPRECATED. The shipping preference: Displays the shipping address to the
     * customer. Enables the customer to choose an address on the PayPal site. Restricts the
     * customer from changing the address during the payment-approval process. . The fields in
     * `application_context` are now available in the `experience_context` object under the
     * `payment_source` which supports them (eg.
     * `payment_source.paypal.experience_context.shipping_preference`). Please specify this field in
     * the `experience_context` object instead of the `application_context` object.
     */
    @SerialName("shipping_preference")
    @EncodeDefault
    @get:JvmName("shippingPreference")
    val shippingPreference: OrderApplicationContextShippingPreference =
        OrderApplicationContextShippingPreference.GET_FROM_FILE,
    /**
     * DEPRECATED. Configures a Continue or Pay Now checkout flow. The fields in
     * `application_context` are now available in the `experience_context` object under the
     * `payment_source` which supports them (eg.
     * `payment_source.paypal.experience_context.user_action`). Please specify this field in the
     * `experience_context` object instead of the `application_context` object.
     */
    @SerialName("user_action")
    @EncodeDefault
    @get:JvmName("userAction")
    val userAction: OrderApplicationContextUserAction = OrderApplicationContextUserAction.CONTINUE,
    /**
     * DEPRECATED. The customer and merchant payment preferences. The fields in
     * `application_context` are now available in the `experience_context` object under the
     * `payment_source` which supports them (eg.
     * `payment_source.paypal.experience_context.payment_method_selected`). Please specify this
     * field in the `experience_context` object instead of the `application_context` object..
     */
    @SerialName("payment_method")
    @get:JvmName("paymentMethod")
    val paymentMethod: PaymentMethodPreference? = null,
    /**
     * DEPRECATED. The URL where the customer is redirected after the customer approves the payment.
     * The fields in `application_context` are now available in the `experience_context` object
     * under the `payment_source` which supports them (eg.
     * `payment_source.paypal.experience_context.return_url`). Please specify this field in the
     * `experience_context` object instead of the `application_context` object.
     */
    @SerialName("return_url") @get:JvmName("returnUrl") val returnUrl: @Contextual URI? = null,
    /**
     * DEPRECATED. The URL where the customer is redirected after the customer cancels the payment.
     * The fields in `application_context` are now available in the `experience_context` object
     * under the `payment_source` which supports them (eg.
     * `payment_source.paypal.experience_context.cancel_url`). Please specify this field in the
     * `experience_context` object instead of the `application_context` object.
     */
    @SerialName("cancel_url") @get:JvmName("cancelUrl") val cancelUrl: @Contextual URI? = null,
    /**
     * DEPRECATED. Provides additional details to process a payment using a `payment_source` that
     * has been stored or is intended to be stored (also referred to as stored_credential or
     * card-on-file). Parameter compatibility: `payment_type=ONE_TIME` is compatible only with
     * `payment_initiator=CUSTOMER`. `usage=FIRST` is compatible only with
     * `payment_initiator=CUSTOMER`. `previous_transaction_reference` or
     * `previous_network_transaction_reference` is compatible only with
     * `payment_initiator=MERCHANT`. Only one of the parameters - `previous_transaction_reference`
     * and `previous_network_transaction_reference` - can be present in the request. . The fields in
     * `stored_payment_source` are now available in the `stored_credential` object under the
     * `payment_source` which supports them (eg.
     * `payment_source.card.stored_credential.payment_initiator`). Please specify this field in the
     * `payment_source` object instead of the `application_context` object.
     */
    @SerialName("stored_payment_source")
    @get:JvmName("storedPaymentSource")
    val storedPaymentSource: StoredPaymentSource? = null,
) : JsonSerializable {

    interface FinalStage {
        fun brandName(brandName: String?): FinalStage

        fun locale(locale: String?): FinalStage

        fun landingPage(landingPage: OrderApplicationContextLandingPage): FinalStage

        fun shippingPreference(
            shippingPreference: OrderApplicationContextShippingPreference
        ): FinalStage

        fun userAction(userAction: OrderApplicationContextUserAction): FinalStage

        fun paymentMethod(paymentMethod: PaymentMethodPreference?): FinalStage

        fun returnUrl(returnUrl: URI?): FinalStage

        fun cancelUrl(cancelUrl: URI?): FinalStage

        fun storedPaymentSource(storedPaymentSource: StoredPaymentSource?): FinalStage

        fun build(): OrderApplicationContext
    }

    private class Builder : FinalStage {
        private var brandName: String? = null
        private var locale: String? = null
        private var landingPage: OrderApplicationContextLandingPage =
            OrderApplicationContextLandingPage.NO_PREFERENCE
        private var shippingPreference: OrderApplicationContextShippingPreference =
            OrderApplicationContextShippingPreference.GET_FROM_FILE
        private var userAction: OrderApplicationContextUserAction =
            OrderApplicationContextUserAction.CONTINUE
        private var paymentMethod: PaymentMethodPreference? = null
        private var returnUrl: URI? = null
        private var cancelUrl: URI? = null
        private var storedPaymentSource: StoredPaymentSource? = null

        constructor()

        constructor(from: OrderApplicationContext) {
            brandName = from.brandName
            locale = from.locale
            landingPage = from.landingPage
            shippingPreference = from.shippingPreference
            userAction = from.userAction
            paymentMethod = from.paymentMethod
            returnUrl = from.returnUrl
            cancelUrl = from.cancelUrl
            storedPaymentSource = from.storedPaymentSource
        }

        override fun brandName(brandName: String?): Builder = apply { this.brandName = brandName }

        override fun locale(locale: String?): Builder = apply { this.locale = locale }

        override fun landingPage(landingPage: OrderApplicationContextLandingPage): Builder = apply {
            this.landingPage = landingPage
        }

        override fun shippingPreference(
            shippingPreference: OrderApplicationContextShippingPreference
        ): Builder = apply { this.shippingPreference = shippingPreference }

        override fun userAction(userAction: OrderApplicationContextUserAction): Builder = apply {
            this.userAction = userAction
        }

        override fun paymentMethod(paymentMethod: PaymentMethodPreference?): Builder = apply {
            this.paymentMethod = paymentMethod
        }

        override fun returnUrl(returnUrl: URI?): Builder = apply { this.returnUrl = returnUrl }

        override fun cancelUrl(cancelUrl: URI?): Builder = apply { this.cancelUrl = cancelUrl }

        override fun storedPaymentSource(storedPaymentSource: StoredPaymentSource?): Builder =
            apply {
                this.storedPaymentSource = storedPaymentSource
            }

        override fun build(): OrderApplicationContext =
            OrderApplicationContext(
                brandName = brandName,
                locale = locale,
                landingPage = landingPage,
                shippingPreference = shippingPreference,
                userAction = userAction,
                paymentMethod = paymentMethod,
                returnUrl = returnUrl,
                cancelUrl = cancelUrl,
                storedPaymentSource = storedPaymentSource,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is OrderApplicationContext &&
                brandName == other.brandName &&
                locale == other.locale &&
                landingPage == other.landingPage &&
                shippingPreference == other.shippingPreference &&
                userAction == other.userAction &&
                paymentMethod == other.paymentMethod &&
                returnUrl == other.returnUrl &&
                cancelUrl == other.cancelUrl &&
                storedPaymentSource == other.storedPaymentSource)

    override fun hashCode(): Int =
        Objects.hash(
            brandName,
            locale,
            landingPage,
            shippingPreference,
            userAction,
            paymentMethod,
            returnUrl,
            cancelUrl,
            storedPaymentSource,
        )

    override fun toString(): String =
        "OrderApplicationContext{brandName=$brandName, locale=$locale, landingPage=$landingPage, shippingPreference=$shippingPreference, userAction=$userAction, paymentMethod=$paymentMethod, returnUrl=$returnUrl, cancelUrl=$cancelUrl, storedPaymentSource=$storedPaymentSource}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<OrderApplicationContext>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
