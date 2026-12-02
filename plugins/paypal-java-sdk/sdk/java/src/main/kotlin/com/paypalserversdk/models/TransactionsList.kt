package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The list transactions for a subscription request details. */
@Serializable(with = TransactionsList.Serializer::class)
@KeepGeneratedSerializer
class TransactionsList
private constructor(
    /** An array of transactions. */
    @SerialName("transactions")
    @get:JvmName("transactions")
    val transactions: List<SubscriptionTransactionDetails>? = null,
    /** The total number of items. */
    @SerialName("total_items") @get:JvmName("totalItems") val totalItems: Int? = null,
    /** The total number of pages. */
    @SerialName("total_pages") @get:JvmName("totalPages") val totalPages: Int? = null,
    /**
     * An array of request-related
     * [HATEOAS links](/docs/api/reference/api-responses/#hateoas-links).
     */
    @SerialName("links") @get:JvmName("links") val links: List<LinkDescription>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun transactions(transactions: List<SubscriptionTransactionDetails>?): FinalStage

        fun totalItems(totalItems: Int?): FinalStage

        fun totalPages(totalPages: Int?): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun build(): TransactionsList
    }

    private class Builder : FinalStage {
        private var transactions: List<SubscriptionTransactionDetails>? = null
        private var totalItems: Int? = null
        private var totalPages: Int? = null
        private var links: List<LinkDescription>? = null

        constructor()

        constructor(from: TransactionsList) {
            transactions = from.transactions
            totalItems = from.totalItems
            totalPages = from.totalPages
            links = from.links
        }

        override fun transactions(transactions: List<SubscriptionTransactionDetails>?): Builder =
            apply {
                this.transactions = transactions
            }

        override fun totalItems(totalItems: Int?): Builder = apply { this.totalItems = totalItems }

        override fun totalPages(totalPages: Int?): Builder = apply { this.totalPages = totalPages }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

        override fun build(): TransactionsList =
            TransactionsList(
                transactions =
                    transactions?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                totalItems = totalItems,
                totalPages = totalPages,
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is TransactionsList &&
                transactions == other.transactions &&
                totalItems == other.totalItems &&
                totalPages == other.totalPages &&
                links == other.links)

    override fun hashCode(): Int = Objects.hash(transactions, totalItems, totalPages, links)

    override fun toString(): String =
        "TransactionsList{transactions=$transactions, totalItems=$totalItems, totalPages=$totalPages, links=$links}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<TransactionsList>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
