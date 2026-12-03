package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.enums.EmissionProjection
import java.util.Objects

class GetPredictedEmissionByCichemIdRequest
private constructor(
    /** Chemical identifier */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Case-insensitive response projection. Values: summary (default), detail,
     * navigator-emission-summary. The uppercase enum name NAVIGATOR_EMISSION_SUMMARY is also
     * accepted.
     */
    @get:JvmName("projection") val projection: EmissionProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: EmissionProjection?): FinalStage

        fun build(): GetPredictedEmissionByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: EmissionProjection? = null

        constructor()

        constructor(from: GetPredictedEmissionByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: EmissionProjection?): Builder = apply {
            this.projection = projection
        }

        override fun build(): GetPredictedEmissionByCichemIdRequest =
            GetPredictedEmissionByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GetPredictedEmissionByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "GetPredictedEmissionByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
