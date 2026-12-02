package com.paypalserversdk.requests

import java.util.Objects

class GetPaymentTokenRequest
private constructor(
    /** ID of the payment token. */
    @get:JvmName("id") val id: String
) {

    interface IdStage {
        fun id(id: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun build(): GetPaymentTokenRequest
    }

    private class Builder : IdStage, FinalStage {
        private var id: String? = null

        constructor()

        constructor(from: GetPaymentTokenRequest) {
            id = from.id
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun build(): GetPaymentTokenRequest =
            GetPaymentTokenRequest(id = checkNotNull(id) { "id is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is GetPaymentTokenRequest && id == other.id)

    override fun hashCode(): Int = Objects.hash(id)

    override fun toString(): String = "GetPaymentTokenRequest{id=$id}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
