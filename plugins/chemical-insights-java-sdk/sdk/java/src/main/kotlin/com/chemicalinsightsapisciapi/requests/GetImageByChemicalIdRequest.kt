package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.enums.ImageType
import java.util.Objects

class GetImageByChemicalIdRequest
private constructor(
    /** Chemical Insights Chemical id */
    @get:JvmName("cichemId") val cichemId: String,
    /** Case-insensitive image type. Allowed values: png, svg. */
    @get:JvmName("type") val type: ImageType?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun type(type: ImageType?): FinalStage

        fun build(): GetImageByChemicalIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var type: ImageType? = null

        constructor()

        constructor(from: GetImageByChemicalIdRequest) {
            cichemId = from.cichemId
            type = from.type
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun type(type: ImageType?): Builder = apply { this.type = type }

        override fun build(): GetImageByChemicalIdRequest =
            GetImageByChemicalIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                type = type,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GetImageByChemicalIdRequest &&
                cichemId == other.cichemId &&
                type == other.type)

    override fun hashCode(): Int = Objects.hash(cichemId, type)

    override fun toString(): String = "GetImageByChemicalIdRequest{cichemId=$cichemId, type=$type}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
