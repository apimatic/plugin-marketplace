package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.ReasonCode
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The details for the failed payment of the subscription. */
@Serializable(with = FailedPaymentDetails.Serializer::class)
@KeepGeneratedSerializer
class FailedPaymentDetails
private constructor(
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("amount") @get:JvmName("amount") val amount: Money,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("time") @get:JvmName("time") val time: String,
    /** The reason code for the payment failure. */
    @SerialName("reason_code") @get:JvmName("reasonCode") val reasonCode: ReasonCode? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("next_payment_retry_time")
    @get:JvmName("nextPaymentRetryTime")
    val nextPaymentRetryTime: String? = null,
) : JsonSerializable {

    interface AmountStage {
        fun amount(amount: Money): TimeStage
    }

    interface TimeStage {
        fun time(time: String): FinalStage
    }

    interface FinalStage {
        fun amount(amount: Money): FinalStage

        fun time(time: String): FinalStage

        fun reasonCode(reasonCode: ReasonCode?): FinalStage

        fun nextPaymentRetryTime(nextPaymentRetryTime: String?): FinalStage

        fun build(): FailedPaymentDetails
    }

    private class Builder : AmountStage, TimeStage, FinalStage {
        private var amount: Money? = null
        private var time: String? = null
        private var reasonCode: ReasonCode? = null
        private var nextPaymentRetryTime: String? = null

        constructor()

        constructor(from: FailedPaymentDetails) {
            amount = from.amount
            time = from.time
            reasonCode = from.reasonCode
            nextPaymentRetryTime = from.nextPaymentRetryTime
        }

        override fun amount(amount: Money): Builder = apply { this.amount = amount }

        override fun time(time: String): Builder = apply { this.time = time }

        override fun reasonCode(reasonCode: ReasonCode?): Builder = apply {
            this.reasonCode = reasonCode
        }

        override fun nextPaymentRetryTime(nextPaymentRetryTime: String?): Builder = apply {
            this.nextPaymentRetryTime = nextPaymentRetryTime
        }

        override fun build(): FailedPaymentDetails =
            FailedPaymentDetails(
                amount = checkNotNull(amount) { "amount is required" },
                time = checkNotNull(time) { "time is required" },
                reasonCode = reasonCode,
                nextPaymentRetryTime = nextPaymentRetryTime,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is FailedPaymentDetails &&
                amount == other.amount &&
                time == other.time &&
                reasonCode == other.reasonCode &&
                nextPaymentRetryTime == other.nextPaymentRetryTime)

    override fun hashCode(): Int = Objects.hash(amount, time, reasonCode, nextPaymentRetryTime)

    override fun toString(): String =
        "FailedPaymentDetails{amount=$amount, time=$time, reasonCode=$reasonCode, nextPaymentRetryTime=$nextPaymentRetryTime}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<FailedPaymentDetails>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): AmountStage = Builder()
    }
}
