package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.GridColumnConfigRequest
import java.util.Collections
import java.util.Objects

class CreateColumnsRequest
private constructor(
    /** Unique logical identifier for the parent grid. */
    @get:JvmName("gridKey") val gridKey: String,
    /** Non-empty array of column definitions to create. */
    @get:JvmName("body") val body: List<GridColumnConfigRequest>,
) {

    interface GridKeyStage {
        fun gridKey(gridKey: String): BodyStage
    }

    interface BodyStage {
        fun body(body: List<GridColumnConfigRequest>): FinalStage
    }

    interface FinalStage {
        fun gridKey(gridKey: String): FinalStage

        fun body(body: List<GridColumnConfigRequest>): FinalStage

        fun build(): CreateColumnsRequest
    }

    private class Builder : GridKeyStage, BodyStage, FinalStage {
        private var gridKey: String? = null
        private var body: List<GridColumnConfigRequest>? = null

        constructor()

        constructor(from: CreateColumnsRequest) {
            gridKey = from.gridKey
            body = from.body
        }

        override fun gridKey(gridKey: String): Builder = apply { this.gridKey = gridKey }

        override fun body(body: List<GridColumnConfigRequest>): Builder = apply { this.body = body }

        override fun build(): CreateColumnsRequest =
            CreateColumnsRequest(
                gridKey = checkNotNull(gridKey) { "gridKey is required" },
                body =
                    Collections.unmodifiableList(
                        ArrayList(checkNotNull(body) { "body is required" })
                    ),
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CreateColumnsRequest && gridKey == other.gridKey && body == other.body)

    override fun hashCode(): Int = Objects.hash(gridKey, body)

    override fun toString(): String = "CreateColumnsRequest{gridKey=$gridKey, body=$body}"

    companion object {
        @JvmStatic fun builder(): GridKeyStage = Builder()
    }
}
