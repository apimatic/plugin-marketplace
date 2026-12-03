package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.ExposureInferencesBatchRequest
import java.util.Objects

class GetExposureInferencesByCichemIdsRequest
private constructor(
    /** Batch lookup request body containing one or more CiChem IDs */
    @get:JvmName("body") val body: ExposureInferencesBatchRequest
) {

    interface BodyStage {
        fun body(body: ExposureInferencesBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: ExposureInferencesBatchRequest): FinalStage

        fun build(): GetExposureInferencesByCichemIdsRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: ExposureInferencesBatchRequest? = null

        constructor()

        constructor(from: GetExposureInferencesByCichemIdsRequest) {
            body = from.body
        }

        override fun body(body: ExposureInferencesBatchRequest): Builder = apply {
            this.body = body
        }

        override fun build(): GetExposureInferencesByCichemIdsRequest =
            GetExposureInferencesByCichemIdsRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is GetExposureInferencesByCichemIdsRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "GetExposureInferencesByCichemIdsRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
