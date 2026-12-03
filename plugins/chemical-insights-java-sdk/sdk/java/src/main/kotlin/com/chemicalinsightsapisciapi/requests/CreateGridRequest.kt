package com.chemicalinsightsapisciapi.requests

import com.chemicalinsightsapisciapi.models.GridConfigRequest
import java.util.Objects

class CreateGridRequest
private constructor(
    /** Grid configuration to create. */
    @get:JvmName("body") val body: GridConfigRequest
) {

    interface BodyStage {
        fun body(body: GridConfigRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: GridConfigRequest): FinalStage

        fun build(): CreateGridRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: GridConfigRequest? = null

        constructor()

        constructor(from: CreateGridRequest) {
            body = from.body
        }

        override fun body(body: GridConfigRequest): Builder = apply { this.body = body }

        override fun build(): CreateGridRequest =
            CreateGridRequest(body = checkNotNull(body) { "body is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is CreateGridRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "CreateGridRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
