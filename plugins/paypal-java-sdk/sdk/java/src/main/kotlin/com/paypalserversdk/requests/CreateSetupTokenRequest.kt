package com.paypalserversdk.requests

import com.paypalserversdk.models.SetupTokenRequest
import java.util.Objects

class CreateSetupTokenRequest
private constructor(
    /** The server stores keys for 3 hours. */
    @get:JvmName("payPalRequestId") val payPalRequestId: String?,
    /**
     * Setup Token creation with a instrument type optional financial instrument details and
     * customer_id.
     */
    @get:JvmName("body") val body: SetupTokenRequest,
) {

    interface BodyStage {
        fun body(body: SetupTokenRequest): FinalStage
    }

    interface FinalStage {
        fun payPalRequestId(payPalRequestId: String?): FinalStage

        fun body(body: SetupTokenRequest): FinalStage

        fun build(): CreateSetupTokenRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var payPalRequestId: String? = null
        private var body: SetupTokenRequest? = null

        constructor()

        constructor(from: CreateSetupTokenRequest) {
            payPalRequestId = from.payPalRequestId
            body = from.body
        }

        override fun payPalRequestId(payPalRequestId: String?): Builder = apply {
            this.payPalRequestId = payPalRequestId
        }

        override fun body(body: SetupTokenRequest): Builder = apply { this.body = body }

        override fun build(): CreateSetupTokenRequest =
            CreateSetupTokenRequest(
                payPalRequestId = payPalRequestId,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CreateSetupTokenRequest &&
                payPalRequestId == other.payPalRequestId &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(payPalRequestId, body)

    override fun toString(): String =
        "CreateSetupTokenRequest{payPalRequestId=$payPalRequestId, body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
