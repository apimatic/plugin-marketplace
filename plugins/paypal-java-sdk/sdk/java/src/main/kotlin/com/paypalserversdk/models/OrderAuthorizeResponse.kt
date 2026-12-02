package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.CheckoutPaymentIntent
import com.paypalserversdk.models.enums.OrderStatus
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The order authorize response. */
@Serializable(with = OrderAuthorizeResponse.Serializer::class)
@KeepGeneratedSerializer
class OrderAuthorizeResponse
private constructor(
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("create_time") @get:JvmName("createTime") val createTime: String? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("update_time") @get:JvmName("updateTime") val updateTime: String? = null,
    /** The ID of the order. */
    @SerialName("id") @get:JvmName("id") val id: String? = null,
    /** The payment source used to fund the payment. */
    @SerialName("payment_source")
    @get:JvmName("paymentSource")
    val paymentSource: OrderAuthorizeResponsePaymentSource? = null,
    /**
     * The intent to either capture payment immediately or authorize a payment for an order after
     * order creation.
     */
    @SerialName("intent") @get:JvmName("intent") val intent: CheckoutPaymentIntent? = null,
    /**
     * The customer who approves and pays for the order. The customer is also known as the payer.
     */
    @SerialName("payer") @get:JvmName("payer") val payer: Payer? = null,
    /**
     * An array of purchase units. Each purchase unit establishes a contract between a customer and
     * merchant. Each purchase unit represents either a full or partial order that the customer
     * intends to purchase from the merchant.
     */
    @SerialName("purchase_units")
    @get:JvmName("purchaseUnits")
    val purchaseUnits: List<PurchaseUnit>? = null,
    /** The order status. */
    @SerialName("status") @get:JvmName("status") val status: OrderStatus? = null,
    /**
     * An array of request-related HATEOAS links. To complete payer approval, use the `approve` link
     * to redirect the payer. The API caller has 6 hours (default setting, this which can be changed
     * by your account manager to 24/48/72 hours to accommodate your use case) from the time the
     * order is created, to redirect your payer. Once redirected, the API caller has 6 hours for the
     * payer to approve the order and either authorize or capture the order. If you are not using
     * the PayPal JavaScript SDK to initiate PayPal Checkout (in context) ensure that you include
     * `application_context.return_url` is specified or you will get "We're sorry, Things don't
     * appear to be working at the moment" after the payer approves the payment.
     */
    @SerialName("links") @get:JvmName("links") val links: List<LinkDescription>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun createTime(createTime: String?): FinalStage

        fun updateTime(updateTime: String?): FinalStage

        fun id(id: String?): FinalStage

        fun paymentSource(paymentSource: OrderAuthorizeResponsePaymentSource?): FinalStage

        fun intent(intent: CheckoutPaymentIntent?): FinalStage

        fun payer(payer: Payer?): FinalStage

        fun purchaseUnits(purchaseUnits: List<PurchaseUnit>?): FinalStage

        fun status(status: OrderStatus?): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun build(): OrderAuthorizeResponse
    }

    private class Builder : FinalStage {
        private var createTime: String? = null
        private var updateTime: String? = null
        private var id: String? = null
        private var paymentSource: OrderAuthorizeResponsePaymentSource? = null
        private var intent: CheckoutPaymentIntent? = null
        private var payer: Payer? = null
        private var purchaseUnits: List<PurchaseUnit>? = null
        private var status: OrderStatus? = null
        private var links: List<LinkDescription>? = null

        constructor()

        constructor(from: OrderAuthorizeResponse) {
            createTime = from.createTime
            updateTime = from.updateTime
            id = from.id
            paymentSource = from.paymentSource
            intent = from.intent
            payer = from.payer
            purchaseUnits = from.purchaseUnits
            status = from.status
            links = from.links
        }

        override fun createTime(createTime: String?): Builder = apply {
            this.createTime = createTime
        }

        override fun updateTime(updateTime: String?): Builder = apply {
            this.updateTime = updateTime
        }

        override fun id(id: String?): Builder = apply { this.id = id }

        override fun paymentSource(paymentSource: OrderAuthorizeResponsePaymentSource?): Builder =
            apply {
                this.paymentSource = paymentSource
            }

        override fun intent(intent: CheckoutPaymentIntent?): Builder = apply {
            this.intent = intent
        }

        override fun payer(payer: Payer?): Builder = apply { this.payer = payer }

        override fun purchaseUnits(purchaseUnits: List<PurchaseUnit>?): Builder = apply {
            this.purchaseUnits = purchaseUnits
        }

        override fun status(status: OrderStatus?): Builder = apply { this.status = status }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

        override fun build(): OrderAuthorizeResponse =
            OrderAuthorizeResponse(
                createTime = createTime,
                updateTime = updateTime,
                id = id,
                paymentSource = paymentSource,
                intent = intent,
                payer = payer,
                purchaseUnits =
                    purchaseUnits?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                status = status,
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is OrderAuthorizeResponse &&
                createTime == other.createTime &&
                updateTime == other.updateTime &&
                id == other.id &&
                paymentSource == other.paymentSource &&
                intent == other.intent &&
                payer == other.payer &&
                purchaseUnits == other.purchaseUnits &&
                status == other.status &&
                links == other.links)

    override fun hashCode(): Int =
        Objects.hash(
            createTime,
            updateTime,
            id,
            paymentSource,
            intent,
            payer,
            purchaseUnits,
            status,
            links,
        )

    override fun toString(): String =
        "OrderAuthorizeResponse{createTime=$createTime, updateTime=$updateTime, id=$id, paymentSource=$paymentSource, intent=$intent, payer=$payer, purchaseUnits=$purchaseUnits, status=$status, links=$links}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<OrderAuthorizeResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
