package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.CarcinogenicClassificationBatchByCichemIdRequest
import java.util.Objects

class SearchCarcinogenicClassificationBatchByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: CarcinogenicClassificationBatchByCichemIdRequest
) {

    interface BodyStage {
        fun body(body: CarcinogenicClassificationBatchByCichemIdRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: CarcinogenicClassificationBatchByCichemIdRequest): FinalStage

        fun build(): SearchCarcinogenicClassificationBatchByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: CarcinogenicClassificationBatchByCichemIdRequest? = null

        constructor()

        constructor(from: SearchCarcinogenicClassificationBatchByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: CarcinogenicClassificationBatchByCichemIdRequest): Builder = apply {
            this.body = body
        }

        override fun build(): SearchCarcinogenicClassificationBatchByCichemIdRequest =
            SearchCarcinogenicClassificationBatchByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SearchCarcinogenicClassificationBatchByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String =
        "SearchCarcinogenicClassificationBatchByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
