package com.chemicalinsightsapisciapi.requests

import java.util.Objects

class SearchAssayAnnotationsByAeidRequest
private constructor(
    /** invitrodb assay endpoint id (aeid) */
    @get:JvmName("aeid") val aeid: Int
) {

    interface AeidStage {
        fun aeid(aeid: Int): FinalStage
    }

    interface FinalStage {
        fun aeid(aeid: Int): FinalStage

        fun build(): SearchAssayAnnotationsByAeidRequest
    }

    private class Builder : AeidStage, FinalStage {
        private var aeid: Int? = null

        constructor()

        constructor(from: SearchAssayAnnotationsByAeidRequest) {
            aeid = from.aeid
        }

        override fun aeid(aeid: Int): Builder = apply { this.aeid = aeid }

        override fun build(): SearchAssayAnnotationsByAeidRequest =
            SearchAssayAnnotationsByAeidRequest(aeid = checkNotNull(aeid) { "aeid is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is SearchAssayAnnotationsByAeidRequest && aeid == other.aeid)

    override fun hashCode(): Int = Objects.hash(aeid)

    override fun toString(): String = "SearchAssayAnnotationsByAeidRequest{aeid=$aeid}"

    companion object {
        @JvmStatic fun builder(): AeidStage = Builder()
    }
}
