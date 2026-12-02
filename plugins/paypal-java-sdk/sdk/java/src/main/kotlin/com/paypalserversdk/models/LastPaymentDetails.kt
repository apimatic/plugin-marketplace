package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable(with = LastPaymentDetails.Serializer::class)
@KeepGeneratedSerializer
class LastPaymentDetails
private constructor(
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("amount") @get:JvmName("amount") val amount: Money? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("time") @get:JvmName("time") val time: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun amount(amount: Money?): FinalStage

        fun time(time: String?): FinalStage

        fun build(): LastPaymentDetails
    }

    private class Builder : FinalStage {
        private var amount: Money? = null
        private var time: String? = null

        constructor()

        constructor(from: LastPaymentDetails) {
            amount = from.amount
            time = from.time
        }

        override fun amount(amount: Money?): Builder = apply { this.amount = amount }

        override fun time(time: String?): Builder = apply { this.time = time }

        override fun build(): LastPaymentDetails = LastPaymentDetails(amount = amount, time = time)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is LastPaymentDetails && amount == other.amount && time == other.time)

    override fun hashCode(): Int = Objects.hash(amount, time)

    override fun toString(): String = "LastPaymentDetails{amount=$amount, time=$time}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<LastPaymentDetails>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
