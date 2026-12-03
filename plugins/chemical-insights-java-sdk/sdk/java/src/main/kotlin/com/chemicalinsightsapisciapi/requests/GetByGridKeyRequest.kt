package com.chemicalinsightsapisciapi.requests

import java.util.Objects

class GetByGridKeyRequest
private constructor(
    /** Unique logical identifier for the grid (ui_grid.grid_key). */
    @get:JvmName("gridKey") val gridKey: String
) {

    interface GridKeyStage {
        fun gridKey(gridKey: String): FinalStage
    }

    interface FinalStage {
        fun gridKey(gridKey: String): FinalStage

        fun build(): GetByGridKeyRequest
    }

    private class Builder : GridKeyStage, FinalStage {
        private var gridKey: String? = null

        constructor()

        constructor(from: GetByGridKeyRequest) {
            gridKey = from.gridKey
        }

        override fun gridKey(gridKey: String): Builder = apply { this.gridKey = gridKey }

        override fun build(): GetByGridKeyRequest =
            GetByGridKeyRequest(gridKey = checkNotNull(gridKey) { "gridKey is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is GetByGridKeyRequest && gridKey == other.gridKey)

    override fun hashCode(): Int = Objects.hash(gridKey)

    override fun toString(): String = "GetByGridKeyRequest{gridKey=$gridKey}"

    companion object {
        @JvmStatic fun builder(): GridKeyStage = Builder()
    }
}
