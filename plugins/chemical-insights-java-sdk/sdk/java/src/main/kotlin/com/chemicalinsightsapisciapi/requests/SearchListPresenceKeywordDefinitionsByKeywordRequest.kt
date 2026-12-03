package com.chemicalinsightsapisciapi.requests

import java.util.Objects

class SearchListPresenceKeywordDefinitionsByKeywordRequest
private constructor(
    /** The list presence keyword to search for (exact match) */
    @get:JvmName("keyword") val keyword: String
) {

    interface KeywordStage {
        fun keyword(keyword: String): FinalStage
    }

    interface FinalStage {
        fun keyword(keyword: String): FinalStage

        fun build(): SearchListPresenceKeywordDefinitionsByKeywordRequest
    }

    private class Builder : KeywordStage, FinalStage {
        private var keyword: String? = null

        constructor()

        constructor(from: SearchListPresenceKeywordDefinitionsByKeywordRequest) {
            keyword = from.keyword
        }

        override fun keyword(keyword: String): Builder = apply { this.keyword = keyword }

        override fun build(): SearchListPresenceKeywordDefinitionsByKeywordRequest =
            SearchListPresenceKeywordDefinitionsByKeywordRequest(
                keyword = checkNotNull(keyword) { "keyword is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SearchListPresenceKeywordDefinitionsByKeywordRequest &&
                keyword == other.keyword)

    override fun hashCode(): Int = Objects.hash(keyword)

    override fun toString(): String =
        "SearchListPresenceKeywordDefinitionsByKeywordRequest{keyword=$keyword}"

    companion object {
        @JvmStatic fun builder(): KeywordStage = Builder()
    }
}
