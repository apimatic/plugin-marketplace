package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.enums.ProductionUseProjection
import java.util.Objects

class GetProductionUseByCichemIdRequest
private constructor(
    /** Chemical identifier */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Case-insensitive response projection. Values: summary (default), detail,
     * navigator-emission-summary, navigator-prod-vol. The uppercase enum names
     * NAVIGATOR_EMISSION_SUMMARY and NAVIGATOR_PROD_VOL are also accepted.
     */
    @get:JvmName("projection") val projection: ProductionUseProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: ProductionUseProjection?): FinalStage

        fun build(): GetProductionUseByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: ProductionUseProjection? = null

        constructor()

        constructor(from: GetProductionUseByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: ProductionUseProjection?): Builder = apply {
            this.projection = projection
        }

        override fun build(): GetProductionUseByCichemIdRequest =
            GetProductionUseByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GetProductionUseByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "GetProductionUseByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
