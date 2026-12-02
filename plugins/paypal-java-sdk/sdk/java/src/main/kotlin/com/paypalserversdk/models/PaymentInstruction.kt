package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.DisbursementMode
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Any additional payment instructions to be consider during payment processing. This processing
 * instruction is applicable for Capturing an order or Authorizing an Order.
 */
@Serializable(with = PaymentInstruction.Serializer::class)
@KeepGeneratedSerializer
class PaymentInstruction
private constructor(
    /**
     * An array of various fees, commissions, tips, or donations. This field is only applicable to
     * merchants that been enabled for PayPal Complete Payments Platform for Marketplaces and
     * Platforms capability.
     */
    @SerialName("platform_fees")
    @get:JvmName("platformFees")
    val platformFees: List<PlatformFee>? = null,
    /** The funds that are held on behalf of the merchant. */
    @SerialName("disbursement_mode")
    @EncodeDefault
    @get:JvmName("disbursementMode")
    val disbursementMode: DisbursementMode = DisbursementMode.INSTANT,
    /**
     * This field is only enabled for selected merchants/partners to use and provides the ability to
     * trigger a specific pricing rate/plan for a payment transaction. The list of eligible
     * 'payee_pricing_tier_id' would be provided to you by your Account Manager. Specifying values
     * other than the one provided to you by your account manager would result in an error.
     */
    @SerialName("payee_pricing_tier_id")
    @get:JvmName("payeePricingTierId")
    val payeePricingTierId: String? = null,
    /**
     * FX identifier generated returned by PayPal to be used for payment processing in order to
     * honor FX rate (for eligible integrations) to be used when amount is settled/received into the
     * payee account.
     */
    @SerialName("payee_receivable_fx_rate_id")
    @get:JvmName("payeeReceivableFxRateId")
    val payeeReceivableFxRateId: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun platformFees(platformFees: List<PlatformFee>?): FinalStage

        fun disbursementMode(disbursementMode: DisbursementMode): FinalStage

        fun payeePricingTierId(payeePricingTierId: String?): FinalStage

        fun payeeReceivableFxRateId(payeeReceivableFxRateId: String?): FinalStage

        fun build(): PaymentInstruction
    }

    private class Builder : FinalStage {
        private var platformFees: List<PlatformFee>? = null
        private var disbursementMode: DisbursementMode = DisbursementMode.INSTANT
        private var payeePricingTierId: String? = null
        private var payeeReceivableFxRateId: String? = null

        constructor()

        constructor(from: PaymentInstruction) {
            platformFees = from.platformFees
            disbursementMode = from.disbursementMode
            payeePricingTierId = from.payeePricingTierId
            payeeReceivableFxRateId = from.payeeReceivableFxRateId
        }

        override fun platformFees(platformFees: List<PlatformFee>?): Builder = apply {
            this.platformFees = platformFees
        }

        override fun disbursementMode(disbursementMode: DisbursementMode): Builder = apply {
            this.disbursementMode = disbursementMode
        }

        override fun payeePricingTierId(payeePricingTierId: String?): Builder = apply {
            this.payeePricingTierId = payeePricingTierId
        }

        override fun payeeReceivableFxRateId(payeeReceivableFxRateId: String?): Builder = apply {
            this.payeeReceivableFxRateId = payeeReceivableFxRateId
        }

        override fun build(): PaymentInstruction =
            PaymentInstruction(
                platformFees =
                    platformFees?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                disbursementMode = disbursementMode,
                payeePricingTierId = payeePricingTierId,
                payeeReceivableFxRateId = payeeReceivableFxRateId,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PaymentInstruction &&
                platformFees == other.platformFees &&
                disbursementMode == other.disbursementMode &&
                payeePricingTierId == other.payeePricingTierId &&
                payeeReceivableFxRateId == other.payeeReceivableFxRateId)

    override fun hashCode(): Int =
        Objects.hash(platformFees, disbursementMode, payeePricingTierId, payeeReceivableFxRateId)

    override fun toString(): String =
        "PaymentInstruction{platformFees=$platformFees, disbursementMode=$disbursementMode, payeePricingTierId=$payeePricingTierId, payeeReceivableFxRateId=$payeeReceivableFxRateId}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<PaymentInstruction>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
