package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.HtppCategoryBatchRequest
import java.util.Objects

class SearchHtppCategoryBatchByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: HtppCategoryBatchRequest
) {

    interface BodyStage {
        fun body(body: HtppCategoryBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: HtppCategoryBatchRequest): FinalStage

        fun build(): SearchHtppCategoryBatchByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: HtppCategoryBatchRequest? = null

        constructor()

        constructor(from: SearchHtppCategoryBatchByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: HtppCategoryBatchRequest): Builder = apply { this.body = body }

        override fun build(): SearchHtppCategoryBatchByCichemIdRequest =
            SearchHtppCategoryBatchByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is SearchHtppCategoryBatchByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "SearchHtppCategoryBatchByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
