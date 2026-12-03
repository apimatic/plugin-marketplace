package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.ExposurePathwaysBatchRequest
import java.util.Objects

class SearchExposurePathwaysBatchByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: ExposurePathwaysBatchRequest
) {

    interface BodyStage {
        fun body(body: ExposurePathwaysBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: ExposurePathwaysBatchRequest): FinalStage

        fun build(): SearchExposurePathwaysBatchByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: ExposurePathwaysBatchRequest? = null

        constructor()

        constructor(from: SearchExposurePathwaysBatchByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: ExposurePathwaysBatchRequest): Builder = apply { this.body = body }

        override fun build(): SearchExposurePathwaysBatchByCichemIdRequest =
            SearchExposurePathwaysBatchByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SearchExposurePathwaysBatchByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "SearchExposurePathwaysBatchByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
