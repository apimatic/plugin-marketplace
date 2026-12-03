package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.InvivoBatchRequest
import java.util.Objects

class BatchSearchByCichemIds1Request
private constructor(
    /** Batch search request with CiChem IDs */
    @get:JvmName("body") val body: InvivoBatchRequest
) {

    interface BodyStage {
        fun body(body: InvivoBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: InvivoBatchRequest): FinalStage

        fun build(): BatchSearchByCichemIds1Request
    }

    private class Builder : BodyStage, FinalStage {
        private var body: InvivoBatchRequest? = null

        constructor()

        constructor(from: BatchSearchByCichemIds1Request) {
            body = from.body
        }

        override fun body(body: InvivoBatchRequest): Builder = apply { this.body = body }

        override fun build(): BatchSearchByCichemIds1Request =
            BatchSearchByCichemIds1Request(body = checkNotNull(body) { "body is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is BatchSearchByCichemIds1Request && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "BatchSearchByCichemIds1Request{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
