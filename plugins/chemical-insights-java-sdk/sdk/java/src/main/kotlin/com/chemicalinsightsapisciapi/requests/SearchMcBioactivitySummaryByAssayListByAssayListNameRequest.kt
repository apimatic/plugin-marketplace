package com.chemicalinsightsapisciapi.requests

import java.util.Objects

class SearchMcBioactivitySummaryByAssayListByAssayListNameRequest
private constructor(
    /** Assay collection (list) name search term (case-insensitive partial match) */
    @get:JvmName("assayListName") val assayListName: String
) {

    interface AssayListNameStage {
        fun assayListName(assayListName: String): FinalStage
    }

    interface FinalStage {
        fun assayListName(assayListName: String): FinalStage

        fun build(): SearchMcBioactivitySummaryByAssayListByAssayListNameRequest
    }

    private class Builder : AssayListNameStage, FinalStage {
        private var assayListName: String? = null

        constructor()

        constructor(from: SearchMcBioactivitySummaryByAssayListByAssayListNameRequest) {
            assayListName = from.assayListName
        }

        override fun assayListName(assayListName: String): Builder = apply {
            this.assayListName = assayListName
        }

        override fun build(): SearchMcBioactivitySummaryByAssayListByAssayListNameRequest =
            SearchMcBioactivitySummaryByAssayListByAssayListNameRequest(
                assayListName = checkNotNull(assayListName) { "assayListName is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SearchMcBioactivitySummaryByAssayListByAssayListNameRequest &&
                assayListName == other.assayListName)

    override fun hashCode(): Int = Objects.hash(assayListName)

    override fun toString(): String =
        "SearchMcBioactivitySummaryByAssayListByAssayListNameRequest{assayListName=$assayListName}"

    companion object {
        @JvmStatic fun builder(): AssayListNameStage = Builder()
    }
}
