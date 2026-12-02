package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * The collection of payments, or transactions, for a purchase unit in an order. For example,
 * authorized payments, captured payments, and refunds.
 */
@Serializable(with = PaymentCollection.Serializer::class)
@KeepGeneratedSerializer
class PaymentCollection
private constructor(
    /**
     * An array of authorized payments for a purchase unit. A purchase unit can have zero or more
     * authorized payments.
     */
    @SerialName("authorizations")
    @get:JvmName("authorizations")
    val authorizations: List<AuthorizationWithAdditionalData>? = null,
    /**
     * An array of captured payments for a purchase unit. A purchase unit can have zero or more
     * captured payments.
     */
    @SerialName("captures") @get:JvmName("captures") val captures: List<OrdersCapture>? = null,
    /** An array of refunds for a purchase unit. A purchase unit can have zero or more refunds. */
    @SerialName("refunds") @get:JvmName("refunds") val refunds: List<Refund>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun authorizations(authorizations: List<AuthorizationWithAdditionalData>?): FinalStage

        fun captures(captures: List<OrdersCapture>?): FinalStage

        fun refunds(refunds: List<Refund>?): FinalStage

        fun build(): PaymentCollection
    }

    private class Builder : FinalStage {
        private var authorizations: List<AuthorizationWithAdditionalData>? = null
        private var captures: List<OrdersCapture>? = null
        private var refunds: List<Refund>? = null

        constructor()

        constructor(from: PaymentCollection) {
            authorizations = from.authorizations
            captures = from.captures
            refunds = from.refunds
        }

        override fun authorizations(
            authorizations: List<AuthorizationWithAdditionalData>?
        ): Builder = apply { this.authorizations = authorizations }

        override fun captures(captures: List<OrdersCapture>?): Builder = apply {
            this.captures = captures
        }

        override fun refunds(refunds: List<Refund>?): Builder = apply { this.refunds = refunds }

        override fun build(): PaymentCollection =
            PaymentCollection(
                authorizations =
                    authorizations?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                captures =
                    captures?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                refunds = refunds?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PaymentCollection &&
                authorizations == other.authorizations &&
                captures == other.captures &&
                refunds == other.refunds)

    override fun hashCode(): Int = Objects.hash(authorizations, captures, refunds)

    override fun toString(): String =
        "PaymentCollection{authorizations=$authorizations, captures=$captures, refunds=$refunds}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<PaymentCollection>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
