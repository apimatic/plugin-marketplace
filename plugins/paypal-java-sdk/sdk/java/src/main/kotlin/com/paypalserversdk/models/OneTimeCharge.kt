package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The one-time charge info at the time of checkout. */
@Serializable(with = OneTimeCharge.Serializer::class)
@KeepGeneratedSerializer
class OneTimeCharge
private constructor(
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("setup_fee") @get:JvmName("setupFee") val setupFee: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("shipping_amount") @get:JvmName("shippingAmount") val shippingAmount: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("taxes") @get:JvmName("taxes") val taxes: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("product_price") @get:JvmName("productPrice") val productPrice: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("subtotal") @get:JvmName("subtotal") val subtotal: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("total_amount") @get:JvmName("totalAmount") val totalAmount: Money,
) : JsonSerializable {

    interface TotalAmountStage {
        fun totalAmount(totalAmount: Money): FinalStage
    }

    interface FinalStage {
        fun setupFee(setupFee: Money?): FinalStage

        fun shippingAmount(shippingAmount: Money?): FinalStage

        fun taxes(taxes: Money?): FinalStage

        fun productPrice(productPrice: Money?): FinalStage

        fun subtotal(subtotal: Money?): FinalStage

        fun totalAmount(totalAmount: Money): FinalStage

        fun build(): OneTimeCharge
    }

    private class Builder : TotalAmountStage, FinalStage {
        private var setupFee: Money? = null
        private var shippingAmount: Money? = null
        private var taxes: Money? = null
        private var productPrice: Money? = null
        private var subtotal: Money? = null
        private var totalAmount: Money? = null

        constructor()

        constructor(from: OneTimeCharge) {
            setupFee = from.setupFee
            shippingAmount = from.shippingAmount
            taxes = from.taxes
            productPrice = from.productPrice
            subtotal = from.subtotal
            totalAmount = from.totalAmount
        }

        override fun setupFee(setupFee: Money?): Builder = apply { this.setupFee = setupFee }

        override fun shippingAmount(shippingAmount: Money?): Builder = apply {
            this.shippingAmount = shippingAmount
        }

        override fun taxes(taxes: Money?): Builder = apply { this.taxes = taxes }

        override fun productPrice(productPrice: Money?): Builder = apply {
            this.productPrice = productPrice
        }

        override fun subtotal(subtotal: Money?): Builder = apply { this.subtotal = subtotal }

        override fun totalAmount(totalAmount: Money): Builder = apply {
            this.totalAmount = totalAmount
        }

        override fun build(): OneTimeCharge =
            OneTimeCharge(
                setupFee = setupFee,
                shippingAmount = shippingAmount,
                taxes = taxes,
                productPrice = productPrice,
                subtotal = subtotal,
                totalAmount = checkNotNull(totalAmount) { "totalAmount is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is OneTimeCharge &&
                setupFee == other.setupFee &&
                shippingAmount == other.shippingAmount &&
                taxes == other.taxes &&
                productPrice == other.productPrice &&
                subtotal == other.subtotal &&
                totalAmount == other.totalAmount)

    override fun hashCode(): Int =
        Objects.hash(setupFee, shippingAmount, taxes, productPrice, subtotal, totalAmount)

    override fun toString(): String =
        "OneTimeCharge{setupFee=$setupFee, shippingAmount=$shippingAmount, taxes=$taxes, productPrice=$productPrice, subtotal=$subtotal, totalAmount=$totalAmount}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<OneTimeCharge>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): TotalAmountStage = Builder()
    }
}
