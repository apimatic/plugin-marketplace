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

/** The search response information. */
@Serializable(with = SearchResponse.Serializer::class)
@KeepGeneratedSerializer
class SearchResponse
private constructor(
    /** An array of transaction detail objects. */
    @SerialName("transaction_details")
    @get:JvmName("transactionDetails")
    val transactionDetails: List<TransactionDetails>? = null,
    /** The merchant account number. */
    @SerialName("account_number") @get:JvmName("accountNumber") val accountNumber: String? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("start_date") @get:JvmName("startDate") val startDate: String? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("end_date") @get:JvmName("endDate") val endDate: String? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("last_refreshed_datetime")
    @get:JvmName("lastRefreshedDatetime")
    val lastRefreshedDatetime: String? = null,
    /** A zero-relative index of transactions. */
    @SerialName("page") @get:JvmName("page") val page: Int? = null,
    /**
     * The total number of transactions as an integer beginning with the specified `page` in the
     * full result and not just in this response.
     */
    @SerialName("total_items") @get:JvmName("totalItems") val totalItems: Int? = null,
    /**
     * The total number of pages, as an `integer`, when the `total_items` is divided into pages of
     * the specified `page_size`.
     */
    @SerialName("total_pages") @get:JvmName("totalPages") val totalPages: Int? = null,
    /** An array of request-related [HATEOAS links](/api/rest/responses/#hateoas-links). */
    @SerialName("links") @get:JvmName("links") val links: List<LinkDescription>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun transactionDetails(transactionDetails: List<TransactionDetails>?): FinalStage

        fun accountNumber(accountNumber: String?): FinalStage

        fun startDate(startDate: String?): FinalStage

        fun endDate(endDate: String?): FinalStage

        fun lastRefreshedDatetime(lastRefreshedDatetime: String?): FinalStage

        fun page(page: Int?): FinalStage

        fun totalItems(totalItems: Int?): FinalStage

        fun totalPages(totalPages: Int?): FinalStage

        fun links(links: List<LinkDescription>?): FinalStage

        fun build(): SearchResponse
    }

    private class Builder : FinalStage {
        private var transactionDetails: List<TransactionDetails>? = null
        private var accountNumber: String? = null
        private var startDate: String? = null
        private var endDate: String? = null
        private var lastRefreshedDatetime: String? = null
        private var page: Int? = null
        private var totalItems: Int? = null
        private var totalPages: Int? = null
        private var links: List<LinkDescription>? = null

        constructor()

        constructor(from: SearchResponse) {
            transactionDetails = from.transactionDetails
            accountNumber = from.accountNumber
            startDate = from.startDate
            endDate = from.endDate
            lastRefreshedDatetime = from.lastRefreshedDatetime
            page = from.page
            totalItems = from.totalItems
            totalPages = from.totalPages
            links = from.links
        }

        override fun transactionDetails(transactionDetails: List<TransactionDetails>?): Builder =
            apply {
                this.transactionDetails = transactionDetails
            }

        override fun accountNumber(accountNumber: String?): Builder = apply {
            this.accountNumber = accountNumber
        }

        override fun startDate(startDate: String?): Builder = apply { this.startDate = startDate }

        override fun endDate(endDate: String?): Builder = apply { this.endDate = endDate }

        override fun lastRefreshedDatetime(lastRefreshedDatetime: String?): Builder = apply {
            this.lastRefreshedDatetime = lastRefreshedDatetime
        }

        override fun page(page: Int?): Builder = apply { this.page = page }

        override fun totalItems(totalItems: Int?): Builder = apply { this.totalItems = totalItems }

        override fun totalPages(totalPages: Int?): Builder = apply { this.totalPages = totalPages }

        override fun links(links: List<LinkDescription>?): Builder = apply { this.links = links }

        override fun build(): SearchResponse =
            SearchResponse(
                transactionDetails =
                    transactionDetails?.let { items ->
                        Collections.unmodifiableList(ArrayList(items))
                    },
                accountNumber = accountNumber,
                startDate = startDate,
                endDate = endDate,
                lastRefreshedDatetime = lastRefreshedDatetime,
                page = page,
                totalItems = totalItems,
                totalPages = totalPages,
                links = links?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SearchResponse &&
                transactionDetails == other.transactionDetails &&
                accountNumber == other.accountNumber &&
                startDate == other.startDate &&
                endDate == other.endDate &&
                lastRefreshedDatetime == other.lastRefreshedDatetime &&
                page == other.page &&
                totalItems == other.totalItems &&
                totalPages == other.totalPages &&
                links == other.links)

    override fun hashCode(): Int =
        Objects.hash(
            transactionDetails,
            accountNumber,
            startDate,
            endDate,
            lastRefreshedDatetime,
            page,
            totalItems,
            totalPages,
            links,
        )

    override fun toString(): String =
        "SearchResponse{transactionDetails=$transactionDetails, accountNumber=$accountNumber, startDate=$startDate, endDate=$endDate, lastRefreshedDatetime=$lastRefreshedDatetime, page=$page, totalItems=$totalItems, totalPages=$totalPages, links=$links}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<SearchResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
