package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The tax details. */
@Serializable(with = TaxesOverride.Serializer::class)
@KeepGeneratedSerializer
class TaxesOverride
private constructor(
    /**
     * The percentage, as a fixed-point, signed decimal number. For example, define a 19.99%
     * interest rate as `19.99`.
     */
    @SerialName("percentage") @get:JvmName("percentage") val percentage: String? = null,
    /** Indicates whether the tax was already included in the billing amount. */
    @SerialName("inclusive") @get:JvmName("inclusive") val inclusive: Boolean? = null,
) : JsonSerializable {

    interface FinalStage {
        fun percentage(percentage: String?): FinalStage

        fun inclusive(inclusive: Boolean?): FinalStage

        fun build(): TaxesOverride
    }

    private class Builder : FinalStage {
        private var percentage: String? = null
        private var inclusive: Boolean? = null

        constructor()

        constructor(from: TaxesOverride) {
            percentage = from.percentage
            inclusive = from.inclusive
        }

        override fun percentage(percentage: String?): Builder = apply {
            this.percentage = percentage
        }

        override fun inclusive(inclusive: Boolean?): Builder = apply { this.inclusive = inclusive }

        override fun build(): TaxesOverride =
            TaxesOverride(percentage = percentage, inclusive = inclusive)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is TaxesOverride &&
                percentage == other.percentage &&
                inclusive == other.inclusive)

    override fun hashCode(): Int = Objects.hash(percentage, inclusive)

    override fun toString(): String = "TaxesOverride{percentage=$percentage, inclusive=$inclusive}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<TaxesOverride>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
