package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.ListPresenceBatchRequest
import java.util.Objects

class SearchListPresenceBatchByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: ListPresenceBatchRequest
) {

    interface BodyStage {
        fun body(body: ListPresenceBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: ListPresenceBatchRequest): FinalStage

        fun build(): SearchListPresenceBatchByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: ListPresenceBatchRequest? = null

        constructor()

        constructor(from: SearchListPresenceBatchByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: ListPresenceBatchRequest): Builder = apply { this.body = body }

        override fun build(): SearchListPresenceBatchByCichemIdRequest =
            SearchListPresenceBatchByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is SearchListPresenceBatchByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "SearchListPresenceBatchByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
