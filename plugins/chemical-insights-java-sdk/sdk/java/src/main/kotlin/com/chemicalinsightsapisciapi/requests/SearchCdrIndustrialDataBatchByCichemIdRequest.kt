package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.CdrIndustrialDataBatchRequest
import java.util.Objects

class SearchCdrIndustrialDataBatchByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: CdrIndustrialDataBatchRequest
) {

    interface BodyStage {
        fun body(body: CdrIndustrialDataBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: CdrIndustrialDataBatchRequest): FinalStage

        fun build(): SearchCdrIndustrialDataBatchByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: CdrIndustrialDataBatchRequest? = null

        constructor()

        constructor(from: SearchCdrIndustrialDataBatchByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: CdrIndustrialDataBatchRequest): Builder = apply { this.body = body }

        override fun build(): SearchCdrIndustrialDataBatchByCichemIdRequest =
            SearchCdrIndustrialDataBatchByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SearchCdrIndustrialDataBatchByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "SearchCdrIndustrialDataBatchByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
