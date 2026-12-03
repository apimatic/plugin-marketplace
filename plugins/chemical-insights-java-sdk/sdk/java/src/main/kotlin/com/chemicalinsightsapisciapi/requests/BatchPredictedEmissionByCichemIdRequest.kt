package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.EmissionCichemIdBatchRequest
import java.util.Objects

class BatchPredictedEmissionByCichemIdRequest
private constructor(
    /** Batch request with chemical IDs, optional projection */
    @get:JvmName("body") val body: EmissionCichemIdBatchRequest
) {

    interface BodyStage {
        fun body(body: EmissionCichemIdBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: EmissionCichemIdBatchRequest): FinalStage

        fun build(): BatchPredictedEmissionByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: EmissionCichemIdBatchRequest? = null

        constructor()

        constructor(from: BatchPredictedEmissionByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: EmissionCichemIdBatchRequest): Builder = apply { this.body = body }

        override fun build(): BatchPredictedEmissionByCichemIdRequest =
            BatchPredictedEmissionByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is BatchPredictedEmissionByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "BatchPredictedEmissionByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
