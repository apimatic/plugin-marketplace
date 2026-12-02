package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.SetupFeeFailureAction
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The payment preferences for a subscription. */
@Serializable(with = PaymentPreferences.Serializer::class)
@KeepGeneratedSerializer
class PaymentPreferences
private constructor(
    /** Indicates whether to automatically bill the outstanding amount in the next billing cycle. */
    @SerialName("auto_bill_outstanding")
    @EncodeDefault
    @get:JvmName("autoBillOutstanding")
    val autoBillOutstanding: Boolean = true,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("setup_fee") @get:JvmName("setupFee") val setupFee: Money? = null,
    /** The action to take on the subscription if the initial payment for the setup fails. */
    @SerialName("setup_fee_failure_action")
    @EncodeDefault
    @get:JvmName("setupFeeFailureAction")
    val setupFeeFailureAction: SetupFeeFailureAction = SetupFeeFailureAction.CANCEL,
    /**
     * The maximum number of payment failures before a subscription is suspended. For example, if
     * `payment_failure_threshold` is `2`, the subscription automatically updates to the `SUSPEND`
     * state if two consecutive payments fail.
     */
    @SerialName("payment_failure_threshold")
    @EncodeDefault
    @get:JvmName("paymentFailureThreshold")
    val paymentFailureThreshold: Int = 0,
) : JsonSerializable {

    interface FinalStage {
        fun autoBillOutstanding(autoBillOutstanding: Boolean): FinalStage

        fun setupFee(setupFee: Money?): FinalStage

        fun setupFeeFailureAction(setupFeeFailureAction: SetupFeeFailureAction): FinalStage

        fun paymentFailureThreshold(paymentFailureThreshold: Int): FinalStage

        fun build(): PaymentPreferences
    }

    private class Builder : FinalStage {
        private var autoBillOutstanding: Boolean = true
        private var setupFee: Money? = null
        private var setupFeeFailureAction: SetupFeeFailureAction = SetupFeeFailureAction.CANCEL
        private var paymentFailureThreshold: Int = 0

        constructor()

        constructor(from: PaymentPreferences) {
            autoBillOutstanding = from.autoBillOutstanding
            setupFee = from.setupFee
            setupFeeFailureAction = from.setupFeeFailureAction
            paymentFailureThreshold = from.paymentFailureThreshold
        }

        override fun autoBillOutstanding(autoBillOutstanding: Boolean): Builder = apply {
            this.autoBillOutstanding = autoBillOutstanding
        }

        override fun setupFee(setupFee: Money?): Builder = apply { this.setupFee = setupFee }

        override fun setupFeeFailureAction(setupFeeFailureAction: SetupFeeFailureAction): Builder =
            apply {
                this.setupFeeFailureAction = setupFeeFailureAction
            }

        override fun paymentFailureThreshold(paymentFailureThreshold: Int): Builder = apply {
            this.paymentFailureThreshold = paymentFailureThreshold
        }

        override fun build(): PaymentPreferences =
            PaymentPreferences(
                autoBillOutstanding = autoBillOutstanding,
                setupFee = setupFee,
                setupFeeFailureAction = setupFeeFailureAction,
                paymentFailureThreshold = paymentFailureThreshold,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PaymentPreferences &&
                autoBillOutstanding == other.autoBillOutstanding &&
                setupFee == other.setupFee &&
                setupFeeFailureAction == other.setupFeeFailureAction &&
                paymentFailureThreshold == other.paymentFailureThreshold)

    override fun hashCode(): Int =
        Objects.hash(autoBillOutstanding, setupFee, setupFeeFailureAction, paymentFailureThreshold)

    override fun toString(): String =
        "PaymentPreferences{autoBillOutstanding=$autoBillOutstanding, setupFee=$setupFee, setupFeeFailureAction=$setupFeeFailureAction, paymentFailureThreshold=$paymentFailureThreshold}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PaymentPreferences>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
