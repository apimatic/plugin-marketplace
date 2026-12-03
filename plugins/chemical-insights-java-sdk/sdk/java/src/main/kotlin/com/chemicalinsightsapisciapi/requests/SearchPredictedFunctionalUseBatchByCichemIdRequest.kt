package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.PredictedFunctionalUseBatchRequest
import java.util.Objects

class SearchPredictedFunctionalUseBatchByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: PredictedFunctionalUseBatchRequest
) {

    interface BodyStage {
        fun body(body: PredictedFunctionalUseBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: PredictedFunctionalUseBatchRequest): FinalStage

        fun build(): SearchPredictedFunctionalUseBatchByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: PredictedFunctionalUseBatchRequest? = null

        constructor()

        constructor(from: SearchPredictedFunctionalUseBatchByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: PredictedFunctionalUseBatchRequest): Builder = apply {
            this.body = body
        }

        override fun build(): SearchPredictedFunctionalUseBatchByCichemIdRequest =
            SearchPredictedFunctionalUseBatchByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SearchPredictedFunctionalUseBatchByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String =
        "SearchPredictedFunctionalUseBatchByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
