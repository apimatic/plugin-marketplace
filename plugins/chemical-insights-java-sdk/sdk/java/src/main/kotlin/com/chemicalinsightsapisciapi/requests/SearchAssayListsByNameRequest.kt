package com.chemicalinsightsapisciapi.requests

import java.util.Objects

class SearchAssayListsByNameRequest
private constructor(
    /** Assay collection (list) name (case-insensitive) */
    @get:JvmName("name") val name: String
) {

    interface NameStage {
        fun name(name: String): FinalStage
    }

    interface FinalStage {
        fun name(name: String): FinalStage

        fun build(): SearchAssayListsByNameRequest
    }

    private class Builder : NameStage, FinalStage {
        private var name: String? = null

        constructor()

        constructor(from: SearchAssayListsByNameRequest) {
            name = from.name
        }

        override fun name(name: String): Builder = apply { this.name = name }

        override fun build(): SearchAssayListsByNameRequest =
            SearchAssayListsByNameRequest(name = checkNotNull(name) { "name is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is SearchAssayListsByNameRequest && name == other.name)

    override fun hashCode(): Int = Objects.hash(name)

    override fun toString(): String = "SearchAssayListsByNameRequest{name=$name}"

    companion object {
        @JvmStatic fun builder(): NameStage = Builder()
    }
}
