package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.DisputeCategory
import com.paypalserversdk.models.enums.SellerProtectionStatus
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * The level of protection offered as defined by
 * [PayPal Seller Protection for Merchants](https://www.paypal.com/us/webapps/mpp/security/seller-protection).
 */
@Serializable(with = SellerProtection.Serializer::class)
@KeepGeneratedSerializer
class SellerProtection
private constructor(
    /**
     * Indicates whether the transaction is eligible for seller protection. For information, see
     * [PayPal Seller Protection for Merchants](https://www.paypal.com/us/webapps/mpp/security/seller-protection).
     */
    @SerialName("status") @get:JvmName("status") val status: SellerProtectionStatus? = null,
    /** An array of conditions that are covered for the transaction. */
    @SerialName("dispute_categories")
    @get:JvmName("disputeCategories")
    val disputeCategories: List<DisputeCategory>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun status(status: SellerProtectionStatus?): FinalStage

        fun disputeCategories(disputeCategories: List<DisputeCategory>?): FinalStage

        fun build(): SellerProtection
    }

    private class Builder : FinalStage {
        private var status: SellerProtectionStatus? = null
        private var disputeCategories: List<DisputeCategory>? = null

        constructor()

        constructor(from: SellerProtection) {
            status = from.status
            disputeCategories = from.disputeCategories
        }

        override fun status(status: SellerProtectionStatus?): Builder = apply {
            this.status = status
        }

        override fun disputeCategories(disputeCategories: List<DisputeCategory>?): Builder = apply {
            this.disputeCategories = disputeCategories
        }

        override fun build(): SellerProtection =
            SellerProtection(
                status = status,
                disputeCategories =
                    disputeCategories?.let { items ->
                        Collections.unmodifiableList(ArrayList(items))
                    },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SellerProtection &&
                status == other.status &&
                disputeCategories == other.disputeCategories)

    override fun hashCode(): Int = Objects.hash(status, disputeCategories)

    override fun toString(): String =
        "SellerProtection{status=$status, disputeCategories=$disputeCategories}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<SellerProtection>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
