package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.TenureTypeOrders
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * The billing cycle providing details of the billing frequency, amount, duration and if the billing
 * cycle is a free, discounted or regular billing cycle. The sequence of the billing cycle will be
 * in the following order - free trial billing cycle(s), discounted trial billing cycle(s), regular
 * billing cycle(s).
 */
@Serializable(with = BillingCycle.Serializer::class)
@KeepGeneratedSerializer
class BillingCycle
private constructor(
    /**
     * The tenure type of the billing cycle identifies if the billing cycle is a trial(free or
     * discounted) or regular billing cycle.
     */
    @SerialName("tenure_type") @get:JvmName("tenureType") val tenureType: TenureTypeOrders,
    /** The pricing scheme details. */
    @SerialName("pricing_scheme")
    @get:JvmName("pricingScheme")
    val pricingScheme: PricingScheme? = null,
    /**
     * The number of times this billing cycle gets executed. Trial billing cycles can only be
     * executed a finite number of times (value between 1 and 999 for total_cycles). Regular billing
     * cycles can be executed infinite times (value of 0 for total_cycles) or a finite number of
     * times (value between 1 and 999 for total_cycles).
     */
    @SerialName("total_cycles") @EncodeDefault @get:JvmName("totalCycles") val totalCycles: Int = 1,
    /**
     * The order in which this cycle is to run among other billing cycles. For example, a trial
     * billing cycle has a `sequence` of `1` while a regular billing cycle has a `sequence` of `2`,
     * so that trial cycle runs before the regular cycle.
     */
    @SerialName("sequence") @EncodeDefault @get:JvmName("sequence") val sequence: Int = 1,
    /**
     * The stand-alone date, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). To
     * represent special legal values, such as a date of birth, you should use dates with no
     * associated time or time-zone data. Whenever possible, use the standard `date_time` type. This
     * regular expression does not validate all dates. For example, February 31 is valid and nothing
     * is known about leap years.
     */
    @SerialName("start_date") @get:JvmName("startDate") val startDate: String? = null,
) : JsonSerializable {

    interface TenureTypeStage {
        fun tenureType(tenureType: TenureTypeOrders): FinalStage
    }

    interface FinalStage {
        fun tenureType(tenureType: TenureTypeOrders): FinalStage

        fun pricingScheme(pricingScheme: PricingScheme?): FinalStage

        fun totalCycles(totalCycles: Int): FinalStage

        fun sequence(sequence: Int): FinalStage

        fun startDate(startDate: String?): FinalStage

        fun build(): BillingCycle
    }

    private class Builder : TenureTypeStage, FinalStage {
        private var tenureType: TenureTypeOrders? = null
        private var pricingScheme: PricingScheme? = null
        private var totalCycles: Int = 1
        private var sequence: Int = 1
        private var startDate: String? = null

        constructor()

        constructor(from: BillingCycle) {
            tenureType = from.tenureType
            pricingScheme = from.pricingScheme
            totalCycles = from.totalCycles
            sequence = from.sequence
            startDate = from.startDate
        }

        override fun tenureType(tenureType: TenureTypeOrders): Builder = apply {
            this.tenureType = tenureType
        }

        override fun pricingScheme(pricingScheme: PricingScheme?): Builder = apply {
            this.pricingScheme = pricingScheme
        }

        override fun totalCycles(totalCycles: Int): Builder = apply {
            this.totalCycles = totalCycles
        }

        override fun sequence(sequence: Int): Builder = apply { this.sequence = sequence }

        override fun startDate(startDate: String?): Builder = apply { this.startDate = startDate }

        override fun build(): BillingCycle =
            BillingCycle(
                tenureType = checkNotNull(tenureType) { "tenureType is required" },
                pricingScheme = pricingScheme,
                totalCycles = totalCycles,
                sequence = sequence,
                startDate = startDate,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BillingCycle &&
                tenureType == other.tenureType &&
                pricingScheme == other.pricingScheme &&
                totalCycles == other.totalCycles &&
                sequence == other.sequence &&
                startDate == other.startDate)

    override fun hashCode(): Int =
        Objects.hash(tenureType, pricingScheme, totalCycles, sequence, startDate)

    override fun toString(): String =
        "BillingCycle{tenureType=$tenureType, pricingScheme=$pricingScheme, totalCycles=$totalCycles, sequence=$sequence, startDate=$startDate}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<BillingCycle>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): TenureTypeStage = Builder()
    }
}
