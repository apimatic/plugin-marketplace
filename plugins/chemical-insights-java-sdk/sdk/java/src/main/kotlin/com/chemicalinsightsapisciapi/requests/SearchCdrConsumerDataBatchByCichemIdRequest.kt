package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.CdrConsumerDataBatchRequest
import java.util.Objects

class SearchCdrConsumerDataBatchByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: CdrConsumerDataBatchRequest
) {

    interface BodyStage {
        fun body(body: CdrConsumerDataBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: CdrConsumerDataBatchRequest): FinalStage

        fun build(): SearchCdrConsumerDataBatchByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: CdrConsumerDataBatchRequest? = null

        constructor()

        constructor(from: SearchCdrConsumerDataBatchByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: CdrConsumerDataBatchRequest): Builder = apply { this.body = body }

        override fun build(): SearchCdrConsumerDataBatchByCichemIdRequest =
            SearchCdrConsumerDataBatchByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SearchCdrConsumerDataBatchByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "SearchCdrConsumerDataBatchByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
