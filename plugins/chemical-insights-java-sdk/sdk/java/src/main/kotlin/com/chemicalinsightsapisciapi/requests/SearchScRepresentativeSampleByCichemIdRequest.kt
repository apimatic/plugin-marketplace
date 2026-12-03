package com.chemicalinsightsapisciapi.requests

import java.util.Objects

class SearchScRepresentativeSampleByCichemIdRequest
private constructor(
    /** CIChem checksum chemical identifier */
    @get:JvmName("cichemId") val cichemId: String
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun build(): SearchScRepresentativeSampleByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null

        constructor()

        constructor(from: SearchScRepresentativeSampleByCichemIdRequest) {
            cichemId = from.cichemId
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun build(): SearchScRepresentativeSampleByCichemIdRequest =
            SearchScRepresentativeSampleByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SearchScRepresentativeSampleByCichemIdRequest && cichemId == other.cichemId)

    override fun hashCode(): Int = Objects.hash(cichemId)

    override fun toString(): String =
        "SearchScRepresentativeSampleByCichemIdRequest{cichemId=$cichemId}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
