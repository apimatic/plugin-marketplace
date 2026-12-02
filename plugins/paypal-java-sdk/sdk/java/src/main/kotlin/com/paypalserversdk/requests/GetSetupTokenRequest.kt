package com.paypalserversdk.requests

import java.util.Objects

class GetSetupTokenRequest
private constructor(
    /** ID of the setup token. */
    @get:JvmName("id") val id: String
) {

    interface IdStage {
        fun id(id: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun build(): GetSetupTokenRequest
    }

    private class Builder : IdStage, FinalStage {
        private var id: String? = null

        constructor()

        constructor(from: GetSetupTokenRequest) {
            id = from.id
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun build(): GetSetupTokenRequest =
            GetSetupTokenRequest(id = checkNotNull(id) { "id is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is GetSetupTokenRequest && id == other.id)

    override fun hashCode(): Int = Objects.hash(id)

    override fun toString(): String = "GetSetupTokenRequest{id=$id}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
