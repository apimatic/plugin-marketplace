package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.InvitrotkBatchRequest
import java.util.Objects

class BatchSearchByCichemIds2Request
private constructor(
    /** Batch search request with CiChem IDs */
    @get:JvmName("body") val body: InvitrotkBatchRequest
) {

    interface BodyStage {
        fun body(body: InvitrotkBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: InvitrotkBatchRequest): FinalStage

        fun build(): BatchSearchByCichemIds2Request
    }

    private class Builder : BodyStage, FinalStage {
        private var body: InvitrotkBatchRequest? = null

        constructor()

        constructor(from: BatchSearchByCichemIds2Request) {
            body = from.body
        }

        override fun body(body: InvitrotkBatchRequest): Builder = apply { this.body = body }

        override fun build(): BatchSearchByCichemIds2Request =
            BatchSearchByCichemIds2Request(body = checkNotNull(body) { "body is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is BatchSearchByCichemIds2Request && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "BatchSearchByCichemIds2Request{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
