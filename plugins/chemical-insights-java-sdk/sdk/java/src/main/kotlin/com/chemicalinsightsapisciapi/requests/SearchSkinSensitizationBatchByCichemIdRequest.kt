package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.SkinSensitizationByCichemIdBatchRequest
import java.util.Objects

class SearchSkinSensitizationBatchByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: SkinSensitizationByCichemIdBatchRequest
) {

    interface BodyStage {
        fun body(body: SkinSensitizationByCichemIdBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: SkinSensitizationByCichemIdBatchRequest): FinalStage

        fun build(): SearchSkinSensitizationBatchByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: SkinSensitizationByCichemIdBatchRequest? = null

        constructor()

        constructor(from: SearchSkinSensitizationBatchByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: SkinSensitizationByCichemIdBatchRequest): Builder = apply {
            this.body = body
        }

        override fun build(): SearchSkinSensitizationBatchByCichemIdRequest =
            SearchSkinSensitizationBatchByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SearchSkinSensitizationBatchByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "SearchSkinSensitizationBatchByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
