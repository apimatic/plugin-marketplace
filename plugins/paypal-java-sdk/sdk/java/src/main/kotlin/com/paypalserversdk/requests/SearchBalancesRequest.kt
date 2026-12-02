package com.paypalserversdk.requests

import java.util.Objects

class SearchBalancesRequest
private constructor(
    /**
     * List balances in the response at the date time provided, will return the last refreshed
     * balance in the system when not provided.
     */
    @get:JvmName("asOfTime") val asOfTime: String?,
    /**
     * Filters the transactions in the response by a
     * [three-character ISO-4217 currency code](/api/rest/reference/currency-codes/) for the PayPal
     * transaction currency.
     */
    @get:JvmName("currencyCode") val currencyCode: String?,
) {

    interface FinalStage {
        fun asOfTime(asOfTime: String?): FinalStage

        fun currencyCode(currencyCode: String?): FinalStage

        fun build(): SearchBalancesRequest
    }

    private class Builder : FinalStage {
        private var asOfTime: String? = null
        private var currencyCode: String? = null

        constructor()

        constructor(from: SearchBalancesRequest) {
            asOfTime = from.asOfTime
            currencyCode = from.currencyCode
        }

        override fun asOfTime(asOfTime: String?): Builder = apply { this.asOfTime = asOfTime }

        override fun currencyCode(currencyCode: String?): Builder = apply {
            this.currencyCode = currencyCode
        }

        override fun build(): SearchBalancesRequest =
            SearchBalancesRequest(asOfTime = asOfTime, currencyCode = currencyCode)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SearchBalancesRequest &&
                asOfTime == other.asOfTime &&
                currencyCode == other.currencyCode)

    override fun hashCode(): Int = Objects.hash(asOfTime, currencyCode)

    override fun toString(): String =
        "SearchBalancesRequest{asOfTime=$asOfTime, currencyCode=$currencyCode}"

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
