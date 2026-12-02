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

/** Customizes the payer confirmation experience. */
@Serializable(with = OrderConfirmApplicationContext.Serializer::class)
@KeepGeneratedSerializer
class OrderConfirmApplicationContext
private constructor(
    /** Label to present to your payer as part of the PayPal hosted web experience. */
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
    /** The URL where the customer is redirected after the customer approves the payment. */
    @SerialName("return_url") @get:JvmName("returnUrl") val returnUrl: @Contextual URI? = null,
    /** The URL where the customer is redirected after the customer cancels the payment. */
    @SerialName("cancel_url") @get:JvmName("cancelUrl") val cancelUrl: @Contextual URI? = null,
    /**
     * Provides additional details to process a payment using a `payment_source` that has been
     * stored or is intended to be stored (also referred to as stored_credential or card-on-file).
     * Parameter compatibility: `payment_type=ONE_TIME` is compatible only with
     * `payment_initiator=CUSTOMER`. `usage=FIRST` is compatible only with
     * `payment_initiator=CUSTOMER`. `previous_transaction_reference` or
     * `previous_network_transaction_reference` is compatible only with
     * `payment_initiator=MERCHANT`. Only one of the parameters - `previous_transaction_reference`
     * and `previous_network_transaction_reference` - can be present in the request.
     */
    @SerialName("stored_payment_source")
    @get:JvmName("storedPaymentSource")
    val storedPaymentSource: StoredPaymentSource? = null,
) : JsonSerializable {

    interface FinalStage {
        fun brandName(brandName: String?): FinalStage

        fun locale(locale: String?): FinalStage

        fun returnUrl(returnUrl: URI?): FinalStage

        fun cancelUrl(cancelUrl: URI?): FinalStage

        fun storedPaymentSource(storedPaymentSource: StoredPaymentSource?): FinalStage

        fun build(): OrderConfirmApplicationContext
    }

    private class Builder : FinalStage {
        private var brandName: String? = null
        private var locale: String? = null
        private var returnUrl: URI? = null
        private var cancelUrl: URI? = null
        private var storedPaymentSource: StoredPaymentSource? = null

        constructor()

        constructor(from: OrderConfirmApplicationContext) {
            brandName = from.brandName
            locale = from.locale
            returnUrl = from.returnUrl
            cancelUrl = from.cancelUrl
            storedPaymentSource = from.storedPaymentSource
        }

        override fun brandName(brandName: String?): Builder = apply { this.brandName = brandName }

        override fun locale(locale: String?): Builder = apply { this.locale = locale }

        override fun returnUrl(returnUrl: URI?): Builder = apply { this.returnUrl = returnUrl }

        override fun cancelUrl(cancelUrl: URI?): Builder = apply { this.cancelUrl = cancelUrl }

        override fun storedPaymentSource(storedPaymentSource: StoredPaymentSource?): Builder =
            apply {
                this.storedPaymentSource = storedPaymentSource
            }

        override fun build(): OrderConfirmApplicationContext =
            OrderConfirmApplicationContext(
                brandName = brandName,
                locale = locale,
                returnUrl = returnUrl,
                cancelUrl = cancelUrl,
                storedPaymentSource = storedPaymentSource,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is OrderConfirmApplicationContext &&
                brandName == other.brandName &&
                locale == other.locale &&
                returnUrl == other.returnUrl &&
                cancelUrl == other.cancelUrl &&
                storedPaymentSource == other.storedPaymentSource)

    override fun hashCode(): Int =
        Objects.hash(brandName, locale, returnUrl, cancelUrl, storedPaymentSource)

    override fun toString(): String =
        "OrderConfirmApplicationContext{brandName=$brandName, locale=$locale, returnUrl=$returnUrl, cancelUrl=$cancelUrl, storedPaymentSource=$storedPaymentSource}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<OrderConfirmApplicationContext>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
