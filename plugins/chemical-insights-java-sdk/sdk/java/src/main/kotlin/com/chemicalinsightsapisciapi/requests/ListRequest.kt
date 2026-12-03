package com.chemicalinsightsapisciapi.requests

import java.util.Objects

class ListRequest
private constructor(
    /** Maximum records per page (1–10000; default 1000) */
    @get:JvmName("limit") val limit: Int,
    /** Opaque cursor returned by the preceding page */
    @get:JvmName("nextCursor") val nextCursor: String?,
) {

    interface FinalStage {
        fun limit(limit: Int): FinalStage

        fun nextCursor(nextCursor: String?): FinalStage

        fun build(): ListRequest
    }

    private class Builder : FinalStage {
        private var limit: Int = 1000
        private var nextCursor: String? = null

        constructor()

        constructor(from: ListRequest) {
            limit = from.limit
            nextCursor = from.nextCursor
        }

        override fun limit(limit: Int): Builder = apply { this.limit = limit }

        override fun nextCursor(nextCursor: String?): Builder = apply {
            this.nextCursor = nextCursor
        }

        override fun build(): ListRequest = ListRequest(limit = limit, nextCursor = nextCursor)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ListRequest && limit == other.limit && nextCursor == other.nextCursor)

    override fun hashCode(): Int = Objects.hash(limit, nextCursor)

    override fun toString(): String = "ListRequest{limit=$limit, nextCursor=$nextCursor}"

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
