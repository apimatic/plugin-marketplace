package com.paypalserversdk.requests

import java.util.Objects

class ListCustomerPaymentTokensRequest
private constructor(
    /**
     * A unique identifier representing a specific customer in merchant's/partner's system or
     * records.
     */
    @get:JvmName("customerId") val customerId: String,
    /**
     * A non-negative, non-zero integer indicating the maximum number of results to return at one
     * time.
     */
    @get:JvmName("pageSize") val pageSize: Int,
    /** A non-negative, non-zero integer representing the page of the results. */
    @get:JvmName("page") val page: Int,
    /**
     * A boolean indicating total number of items (total_items) and pages (total_pages) are expected
     * to be returned in the response.
     */
    @get:JvmName("totalRequired") val totalRequired: Boolean,
) {

    interface CustomerIdStage {
        fun customerId(customerId: String): FinalStage
    }

    interface FinalStage {
        fun customerId(customerId: String): FinalStage

        fun pageSize(pageSize: Int): FinalStage

        fun page(page: Int): FinalStage

        fun totalRequired(totalRequired: Boolean): FinalStage

        fun build(): ListCustomerPaymentTokensRequest
    }

    private class Builder : CustomerIdStage, FinalStage {
        private var customerId: String? = null
        private var pageSize: Int = 5
        private var page: Int = 1
        private var totalRequired: Boolean = false

        constructor()

        constructor(from: ListCustomerPaymentTokensRequest) {
            customerId = from.customerId
            pageSize = from.pageSize
            page = from.page
            totalRequired = from.totalRequired
        }

        override fun customerId(customerId: String): Builder = apply {
            this.customerId = customerId
        }

        override fun pageSize(pageSize: Int): Builder = apply { this.pageSize = pageSize }

        override fun page(page: Int): Builder = apply { this.page = page }

        override fun totalRequired(totalRequired: Boolean): Builder = apply {
            this.totalRequired = totalRequired
        }

        override fun build(): ListCustomerPaymentTokensRequest =
            ListCustomerPaymentTokensRequest(
                customerId = checkNotNull(customerId) { "customerId is required" },
                pageSize = pageSize,
                page = page,
                totalRequired = totalRequired,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ListCustomerPaymentTokensRequest &&
                customerId == other.customerId &&
                pageSize == other.pageSize &&
                page == other.page &&
                totalRequired == other.totalRequired)

    override fun hashCode(): Int = Objects.hash(customerId, pageSize, page, totalRequired)

    override fun toString(): String =
        "ListCustomerPaymentTokensRequest{customerId=$customerId, pageSize=$pageSize, page=$page, totalRequired=$totalRequired}"

    companion object {
        @JvmStatic fun builder(): CustomerIdStage = Builder()
    }
}
