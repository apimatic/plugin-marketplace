package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The transaction details. */
@Serializable(with = TransactionDetails.Serializer::class)
@KeepGeneratedSerializer
class TransactionDetails
private constructor(
    /** The transaction information. */
    @SerialName("transaction_info")
    @get:JvmName("transactionInfo")
    val transactionInfo: TransactionInformation? = null,
    /** The payer information. */
    @SerialName("payer_info") @get:JvmName("payerInfo") val payerInfo: PayerInformation? = null,
    /** The shipping information. */
    @SerialName("shipping_info")
    @get:JvmName("shippingInfo")
    val shippingInfo: ShippingInformation? = null,
    /** The cart information. */
    @SerialName("cart_info") @get:JvmName("cartInfo") val cartInfo: CartInformation? = null,
    /** The store information. */
    @SerialName("store_info") @get:JvmName("storeInfo") val storeInfo: StoreInformation? = null,
    /** The auction information. */
    @SerialName("auction_info")
    @get:JvmName("auctionInfo")
    val auctionInfo: AuctionInformation? = null,
    /** The incentive details. */
    @SerialName("incentive_info")
    @get:JvmName("incentiveInfo")
    val incentiveInfo: IncentiveInformation? = null,
) : JsonSerializable {

    interface FinalStage {
        fun transactionInfo(transactionInfo: TransactionInformation?): FinalStage

        fun payerInfo(payerInfo: PayerInformation?): FinalStage

        fun shippingInfo(shippingInfo: ShippingInformation?): FinalStage

        fun cartInfo(cartInfo: CartInformation?): FinalStage

        fun storeInfo(storeInfo: StoreInformation?): FinalStage

        fun auctionInfo(auctionInfo: AuctionInformation?): FinalStage

        fun incentiveInfo(incentiveInfo: IncentiveInformation?): FinalStage

        fun build(): TransactionDetails
    }

    private class Builder : FinalStage {
        private var transactionInfo: TransactionInformation? = null
        private var payerInfo: PayerInformation? = null
        private var shippingInfo: ShippingInformation? = null
        private var cartInfo: CartInformation? = null
        private var storeInfo: StoreInformation? = null
        private var auctionInfo: AuctionInformation? = null
        private var incentiveInfo: IncentiveInformation? = null

        constructor()

        constructor(from: TransactionDetails) {
            transactionInfo = from.transactionInfo
            payerInfo = from.payerInfo
            shippingInfo = from.shippingInfo
            cartInfo = from.cartInfo
            storeInfo = from.storeInfo
            auctionInfo = from.auctionInfo
            incentiveInfo = from.incentiveInfo
        }

        override fun transactionInfo(transactionInfo: TransactionInformation?): Builder = apply {
            this.transactionInfo = transactionInfo
        }

        override fun payerInfo(payerInfo: PayerInformation?): Builder = apply {
            this.payerInfo = payerInfo
        }

        override fun shippingInfo(shippingInfo: ShippingInformation?): Builder = apply {
            this.shippingInfo = shippingInfo
        }

        override fun cartInfo(cartInfo: CartInformation?): Builder = apply {
            this.cartInfo = cartInfo
        }

        override fun storeInfo(storeInfo: StoreInformation?): Builder = apply {
            this.storeInfo = storeInfo
        }

        override fun auctionInfo(auctionInfo: AuctionInformation?): Builder = apply {
            this.auctionInfo = auctionInfo
        }

        override fun incentiveInfo(incentiveInfo: IncentiveInformation?): Builder = apply {
            this.incentiveInfo = incentiveInfo
        }

        override fun build(): TransactionDetails =
            TransactionDetails(
                transactionInfo = transactionInfo,
                payerInfo = payerInfo,
                shippingInfo = shippingInfo,
                cartInfo = cartInfo,
                storeInfo = storeInfo,
                auctionInfo = auctionInfo,
                incentiveInfo = incentiveInfo,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is TransactionDetails &&
                transactionInfo == other.transactionInfo &&
                payerInfo == other.payerInfo &&
                shippingInfo == other.shippingInfo &&
                cartInfo == other.cartInfo &&
                storeInfo == other.storeInfo &&
                auctionInfo == other.auctionInfo &&
                incentiveInfo == other.incentiveInfo)

    override fun hashCode(): Int =
        Objects.hash(
            transactionInfo,
            payerInfo,
            shippingInfo,
            cartInfo,
            storeInfo,
            auctionInfo,
            incentiveInfo,
        )

    override fun toString(): String =
        "TransactionDetails{transactionInfo=$transactionInfo, payerInfo=$payerInfo, shippingInfo=$shippingInfo, cartInfo=$cartInfo, storeInfo=$storeInfo, auctionInfo=$auctionInfo, incentiveInfo=$incentiveInfo}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<TransactionDetails>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
