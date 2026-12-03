package com.chemicalinsightsapisciapi.requests

import java.util.Objects

class SearchAssayAnnotationsByTissueRequest
private constructor(
    /** Tissue of origin for the assay system (case-insensitive) */
    @get:JvmName("tissue") val tissue: String
) {

    interface TissueStage {
        fun tissue(tissue: String): FinalStage
    }

    interface FinalStage {
        fun tissue(tissue: String): FinalStage

        fun build(): SearchAssayAnnotationsByTissueRequest
    }

    private class Builder : TissueStage, FinalStage {
        private var tissue: String? = null

        constructor()

        constructor(from: SearchAssayAnnotationsByTissueRequest) {
            tissue = from.tissue
        }

        override fun tissue(tissue: String): Builder = apply { this.tissue = tissue }

        override fun build(): SearchAssayAnnotationsByTissueRequest =
            SearchAssayAnnotationsByTissueRequest(
                tissue = checkNotNull(tissue) { "tissue is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is SearchAssayAnnotationsByTissueRequest && tissue == other.tissue)

    override fun hashCode(): Int = Objects.hash(tissue)

    override fun toString(): String = "SearchAssayAnnotationsByTissueRequest{tissue=$tissue}"

    companion object {
        @JvmStatic fun builder(): TissueStage = Builder()
    }
}
