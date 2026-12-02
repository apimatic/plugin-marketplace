package com.paypalserversdk.requests

import java.util.Collections
import java.util.Objects

class ListSubscriptionsRequest
private constructor(
    /**
     * Filters the response by list of plan IDs. Filter supports upto 70 plan IDs. URLs should not
     * exceed a length of 2000 characters.
     */
    @get:JvmName("planIds") val planIds: String?,
    /** Filters the response by list of subscription statuses. */
    @get:JvmName("statuses") val statuses: String?,
    /** Filters the response by subscription creation start time for a range of subscriptions. */
    @get:JvmName("createdAfter") val createdAfter: String?,
    /** Filters the response by subscription creation end time for a range of subscriptions. */
    @get:JvmName("createdBefore") val createdBefore: String?,
    /** Filters the response by status update start time for a range of subscriptions. */
    @get:JvmName("statusUpdatedBefore") val statusUpdatedBefore: String?,
    /** Filters the response by status update end time for a range of subscriptions. */
    @get:JvmName("statusUpdatedAfter") val statusUpdatedAfter: String?,
    /**
     * Filter the response using complex expressions that could use comparison operators like ge,
     * gt, le, lt and logical operators such as 'and' and 'or'.
     */
    @get:JvmName("filter") val filter: String?,
    /** The number of items to return in the response. */
    @get:JvmName("pageSize") val pageSize: Int,
    /**
     * A non-zero integer which is the start index of the entire list of items to return in the
     * response. The combination of `page=1` and `page_size=20` returns the first 20 items. The
     * combination of `page=2` and `page_size=20` returns the next 20 items.
     */
    @get:JvmName("page") val page: Int,
    /** Filters the response by comma separated vault customer IDs (FSS subscriptions only). */
    @get:JvmName("customerIds") val customerIds: List<String>?,
) {

    interface FinalStage {
        fun planIds(planIds: String?): FinalStage

        fun statuses(statuses: String?): FinalStage

        fun createdAfter(createdAfter: String?): FinalStage

        fun createdBefore(createdBefore: String?): FinalStage

        fun statusUpdatedBefore(statusUpdatedBefore: String?): FinalStage

        fun statusUpdatedAfter(statusUpdatedAfter: String?): FinalStage

        fun filter(filter: String?): FinalStage

        fun pageSize(pageSize: Int): FinalStage

        fun page(page: Int): FinalStage

        fun customerIds(customerIds: List<String>?): FinalStage

        fun build(): ListSubscriptionsRequest
    }

    private class Builder : FinalStage {
        private var planIds: String? = null
        private var statuses: String? = null
        private var createdAfter: String? = null
        private var createdBefore: String? = null
        private var statusUpdatedBefore: String? = null
        private var statusUpdatedAfter: String? = null
        private var filter: String? = null
        private var pageSize: Int = 10
        private var page: Int = 1
        private var customerIds: List<String>? = null

        constructor()

        constructor(from: ListSubscriptionsRequest) {
            planIds = from.planIds
            statuses = from.statuses
            createdAfter = from.createdAfter
            createdBefore = from.createdBefore
            statusUpdatedBefore = from.statusUpdatedBefore
            statusUpdatedAfter = from.statusUpdatedAfter
            filter = from.filter
            pageSize = from.pageSize
            page = from.page
            customerIds = from.customerIds
        }

        override fun planIds(planIds: String?): Builder = apply { this.planIds = planIds }

        override fun statuses(statuses: String?): Builder = apply { this.statuses = statuses }

        override fun createdAfter(createdAfter: String?): Builder = apply {
            this.createdAfter = createdAfter
        }

        override fun createdBefore(createdBefore: String?): Builder = apply {
            this.createdBefore = createdBefore
        }

        override fun statusUpdatedBefore(statusUpdatedBefore: String?): Builder = apply {
            this.statusUpdatedBefore = statusUpdatedBefore
        }

        override fun statusUpdatedAfter(statusUpdatedAfter: String?): Builder = apply {
            this.statusUpdatedAfter = statusUpdatedAfter
        }

        override fun filter(filter: String?): Builder = apply { this.filter = filter }

        override fun pageSize(pageSize: Int): Builder = apply { this.pageSize = pageSize }

        override fun page(page: Int): Builder = apply { this.page = page }

        override fun customerIds(customerIds: List<String>?): Builder = apply {
            this.customerIds = customerIds
        }

        override fun build(): ListSubscriptionsRequest =
            ListSubscriptionsRequest(
                planIds = planIds,
                statuses = statuses,
                createdAfter = createdAfter,
                createdBefore = createdBefore,
                statusUpdatedBefore = statusUpdatedBefore,
                statusUpdatedAfter = statusUpdatedAfter,
                filter = filter,
                pageSize = pageSize,
                page = page,
                customerIds =
                    customerIds?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ListSubscriptionsRequest &&
                planIds == other.planIds &&
                statuses == other.statuses &&
                createdAfter == other.createdAfter &&
                createdBefore == other.createdBefore &&
                statusUpdatedBefore == other.statusUpdatedBefore &&
                statusUpdatedAfter == other.statusUpdatedAfter &&
                filter == other.filter &&
                pageSize == other.pageSize &&
                page == other.page &&
                customerIds == other.customerIds)

    override fun hashCode(): Int =
        Objects.hash(
            planIds,
            statuses,
            createdAfter,
            createdBefore,
            statusUpdatedBefore,
            statusUpdatedAfter,
            filter,
            pageSize,
            page,
            customerIds,
        )

    override fun toString(): String =
        "ListSubscriptionsRequest{planIds=$planIds, statuses=$statuses, createdAfter=$createdAfter, createdBefore=$createdBefore, statusUpdatedBefore=$statusUpdatedBefore, statusUpdatedAfter=$statusUpdatedAfter, filter=$filter, pageSize=$pageSize, page=$page, customerIds=$customerIds}"

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
