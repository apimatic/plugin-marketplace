package com.chemicalinsightsapisciapi.requests

import java.util.Objects

class SearchAssayAnnotationsByOfficialSymbolRequest
private constructor(
    /**
     * Official gene symbol to search for within the semicolon-delimited gene symbol list
     * (case-insensitive, partial match)
     */
    @get:JvmName("symbol") val symbol: String
) {

    interface SymbolStage {
        fun symbol(symbol: String): FinalStage
    }

    interface FinalStage {
        fun symbol(symbol: String): FinalStage

        fun build(): SearchAssayAnnotationsByOfficialSymbolRequest
    }

    private class Builder : SymbolStage, FinalStage {
        private var symbol: String? = null

        constructor()

        constructor(from: SearchAssayAnnotationsByOfficialSymbolRequest) {
            symbol = from.symbol
        }

        override fun symbol(symbol: String): Builder = apply { this.symbol = symbol }

        override fun build(): SearchAssayAnnotationsByOfficialSymbolRequest =
            SearchAssayAnnotationsByOfficialSymbolRequest(
                symbol = checkNotNull(symbol) { "symbol is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SearchAssayAnnotationsByOfficialSymbolRequest && symbol == other.symbol)

    override fun hashCode(): Int = Objects.hash(symbol)

    override fun toString(): String =
        "SearchAssayAnnotationsByOfficialSymbolRequest{symbol=$symbol}"

    companion object {
        @JvmStatic fun builder(): SymbolStage = Builder()
    }
}
