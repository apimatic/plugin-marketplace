package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.IviveBatchRequest
import java.util.Objects

class BatchSearchByCichemIdsRequest
private constructor(
    /** Batch search request with CiChem IDs */
    @get:JvmName("body") val body: IviveBatchRequest
) {

    interface BodyStage {
        fun body(body: IviveBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: IviveBatchRequest): FinalStage

        fun build(): BatchSearchByCichemIdsRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: IviveBatchRequest? = null

        constructor()

        constructor(from: BatchSearchByCichemIdsRequest) {
            body = from.body
        }

        override fun body(body: IviveBatchRequest): Builder = apply { this.body = body }

        override fun build(): BatchSearchByCichemIdsRequest =
            BatchSearchByCichemIdsRequest(body = checkNotNull(body) { "body is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is BatchSearchByCichemIdsRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "BatchSearchByCichemIdsRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
