package com.paypalserversdk.requests

import java.util.Objects

class ListBillingPlansRequest
private constructor(
    /** Filters the response by a Product ID. */
    @get:JvmName("productId") val productId: String?,
    /** The number of items to return in the response. */
    @get:JvmName("pageSize") val pageSize: Int,
    /**
     * A non-zero integer which is the start index of the entire list of items to return in the
     * response. The combination of `page=1` and `page_size=20` returns the first 20 items. The
     * combination of `page=2` and `page_size=20` returns the next 20 items.
     */
    @get:JvmName("page") val page: Int,
    /** Indicates whether to show the total count in the response. */
    @get:JvmName("totalRequired") val totalRequired: Boolean,
    /**
     * The preferred server response upon successful completion of the request. Value is:
     * return=minimal. The server returns a minimal response to optimize communication between the
     * API caller and the server. A minimal response includes the id, name, description and HATEOAS
     * links. return=representation. The server returns a complete resource representation,
     * including the current state of the resource.
     */
    @get:JvmName("prefer") val prefer: String,
) {

    interface FinalStage {
        fun productId(productId: String?): FinalStage

        fun pageSize(pageSize: Int): FinalStage

        fun page(page: Int): FinalStage

        fun totalRequired(totalRequired: Boolean): FinalStage

        fun prefer(prefer: String): FinalStage

        fun build(): ListBillingPlansRequest
    }

    private class Builder : FinalStage {
        private var productId: String? = null
        private var pageSize: Int = 10
        private var page: Int = 1
        private var totalRequired: Boolean = false
        private var prefer: String = "return=minimal"

        constructor()

        constructor(from: ListBillingPlansRequest) {
            productId = from.productId
            pageSize = from.pageSize
            page = from.page
            totalRequired = from.totalRequired
            prefer = from.prefer
        }

        override fun productId(productId: String?): Builder = apply { this.productId = productId }

        override fun pageSize(pageSize: Int): Builder = apply { this.pageSize = pageSize }

        override fun page(page: Int): Builder = apply { this.page = page }

        override fun totalRequired(totalRequired: Boolean): Builder = apply {
            this.totalRequired = totalRequired
        }

        override fun prefer(prefer: String): Builder = apply { this.prefer = prefer }

        override fun build(): ListBillingPlansRequest =
            ListBillingPlansRequest(
                productId = productId,
                pageSize = pageSize,
                page = page,
                totalRequired = totalRequired,
                prefer = prefer,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ListBillingPlansRequest &&
                productId == other.productId &&
                pageSize == other.pageSize &&
                page == other.page &&
                totalRequired == other.totalRequired &&
                prefer == other.prefer)

    override fun hashCode(): Int = Objects.hash(productId, pageSize, page, totalRequired, prefer)

    override fun toString(): String =
        "ListBillingPlansRequest{productId=$productId, pageSize=$pageSize, page=$page, totalRequired=$totalRequired, prefer=$prefer}"

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
