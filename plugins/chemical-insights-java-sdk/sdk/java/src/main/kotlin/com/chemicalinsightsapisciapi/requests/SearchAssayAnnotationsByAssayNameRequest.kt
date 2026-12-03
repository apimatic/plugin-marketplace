package com.chemicalinsightsapisciapi.requests

import java.util.Objects

class SearchAssayAnnotationsByAssayNameRequest
private constructor(
    /** Human-readable assay name (case-insensitive) */
    @get:JvmName("assayName") val assayName: String
) {

    interface AssayNameStage {
        fun assayName(assayName: String): FinalStage
    }

    interface FinalStage {
        fun assayName(assayName: String): FinalStage

        fun build(): SearchAssayAnnotationsByAssayNameRequest
    }

    private class Builder : AssayNameStage, FinalStage {
        private var assayName: String? = null

        constructor()

        constructor(from: SearchAssayAnnotationsByAssayNameRequest) {
            assayName = from.assayName
        }

        override fun assayName(assayName: String): Builder = apply { this.assayName = assayName }

        override fun build(): SearchAssayAnnotationsByAssayNameRequest =
            SearchAssayAnnotationsByAssayNameRequest(
                assayName = checkNotNull(assayName) { "assayName is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SearchAssayAnnotationsByAssayNameRequest && assayName == other.assayName)

    override fun hashCode(): Int = Objects.hash(assayName)

    override fun toString(): String =
        "SearchAssayAnnotationsByAssayNameRequest{assayName=$assayName}"

    companion object {
        @JvmStatic fun builder(): AssayNameStage = Builder()
    }
}
