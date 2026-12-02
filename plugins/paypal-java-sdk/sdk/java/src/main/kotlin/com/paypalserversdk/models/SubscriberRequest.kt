package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The subscriber request information . */
@Serializable(with = SubscriberRequest.Serializer::class)
@KeepGeneratedSerializer
class SubscriberRequest
private constructor(
    /** The name of the party. */
    @SerialName("name") @get:JvmName("name") val name: Name? = null,
    /** The phone information. */
    @SerialName("phone") @get:JvmName("phone") val phone: PhoneWithType? = null,
    /** The shipping details. */
    @SerialName("shipping_address")
    @get:JvmName("shippingAddress")
    val shippingAddress: ShippingDetails? = null,
    /**
     * The payment source definition. To be eligible to create subscription using debit or credit
     * card, you will need to sign up here (https://www.paypal.com/bizsignup/entry/product/ppcp).
     * Please note, its available only for non-3DS cards and for merchants in US and AU regions.
     */
    @SerialName("payment_source")
    @get:JvmName("paymentSource")
    val paymentSource: SubscriptionPaymentSource? = null,
) : JsonSerializable {

    interface FinalStage {
        fun name(name: Name?): FinalStage

        fun phone(phone: PhoneWithType?): FinalStage

        fun shippingAddress(shippingAddress: ShippingDetails?): FinalStage

        fun paymentSource(paymentSource: SubscriptionPaymentSource?): FinalStage

        fun build(): SubscriberRequest
    }

    private class Builder : FinalStage {
        private var name: Name? = null
        private var phone: PhoneWithType? = null
        private var shippingAddress: ShippingDetails? = null
        private var paymentSource: SubscriptionPaymentSource? = null

        constructor()

        constructor(from: SubscriberRequest) {
            name = from.name
            phone = from.phone
            shippingAddress = from.shippingAddress
            paymentSource = from.paymentSource
        }

        override fun name(name: Name?): Builder = apply { this.name = name }

        override fun phone(phone: PhoneWithType?): Builder = apply { this.phone = phone }

        override fun shippingAddress(shippingAddress: ShippingDetails?): Builder = apply {
            this.shippingAddress = shippingAddress
        }

        override fun paymentSource(paymentSource: SubscriptionPaymentSource?): Builder = apply {
            this.paymentSource = paymentSource
        }

        override fun build(): SubscriberRequest =
            SubscriberRequest(
                name = name,
                phone = phone,
                shippingAddress = shippingAddress,
                paymentSource = paymentSource,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SubscriberRequest &&
                name == other.name &&
                phone == other.phone &&
                shippingAddress == other.shippingAddress &&
                paymentSource == other.paymentSource)

    override fun hashCode(): Int = Objects.hash(name, phone, shippingAddress, paymentSource)

    override fun toString(): String =
        "SubscriberRequest{name=$name, phone=$phone, shippingAddress=$shippingAddress, paymentSource=$paymentSource}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SubscriberRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
