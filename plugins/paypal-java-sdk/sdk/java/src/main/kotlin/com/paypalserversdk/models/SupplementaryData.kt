package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Supplementary data about a payment. This object passes information that can be used to improve
 * risk assessments and processing costs, for example, by providing Level 2 and Level 3 payment
 * data.
 */
@Serializable(with = SupplementaryData.Serializer::class)
@KeepGeneratedSerializer
class SupplementaryData
private constructor(
    /**
     * Merchants and partners can add Level 2 and 3 data to payments to reduce risk and payment
     * processing costs. For more information about processing payments, see checkout or multiparty
     * checkout.
     */
    @SerialName("card") @get:JvmName("card") val card: CardSupplementaryData? = null,
    /** Additional information necessary to evaluate the risk profile of a transaction. */
    @SerialName("risk") @get:JvmName("risk") val risk: RiskSupplementaryData? = null,
) : JsonSerializable {

    interface FinalStage {
        fun card(card: CardSupplementaryData?): FinalStage

        fun risk(risk: RiskSupplementaryData?): FinalStage

        fun build(): SupplementaryData
    }

    private class Builder : FinalStage {
        private var card: CardSupplementaryData? = null
        private var risk: RiskSupplementaryData? = null

        constructor()

        constructor(from: SupplementaryData) {
            card = from.card
            risk = from.risk
        }

        override fun card(card: CardSupplementaryData?): Builder = apply { this.card = card }

        override fun risk(risk: RiskSupplementaryData?): Builder = apply { this.risk = risk }

        override fun build(): SupplementaryData = SupplementaryData(card = card, risk = risk)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is SupplementaryData && card == other.card && risk == other.risk)

    override fun hashCode(): Int = Objects.hash(card, risk)

    override fun toString(): String = "SupplementaryData{card=$card, risk=$risk}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SupplementaryData>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
