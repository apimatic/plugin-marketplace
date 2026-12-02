package com.paypalserversdk.requests

import java.util.Objects

class DeletePaymentTokenRequest
private constructor(
    /** ID of the payment token. */
    @get:JvmName("id") val id: String
) {

    interface IdStage {
        fun id(id: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun build(): DeletePaymentTokenRequest
    }

    private class Builder : IdStage, FinalStage {
        private var id: String? = null

        constructor()

        constructor(from: DeletePaymentTokenRequest) {
            id = from.id
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun build(): DeletePaymentTokenRequest =
            DeletePaymentTokenRequest(id = checkNotNull(id) { "id is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is DeletePaymentTokenRequest && id == other.id)

    override fun hashCode(): Int = Objects.hash(id)

    override fun toString(): String = "DeletePaymentTokenRequest{id=$id}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
