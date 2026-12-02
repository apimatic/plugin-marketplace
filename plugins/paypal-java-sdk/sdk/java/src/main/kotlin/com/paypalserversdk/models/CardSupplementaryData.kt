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
 * Merchants and partners can add Level 2 and 3 data to payments to reduce risk and payment
 * processing costs. For more information about processing payments, see checkout or multiparty
 * checkout.
 */
@Serializable(with = CardSupplementaryData.Serializer::class)
@KeepGeneratedSerializer
class CardSupplementaryData
private constructor(
    /**
     * The level 2 card processing data collections. If your merchant account has been configured
     * for Level 2 processing this field will be passed to the processor on your behalf. Please
     * contact your PayPal Technical Account Manager to define level 2 data for your business.
     */
    @SerialName("level_2") @get:JvmName("level2") val level2: Level2CardProcessingData? = null,
    /**
     * The level 3 card processing data collections, If your merchant account has been configured
     * for Level 3 processing this field will be passed to the processor on your behalf. Please
     * contact your PayPal Technical Account Manager to define level 3 data for your business.
     */
    @SerialName("level_3") @get:JvmName("level3") val level3: Level3CardProcessingData? = null,
) : JsonSerializable {

    interface FinalStage {
        fun level2(level2: Level2CardProcessingData?): FinalStage

        fun level3(level3: Level3CardProcessingData?): FinalStage

        fun build(): CardSupplementaryData
    }

    private class Builder : FinalStage {
        private var level2: Level2CardProcessingData? = null
        private var level3: Level3CardProcessingData? = null

        constructor()

        constructor(from: CardSupplementaryData) {
            level2 = from.level2
            level3 = from.level3
        }

        override fun level2(level2: Level2CardProcessingData?): Builder = apply {
            this.level2 = level2
        }

        override fun level3(level3: Level3CardProcessingData?): Builder = apply {
            this.level3 = level3
        }

        override fun build(): CardSupplementaryData =
            CardSupplementaryData(level2 = level2, level3 = level3)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CardSupplementaryData && level2 == other.level2 && level3 == other.level3)

    override fun hashCode(): Int = Objects.hash(level2, level3)

    override fun toString(): String = "CardSupplementaryData{level2=$level2, level3=$level3}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CardSupplementaryData>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
