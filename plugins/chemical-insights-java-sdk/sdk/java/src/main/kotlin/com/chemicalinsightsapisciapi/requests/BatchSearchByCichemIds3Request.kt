package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.HttkBatchRequest
import java.util.Objects

class BatchSearchByCichemIds3Request
private constructor(
    /** Batch search request with CiChem IDs */
    @get:JvmName("body") val body: HttkBatchRequest
) {

    interface BodyStage {
        fun body(body: HttkBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: HttkBatchRequest): FinalStage

        fun build(): BatchSearchByCichemIds3Request
    }

    private class Builder : BodyStage, FinalStage {
        private var body: HttkBatchRequest? = null

        constructor()

        constructor(from: BatchSearchByCichemIds3Request) {
            body = from.body
        }

        override fun body(body: HttkBatchRequest): Builder = apply { this.body = body }

        override fun build(): BatchSearchByCichemIds3Request =
            BatchSearchByCichemIds3Request(body = checkNotNull(body) { "body is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is BatchSearchByCichemIds3Request && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "BatchSearchByCichemIds3Request{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
