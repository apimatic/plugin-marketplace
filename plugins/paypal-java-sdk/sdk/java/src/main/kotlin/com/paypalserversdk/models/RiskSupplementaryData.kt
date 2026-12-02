package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Additional information necessary to evaluate the risk profile of a transaction. */
@Serializable(with = RiskSupplementaryData.Serializer::class)
@KeepGeneratedSerializer
class RiskSupplementaryData
private constructor(
    /** Profile information of the sender or receiver. */
    @SerialName("customer") @get:JvmName("customer") val customer: ParticipantMetadata? = null
) : JsonSerializable {

    interface FinalStage {
        fun customer(customer: ParticipantMetadata?): FinalStage

        fun build(): RiskSupplementaryData
    }

    private class Builder : FinalStage {
        private var customer: ParticipantMetadata? = null

        constructor()

        constructor(from: RiskSupplementaryData) {
            customer = from.customer
        }

        override fun customer(customer: ParticipantMetadata?): Builder = apply {
            this.customer = customer
        }

        override fun build(): RiskSupplementaryData = RiskSupplementaryData(customer = customer)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is RiskSupplementaryData && customer == other.customer)

    override fun hashCode(): Int = Objects.hash(customer)

    override fun toString(): String = "RiskSupplementaryData{customer=$customer}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<RiskSupplementaryData>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
