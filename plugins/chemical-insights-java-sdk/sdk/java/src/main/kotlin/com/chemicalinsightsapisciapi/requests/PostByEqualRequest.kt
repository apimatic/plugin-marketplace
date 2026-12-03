package com.chemicalinsightsapisciapi.requests

import java.util.Objects

class PostByEqualRequest
private constructor(
    /** One complete search term per line; UTF-8 plain text */
    @get:JvmName("body") val body: String
) {

    interface BodyStage {
        fun body(body: String): FinalStage
    }

    interface FinalStage {
        fun body(body: String): FinalStage

        fun build(): PostByEqualRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: String? = null

        constructor()

        constructor(from: PostByEqualRequest) {
            body = from.body
        }

        override fun body(body: String): Builder = apply { this.body = body }

        override fun build(): PostByEqualRequest =
            PostByEqualRequest(body = checkNotNull(body) { "body is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is PostByEqualRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "PostByEqualRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
