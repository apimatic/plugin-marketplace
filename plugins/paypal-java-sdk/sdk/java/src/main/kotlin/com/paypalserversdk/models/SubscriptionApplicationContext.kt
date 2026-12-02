package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.ApplicationContextShippingPreference
import com.paypalserversdk.models.enums.ApplicationContextUserAction
import java.net.URI
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * The application context, which customizes the payer experience during the subscription approval
 * process with PayPal.
 */
@Serializable(with = SubscriptionApplicationContext.Serializer::class)
@KeepGeneratedSerializer
class SubscriptionApplicationContext
private constructor(
    /** The label that overrides the business name in the PayPal account on the PayPal site. */
    @SerialName("brand_name") @get:JvmName("brandName") val brandName: String? = null,
    /**
     * The BCP 47-formatted locale of pages that the PayPal payment experience shows. PayPal
     * supports a five-character code. For example, `da-DK`, `he-IL`, `id-ID`, `ja-JP`, `no-NO`,
     * `pt-BR`, `ru-RU`, `sv-SE`, `th-TH`, `zh-CN`, `zh-HK`, or `zh-TW`.
     */
    @SerialName("locale") @get:JvmName("locale") val locale: String? = null,
    /** The location from which the shipping address is derived. */
    @SerialName("shipping_preference")
    @EncodeDefault
    @get:JvmName("shippingPreference")
    val shippingPreference: ApplicationContextShippingPreference =
        ApplicationContextShippingPreference.GET_FROM_FILE,
    /**
     * Configures the label name to `Continue` or `Subscribe Now` for subscription consent
     * experience.
     */
    @SerialName("user_action")
    @EncodeDefault
    @get:JvmName("userAction")
    val userAction: ApplicationContextUserAction = ApplicationContextUserAction.SUBSCRIBE_NOW,
    /** The customer and merchant payment preferences. */
    @SerialName("payment_method")
    @get:JvmName("paymentMethod")
    val paymentMethod: PaymentMethod? = null,
    /** The URL where the customer is redirected after the customer approves the payment. */
    @SerialName("return_url") @get:JvmName("returnUrl") val returnUrl: @Contextual URI,
    /** The URL where the customer is redirected after the customer cancels the payment. */
    @SerialName("cancel_url") @get:JvmName("cancelUrl") val cancelUrl: @Contextual URI,
) : JsonSerializable {

    interface ReturnUrlStage {
        fun returnUrl(returnUrl: URI): CancelUrlStage
    }

    interface CancelUrlStage {
        fun cancelUrl(cancelUrl: URI): FinalStage
    }

    interface FinalStage {
        fun brandName(brandName: String?): FinalStage

        fun locale(locale: String?): FinalStage

        fun shippingPreference(shippingPreference: ApplicationContextShippingPreference): FinalStage

        fun userAction(userAction: ApplicationContextUserAction): FinalStage

        fun paymentMethod(paymentMethod: PaymentMethod?): FinalStage

        fun returnUrl(returnUrl: URI): FinalStage

        fun cancelUrl(cancelUrl: URI): FinalStage

        fun build(): SubscriptionApplicationContext
    }

    private class Builder : ReturnUrlStage, CancelUrlStage, FinalStage {
        private var brandName: String? = null
        private var locale: String? = null
        private var shippingPreference: ApplicationContextShippingPreference =
            ApplicationContextShippingPreference.GET_FROM_FILE
        private var userAction: ApplicationContextUserAction =
            ApplicationContextUserAction.SUBSCRIBE_NOW
        private var paymentMethod: PaymentMethod? = null
        private var returnUrl: URI? = null
        private var cancelUrl: URI? = null

        constructor()

        constructor(from: SubscriptionApplicationContext) {
            brandName = from.brandName
            locale = from.locale
            shippingPreference = from.shippingPreference
            userAction = from.userAction
            paymentMethod = from.paymentMethod
            returnUrl = from.returnUrl
            cancelUrl = from.cancelUrl
        }

        override fun brandName(brandName: String?): Builder = apply { this.brandName = brandName }

        override fun locale(locale: String?): Builder = apply { this.locale = locale }

        override fun shippingPreference(
            shippingPreference: ApplicationContextShippingPreference
        ): Builder = apply { this.shippingPreference = shippingPreference }

        override fun userAction(userAction: ApplicationContextUserAction): Builder = apply {
            this.userAction = userAction
        }

        override fun paymentMethod(paymentMethod: PaymentMethod?): Builder = apply {
            this.paymentMethod = paymentMethod
        }

        override fun returnUrl(returnUrl: URI): Builder = apply { this.returnUrl = returnUrl }

        override fun cancelUrl(cancelUrl: URI): Builder = apply { this.cancelUrl = cancelUrl }

        override fun build(): SubscriptionApplicationContext =
            SubscriptionApplicationContext(
                brandName = brandName,
                locale = locale,
                shippingPreference = shippingPreference,
                userAction = userAction,
                paymentMethod = paymentMethod,
                returnUrl = checkNotNull(returnUrl) { "returnUrl is required" },
                cancelUrl = checkNotNull(cancelUrl) { "cancelUrl is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SubscriptionApplicationContext &&
                brandName == other.brandName &&
                locale == other.locale &&
                shippingPreference == other.shippingPreference &&
                userAction == other.userAction &&
                paymentMethod == other.paymentMethod &&
                returnUrl == other.returnUrl &&
                cancelUrl == other.cancelUrl)

    override fun hashCode(): Int =
        Objects.hash(
            brandName,
            locale,
            shippingPreference,
            userAction,
            paymentMethod,
            returnUrl,
            cancelUrl,
        )

    override fun toString(): String =
        "SubscriptionApplicationContext{brandName=$brandName, locale=$locale, shippingPreference=$shippingPreference, userAction=$userAction, paymentMethod=$paymentMethod, returnUrl=$returnUrl, cancelUrl=$cancelUrl}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SubscriptionApplicationContext>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): ReturnUrlStage = Builder()
    }
}
