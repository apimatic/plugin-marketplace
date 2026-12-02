package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.CheckoutPaymentIntent
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The order request details. */
@Serializable(with = OrderRequest.Serializer::class)
@KeepGeneratedSerializer
class OrderRequest
private constructor(
    /**
     * The intent to either capture payment immediately or authorize a payment for an order after
     * order creation.
     */
    @SerialName("intent") @get:JvmName("intent") val intent: CheckoutPaymentIntent,
    /**
     * DEPRECATED. The customer is also known as the payer. The Payer object was intended to only be
     * used with the `payment_source.paypal` object. In order to make this design more clear, the
     * details in the `payer` object are now available under `payment_source.paypal`. Please use
     * `payment_source.paypal`.
     */
    @SerialName("payer") @get:JvmName("payer") val payer: Payer? = null,
    /**
     * An array of purchase units. Each purchase unit establishes a contract between a payer and the
     * payee. Each purchase unit represents either a full or partial order that the payer intends to
     * purchase from the payee.
     */
    @SerialName("purchase_units")
    @get:JvmName("purchaseUnits")
    val purchaseUnits: List<PurchaseUnitRequest>,
    /** The payment source definition. */
    @SerialName("payment_source")
    @get:JvmName("paymentSource")
    val paymentSource: PaymentSource? = null,
    /**
     * Customizes the payer experience during the approval process for the payment with PayPal.
     * Note: Partners and Marketplaces might configure brand_name and shipping_preference during
     * partner account setup, which overrides the request values.
     */
    @SerialName("application_context")
    @get:JvmName("applicationContext")
    val applicationContext: OrderApplicationContext? = null,
) : JsonSerializable {

    interface IntentStage {
        fun intent(intent: CheckoutPaymentIntent): PurchaseUnitsStage
    }

    interface PurchaseUnitsStage {
        fun purchaseUnits(purchaseUnits: List<PurchaseUnitRequest>): FinalStage
    }

    interface FinalStage {
        fun intent(intent: CheckoutPaymentIntent): FinalStage

        fun payer(payer: Payer?): FinalStage

        fun purchaseUnits(purchaseUnits: List<PurchaseUnitRequest>): FinalStage

        fun paymentSource(paymentSource: PaymentSource?): FinalStage

        fun applicationContext(applicationContext: OrderApplicationContext?): FinalStage

        fun build(): OrderRequest
    }

    private class Builder : IntentStage, PurchaseUnitsStage, FinalStage {
        private var intent: CheckoutPaymentIntent? = null
        private var payer: Payer? = null
        private var purchaseUnits: List<PurchaseUnitRequest>? = null
        private var paymentSource: PaymentSource? = null
        private var applicationContext: OrderApplicationContext? = null

        constructor()

        constructor(from: OrderRequest) {
            intent = from.intent
            payer = from.payer
            purchaseUnits = from.purchaseUnits
            paymentSource = from.paymentSource
            applicationContext = from.applicationContext
        }

        override fun intent(intent: CheckoutPaymentIntent): Builder = apply { this.intent = intent }

        override fun payer(payer: Payer?): Builder = apply { this.payer = payer }

        override fun purchaseUnits(purchaseUnits: List<PurchaseUnitRequest>): Builder = apply {
            this.purchaseUnits = purchaseUnits
        }

        override fun paymentSource(paymentSource: PaymentSource?): Builder = apply {
            this.paymentSource = paymentSource
        }

        override fun applicationContext(applicationContext: OrderApplicationContext?): Builder =
            apply {
                this.applicationContext = applicationContext
            }

        override fun build(): OrderRequest =
            OrderRequest(
                intent = checkNotNull(intent) { "intent is required" },
                payer = payer,
                purchaseUnits =
                    Collections.unmodifiableList(
                        ArrayList(checkNotNull(purchaseUnits) { "purchaseUnits is required" })
                    ),
                paymentSource = paymentSource,
                applicationContext = applicationContext,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is OrderRequest &&
                intent == other.intent &&
                payer == other.payer &&
                purchaseUnits == other.purchaseUnits &&
                paymentSource == other.paymentSource &&
                applicationContext == other.applicationContext)

    override fun hashCode(): Int =
        Objects.hash(intent, payer, purchaseUnits, paymentSource, applicationContext)

    override fun toString(): String =
        "OrderRequest{intent=$intent, payer=$payer, purchaseUnits=$purchaseUnits, paymentSource=$paymentSource, applicationContext=$applicationContext}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<OrderRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IntentStage = Builder()
    }
}
