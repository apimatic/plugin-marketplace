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
 * The billing details for the subscription. If the subscription was or is active, these fields are
 * populated.
 */
@Serializable(with = SubscriptionBillingInformation.Serializer::class)
@KeepGeneratedSerializer
class SubscriptionBillingInformation
private constructor(
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("outstanding_balance")
    @get:JvmName("outstandingBalance")
    val outstandingBalance: Money,
    /** The trial and regular billing executions. */
    @SerialName("cycle_executions")
    @get:JvmName("cycleExecutions")
    val cycleExecutions: List<CycleExecution>? = null,
    /** The details for the last payment. */
    @SerialName("last_payment")
    @get:JvmName("lastPayment")
    val lastPayment: LastPaymentDetails? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("next_billing_time")
    @get:JvmName("nextBillingTime")
    val nextBillingTime: String? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("final_payment_time")
    @get:JvmName("finalPaymentTime")
    val finalPaymentTime: String? = null,
    /**
     * The number of consecutive payment failures. Resets to `0` after a successful payment. If this
     * reaches the `payment_failure_threshold` value, the subscription updates to the `SUSPENDED`
     * state.
     */
    @SerialName("failed_payments_count")
    @get:JvmName("failedPaymentsCount")
    val failedPaymentsCount: Int,
    /** The details for the failed payment of the subscription. */
    @SerialName("last_failed_payment")
    @get:JvmName("lastFailedPayment")
    val lastFailedPayment: FailedPaymentDetails? = null,
) : JsonSerializable {

    interface OutstandingBalanceStage {
        fun outstandingBalance(outstandingBalance: Money): FailedPaymentsCountStage
    }

    interface FailedPaymentsCountStage {
        fun failedPaymentsCount(failedPaymentsCount: Int): FinalStage
    }

    interface FinalStage {
        fun outstandingBalance(outstandingBalance: Money): FinalStage

        fun cycleExecutions(cycleExecutions: List<CycleExecution>?): FinalStage

        fun lastPayment(lastPayment: LastPaymentDetails?): FinalStage

        fun nextBillingTime(nextBillingTime: String?): FinalStage

        fun finalPaymentTime(finalPaymentTime: String?): FinalStage

        fun failedPaymentsCount(failedPaymentsCount: Int): FinalStage

        fun lastFailedPayment(lastFailedPayment: FailedPaymentDetails?): FinalStage

        fun build(): SubscriptionBillingInformation
    }

    private class Builder : OutstandingBalanceStage, FailedPaymentsCountStage, FinalStage {
        private var outstandingBalance: Money? = null
        private var cycleExecutions: List<CycleExecution>? = null
        private var lastPayment: LastPaymentDetails? = null
        private var nextBillingTime: String? = null
        private var finalPaymentTime: String? = null
        private var failedPaymentsCount: Int? = null
        private var lastFailedPayment: FailedPaymentDetails? = null

        constructor()

        constructor(from: SubscriptionBillingInformation) {
            outstandingBalance = from.outstandingBalance
            cycleExecutions = from.cycleExecutions
            lastPayment = from.lastPayment
            nextBillingTime = from.nextBillingTime
            finalPaymentTime = from.finalPaymentTime
            failedPaymentsCount = from.failedPaymentsCount
            lastFailedPayment = from.lastFailedPayment
        }

        override fun outstandingBalance(outstandingBalance: Money): Builder = apply {
            this.outstandingBalance = outstandingBalance
        }

        override fun cycleExecutions(cycleExecutions: List<CycleExecution>?): Builder = apply {
            this.cycleExecutions = cycleExecutions
        }

        override fun lastPayment(lastPayment: LastPaymentDetails?): Builder = apply {
            this.lastPayment = lastPayment
        }

        override fun nextBillingTime(nextBillingTime: String?): Builder = apply {
            this.nextBillingTime = nextBillingTime
        }

        override fun finalPaymentTime(finalPaymentTime: String?): Builder = apply {
            this.finalPaymentTime = finalPaymentTime
        }

        override fun failedPaymentsCount(failedPaymentsCount: Int): Builder = apply {
            this.failedPaymentsCount = failedPaymentsCount
        }

        override fun lastFailedPayment(lastFailedPayment: FailedPaymentDetails?): Builder = apply {
            this.lastFailedPayment = lastFailedPayment
        }

        override fun build(): SubscriptionBillingInformation =
            SubscriptionBillingInformation(
                outstandingBalance =
                    checkNotNull(outstandingBalance) { "outstandingBalance is required" },
                cycleExecutions =
                    cycleExecutions?.let { items ->
                        Collections.unmodifiableList(ArrayList(items))
                    },
                lastPayment = lastPayment,
                nextBillingTime = nextBillingTime,
                finalPaymentTime = finalPaymentTime,
                failedPaymentsCount =
                    checkNotNull(failedPaymentsCount) { "failedPaymentsCount is required" },
                lastFailedPayment = lastFailedPayment,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SubscriptionBillingInformation &&
                outstandingBalance == other.outstandingBalance &&
                cycleExecutions == other.cycleExecutions &&
                lastPayment == other.lastPayment &&
                nextBillingTime == other.nextBillingTime &&
                finalPaymentTime == other.finalPaymentTime &&
                failedPaymentsCount == other.failedPaymentsCount &&
                lastFailedPayment == other.lastFailedPayment)

    override fun hashCode(): Int =
        Objects.hash(
            outstandingBalance,
            cycleExecutions,
            lastPayment,
            nextBillingTime,
            finalPaymentTime,
            failedPaymentsCount,
            lastFailedPayment,
        )

    override fun toString(): String =
        "SubscriptionBillingInformation{outstandingBalance=$outstandingBalance, cycleExecutions=$cycleExecutions, lastPayment=$lastPayment, nextBillingTime=$nextBillingTime, finalPaymentTime=$finalPaymentTime, failedPaymentsCount=$failedPaymentsCount, lastFailedPayment=$lastFailedPayment}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<SubscriptionBillingInformation>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): OutstandingBalanceStage = Builder()
    }
}
