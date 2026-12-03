package com.chemicalinsightsapisciapi.requests

import java.util.Objects

class SearchMcAllDataByAeidRequest
private constructor(
    /** invitrodb assay endpoint id (aeid) */
    @get:JvmName("aeid") val aeid: Long
) {

    interface AeidStage {
        fun aeid(aeid: Long): FinalStage
    }

    interface FinalStage {
        fun aeid(aeid: Long): FinalStage

        fun build(): SearchMcAllDataByAeidRequest
    }

    private class Builder : AeidStage, FinalStage {
        private var aeid: Long? = null

        constructor()

        constructor(from: SearchMcAllDataByAeidRequest) {
            aeid = from.aeid
        }

        override fun aeid(aeid: Long): Builder = apply { this.aeid = aeid }

        override fun build(): SearchMcAllDataByAeidRequest =
            SearchMcAllDataByAeidRequest(aeid = checkNotNull(aeid) { "aeid is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is SearchMcAllDataByAeidRequest && aeid == other.aeid)

    override fun hashCode(): Int = Objects.hash(aeid)

    override fun toString(): String = "SearchMcAllDataByAeidRequest{aeid=$aeid}"

    companion object {
        @JvmStatic fun builder(): AeidStage = Builder()
    }
}
