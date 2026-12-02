package com.paypalserversdk.requests

import java.util.Objects

class ListSubscriptionTransactionsRequest
private constructor(
    /** The ID of the subscription. */
    @get:JvmName("id") val id: String,
    /** The start time of the range of transactions to list. */
    @get:JvmName("startTime") val startTime: String,
    /** The end time of the range of transactions to list. */
    @get:JvmName("endTime") val endTime: String,
) {

    interface IdStage {
        fun id(id: String): StartTimeStage
    }

    interface StartTimeStage {
        fun startTime(startTime: String): EndTimeStage
    }

    interface EndTimeStage {
        fun endTime(endTime: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun startTime(startTime: String): FinalStage

        fun endTime(endTime: String): FinalStage

        fun build(): ListSubscriptionTransactionsRequest
    }

    private class Builder : IdStage, StartTimeStage, EndTimeStage, FinalStage {
        private var id: String? = null
        private var startTime: String? = null
        private var endTime: String? = null

        constructor()

        constructor(from: ListSubscriptionTransactionsRequest) {
            id = from.id
            startTime = from.startTime
            endTime = from.endTime
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun startTime(startTime: String): Builder = apply { this.startTime = startTime }

        override fun endTime(endTime: String): Builder = apply { this.endTime = endTime }

        override fun build(): ListSubscriptionTransactionsRequest =
            ListSubscriptionTransactionsRequest(
                id = checkNotNull(id) { "id is required" },
                startTime = checkNotNull(startTime) { "startTime is required" },
                endTime = checkNotNull(endTime) { "endTime is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ListSubscriptionTransactionsRequest &&
                id == other.id &&
                startTime == other.startTime &&
                endTime == other.endTime)

    override fun hashCode(): Int = Objects.hash(id, startTime, endTime)

    override fun toString(): String =
        "ListSubscriptionTransactionsRequest{id=$id, startTime=$startTime, endTime=$endTime}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
