package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.ProductCategoryBatchRequest
import java.util.Objects

class SearchProductCategoriesBatchByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: ProductCategoryBatchRequest
) {

    interface BodyStage {
        fun body(body: ProductCategoryBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: ProductCategoryBatchRequest): FinalStage

        fun build(): SearchProductCategoriesBatchByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: ProductCategoryBatchRequest? = null

        constructor()

        constructor(from: SearchProductCategoriesBatchByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: ProductCategoryBatchRequest): Builder = apply { this.body = body }

        override fun build(): SearchProductCategoriesBatchByCichemIdRequest =
            SearchProductCategoriesBatchByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SearchProductCategoriesBatchByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "SearchProductCategoriesBatchByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
