package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.CaptureStatus
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The transaction details. */
@Serializable(with = SubscriptionTransactionDetails.Serializer::class)
@KeepGeneratedSerializer
class SubscriptionTransactionDetails
private constructor(
    /** The status of the captured payment. */
    @SerialName("status") @get:JvmName("status") val status: CaptureStatus? = null,
    /** The PayPal-generated transaction ID. */
    @SerialName("id") @get:JvmName("id") val id: String,
    /** The breakdown details for the amount. Includes the gross, tax, fee, and shipping amounts. */
    @SerialName("amount_with_breakdown")
    @get:JvmName("amountWithBreakdown")
    val amountWithBreakdown: SubscriptionAmountWithBreakdown,
    /** The name of the party. */
    @SerialName("payer_name")
    @get:JvmName("payerName")
    val payerName: SubscriptionPayerName? = null,
    /**
     * The internationalized email address. Note: Up to 64 characters are allowed before and 255
     * characters are allowed after the @ sign. However, the generally accepted maximum length for
     * an email address is 254 characters. The pattern verifies that an unquoted @ sign exists.
     */
    @SerialName("payer_email") @get:JvmName("payerEmail") val payerEmail: String? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("time") @get:JvmName("time") val time: String,
) : JsonSerializable {

    interface IdStage {
        fun id(id: String): AmountWithBreakdownStage
    }

    interface AmountWithBreakdownStage {
        fun amountWithBreakdown(amountWithBreakdown: SubscriptionAmountWithBreakdown): TimeStage
    }

    interface TimeStage {
        fun time(time: String): FinalStage
    }

    interface FinalStage {
        fun status(status: CaptureStatus?): FinalStage

        fun id(id: String): FinalStage

        fun amountWithBreakdown(amountWithBreakdown: SubscriptionAmountWithBreakdown): FinalStage

        fun payerName(payerName: SubscriptionPayerName?): FinalStage

        fun payerEmail(payerEmail: String?): FinalStage

        fun time(time: String): FinalStage

        fun build(): SubscriptionTransactionDetails
    }

    private class Builder : IdStage, AmountWithBreakdownStage, TimeStage, FinalStage {
        private var status: CaptureStatus? = null
        private var id: String? = null
        private var amountWithBreakdown: SubscriptionAmountWithBreakdown? = null
        private var payerName: SubscriptionPayerName? = null
        private var payerEmail: String? = null
        private var time: String? = null

        constructor()

        constructor(from: SubscriptionTransactionDetails) {
            status = from.status
            id = from.id
            amountWithBreakdown = from.amountWithBreakdown
            payerName = from.payerName
            payerEmail = from.payerEmail
            time = from.time
        }

        override fun status(status: CaptureStatus?): Builder = apply { this.status = status }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun amountWithBreakdown(
            amountWithBreakdown: SubscriptionAmountWithBreakdown
        ): Builder = apply { this.amountWithBreakdown = amountWithBreakdown }

        override fun payerName(payerName: SubscriptionPayerName?): Builder = apply {
            this.payerName = payerName
        }

        override fun payerEmail(payerEmail: String?): Builder = apply {
            this.payerEmail = payerEmail
        }

        override fun time(time: String): Builder = apply { this.time = time }

        override fun build(): SubscriptionTransactionDetails =
            SubscriptionTransactionDetails(
                status = status,
                id = checkNotNull(id) { "id is required" },
                amountWithBreakdown =
                    checkNotNull(amountWithBreakdown) { "amountWithBreakdown is required" },
                payerName = payerName,
                payerEmail = payerEmail,
                time = checkNotNull(time) { "time is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SubscriptionTransactionDetails &&
                status == other.status &&
                id == other.id &&
                amountWithBreakdown == other.amountWithBreakdown &&
                payerName == other.payerName &&
                payerEmail == other.payerEmail &&
                time == other.time)

    override fun hashCode(): Int =
        Objects.hash(status, id, amountWithBreakdown, payerName, payerEmail, time)

    override fun toString(): String =
        "SubscriptionTransactionDetails{status=$status, id=$id, amountWithBreakdown=$amountWithBreakdown, payerName=$payerName, payerEmail=$payerEmail, time=$time}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SubscriptionTransactionDetails>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
