package com.chemicalinsightsapisciapi.requests

import java.util.Objects

class GetByCichemId5Request
private constructor(
    /** Chemical identifier */
    @get:JvmName("cichemId") val cichemId: String
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun build(): GetByCichemId5Request
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null

        constructor()

        constructor(from: GetByCichemId5Request) {
            cichemId = from.cichemId
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun build(): GetByCichemId5Request =
            GetByCichemId5Request(cichemId = checkNotNull(cichemId) { "cichemId is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is GetByCichemId5Request && cichemId == other.cichemId)

    override fun hashCode(): Int = Objects.hash(cichemId)

    override fun toString(): String = "GetByCichemId5Request{cichemId=$cichemId}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
