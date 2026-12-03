package com.chemicalinsightsapisciapi.requests

import java.util.Objects

class SearchPucDefinitionsByPucShortRequest
private constructor(
    /** The PUC short name to search for (exact match) */
    @get:JvmName("pucShort") val pucShort: String
) {

    interface PucShortStage {
        fun pucShort(pucShort: String): FinalStage
    }

    interface FinalStage {
        fun pucShort(pucShort: String): FinalStage

        fun build(): SearchPucDefinitionsByPucShortRequest
    }

    private class Builder : PucShortStage, FinalStage {
        private var pucShort: String? = null

        constructor()

        constructor(from: SearchPucDefinitionsByPucShortRequest) {
            pucShort = from.pucShort
        }

        override fun pucShort(pucShort: String): Builder = apply { this.pucShort = pucShort }

        override fun build(): SearchPucDefinitionsByPucShortRequest =
            SearchPucDefinitionsByPucShortRequest(
                pucShort = checkNotNull(pucShort) { "pucShort is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SearchPucDefinitionsByPucShortRequest && pucShort == other.pucShort)

    override fun hashCode(): Int = Objects.hash(pucShort)

    override fun toString(): String = "SearchPucDefinitionsByPucShortRequest{pucShort=$pucShort}"

    companion object {
        @JvmStatic fun builder(): PucShortStage = Builder()
    }
}
