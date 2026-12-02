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
@Serializable(with = CapturePaymentInstruction.Serializer::class)
@KeepGeneratedSerializer
class CapturePaymentInstruction
private constructor(
    /**
     * An array of platform or partner fees, commissions, or brokerage fees that associated with the
     * captured payment.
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

        fun payeeReceivableFxRateId(payeeReceivableFxRateId: String?): FinalStage

        fun build(): CapturePaymentInstruction
    }

    private class Builder : FinalStage {
        private var platformFees: List<PlatformFee>? = null
        private var disbursementMode: DisbursementMode = DisbursementMode.INSTANT
        private var payeeReceivableFxRateId: String? = null

        constructor()

        constructor(from: CapturePaymentInstruction) {
            platformFees = from.platformFees
            disbursementMode = from.disbursementMode
            payeeReceivableFxRateId = from.payeeReceivableFxRateId
        }

        override fun platformFees(platformFees: List<PlatformFee>?): Builder = apply {
            this.platformFees = platformFees
        }

        override fun disbursementMode(disbursementMode: DisbursementMode): Builder = apply {
            this.disbursementMode = disbursementMode
        }

        override fun payeeReceivableFxRateId(payeeReceivableFxRateId: String?): Builder = apply {
            this.payeeReceivableFxRateId = payeeReceivableFxRateId
        }

        override fun build(): CapturePaymentInstruction =
            CapturePaymentInstruction(
                platformFees =
                    platformFees?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                disbursementMode = disbursementMode,
                payeeReceivableFxRateId = payeeReceivableFxRateId,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CapturePaymentInstruction &&
                platformFees == other.platformFees &&
                disbursementMode == other.disbursementMode &&
                payeeReceivableFxRateId == other.payeeReceivableFxRateId)

    override fun hashCode(): Int =
        Objects.hash(platformFees, disbursementMode, payeeReceivableFxRateId)

    override fun toString(): String =
        "CapturePaymentInstruction{platformFees=$platformFees, disbursementMode=$disbursementMode, payeeReceivableFxRateId=$payeeReceivableFxRateId}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<CapturePaymentInstruction>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
