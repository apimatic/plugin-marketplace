package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The auction information. */
@Serializable(with = AuctionInformation.Serializer::class)
@KeepGeneratedSerializer
class AuctionInformation
private constructor(
    /** The name of the auction site. */
    @SerialName("auction_site") @get:JvmName("auctionSite") val auctionSite: String? = null,
    /** The auction site URL. */
    @SerialName("auction_item_site")
    @get:JvmName("auctionItemSite")
    val auctionItemSite: String? = null,
    /**
     * The ID of the buyer who makes the purchase in the auction. This ID might be different from
     * the payer ID provided for the payment.
     */
    @SerialName("auction_buyer_id")
    @get:JvmName("auctionBuyerId")
    val auctionBuyerId: String? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("auction_closing_date")
    @get:JvmName("auctionClosingDate")
    val auctionClosingDate: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun auctionSite(auctionSite: String?): FinalStage

        fun auctionItemSite(auctionItemSite: String?): FinalStage

        fun auctionBuyerId(auctionBuyerId: String?): FinalStage

        fun auctionClosingDate(auctionClosingDate: String?): FinalStage

        fun build(): AuctionInformation
    }

    private class Builder : FinalStage {
        private var auctionSite: String? = null
        private var auctionItemSite: String? = null
        private var auctionBuyerId: String? = null
        private var auctionClosingDate: String? = null

        constructor()

        constructor(from: AuctionInformation) {
            auctionSite = from.auctionSite
            auctionItemSite = from.auctionItemSite
            auctionBuyerId = from.auctionBuyerId
            auctionClosingDate = from.auctionClosingDate
        }

        override fun auctionSite(auctionSite: String?): Builder = apply {
            this.auctionSite = auctionSite
        }

        override fun auctionItemSite(auctionItemSite: String?): Builder = apply {
            this.auctionItemSite = auctionItemSite
        }

        override fun auctionBuyerId(auctionBuyerId: String?): Builder = apply {
            this.auctionBuyerId = auctionBuyerId
        }

        override fun auctionClosingDate(auctionClosingDate: String?): Builder = apply {
            this.auctionClosingDate = auctionClosingDate
        }

        override fun build(): AuctionInformation =
            AuctionInformation(
                auctionSite = auctionSite,
                auctionItemSite = auctionItemSite,
                auctionBuyerId = auctionBuyerId,
                auctionClosingDate = auctionClosingDate,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is AuctionInformation &&
                auctionSite == other.auctionSite &&
                auctionItemSite == other.auctionItemSite &&
                auctionBuyerId == other.auctionBuyerId &&
                auctionClosingDate == other.auctionClosingDate)

    override fun hashCode(): Int =
        Objects.hash(auctionSite, auctionItemSite, auctionBuyerId, auctionClosingDate)

    override fun toString(): String =
        "AuctionInformation{auctionSite=$auctionSite, auctionItemSite=$auctionItemSite, auctionBuyerId=$auctionBuyerId, auctionClosingDate=$auctionClosingDate}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<AuctionInformation>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
