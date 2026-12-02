package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.IntervalUnit
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The frequency of the billing cycle. */
@Serializable(with = Frequency.Serializer::class)
@KeepGeneratedSerializer
class Frequency
private constructor(
    /** The interval at which the subscription is charged or billed. */
    @SerialName("interval_unit") @get:JvmName("intervalUnit") val intervalUnit: IntervalUnit,
    /**
     * The number of intervals after which a subscriber is billed. For example, if the
     * `interval_unit` is `DAY` with an `interval_count` of `2`, the subscription is billed once
     * every two days. The following table lists the maximum allowed values for the `interval_count`
     * for each `interval_unit`: Interval unit Maximum interval count DAY 365 WEEK 52 MONTH 12 YEAR
     * 1
     */
    @SerialName("interval_count")
    @EncodeDefault
    @get:JvmName("intervalCount")
    val intervalCount: Int = 1,
) : JsonSerializable {

    interface IntervalUnitStage {
        fun intervalUnit(intervalUnit: IntervalUnit): FinalStage
    }

    interface FinalStage {
        fun intervalUnit(intervalUnit: IntervalUnit): FinalStage

        fun intervalCount(intervalCount: Int): FinalStage

        fun build(): Frequency
    }

    private class Builder : IntervalUnitStage, FinalStage {
        private var intervalUnit: IntervalUnit? = null
        private var intervalCount: Int = 1

        constructor()

        constructor(from: Frequency) {
            intervalUnit = from.intervalUnit
            intervalCount = from.intervalCount
        }

        override fun intervalUnit(intervalUnit: IntervalUnit): Builder = apply {
            this.intervalUnit = intervalUnit
        }

        override fun intervalCount(intervalCount: Int): Builder = apply {
            this.intervalCount = intervalCount
        }

        override fun build(): Frequency =
            Frequency(
                intervalUnit = checkNotNull(intervalUnit) { "intervalUnit is required" },
                intervalCount = intervalCount,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is Frequency &&
                intervalUnit == other.intervalUnit &&
                intervalCount == other.intervalCount)

    override fun hashCode(): Int = Objects.hash(intervalUnit, intervalCount)

    override fun toString(): String =
        "Frequency{intervalUnit=$intervalUnit, intervalCount=$intervalCount}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<Frequency>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IntervalUnitStage = Builder()
    }
}
