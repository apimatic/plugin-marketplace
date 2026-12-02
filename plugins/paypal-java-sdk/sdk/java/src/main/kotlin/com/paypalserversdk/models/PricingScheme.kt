package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.PricingModel
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The pricing scheme details. */
@Serializable(with = PricingScheme.Serializer::class)
@KeepGeneratedSerializer
class PricingScheme
private constructor(
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("price") @get:JvmName("price") val price: Money? = null,
    /** The pricing model for the billing cycle. */
    @SerialName("pricing_model") @get:JvmName("pricingModel") val pricingModel: PricingModel,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("reload_threshold_amount")
    @get:JvmName("reloadThresholdAmount")
    val reloadThresholdAmount: Money? = null,
) : JsonSerializable {

    interface PricingModelStage {
        fun pricingModel(pricingModel: PricingModel): FinalStage
    }

    interface FinalStage {
        fun price(price: Money?): FinalStage

        fun pricingModel(pricingModel: PricingModel): FinalStage

        fun reloadThresholdAmount(reloadThresholdAmount: Money?): FinalStage

        fun build(): PricingScheme
    }

    private class Builder : PricingModelStage, FinalStage {
        private var price: Money? = null
        private var pricingModel: PricingModel? = null
        private var reloadThresholdAmount: Money? = null

        constructor()

        constructor(from: PricingScheme) {
            price = from.price
            pricingModel = from.pricingModel
            reloadThresholdAmount = from.reloadThresholdAmount
        }

        override fun price(price: Money?): Builder = apply { this.price = price }

        override fun pricingModel(pricingModel: PricingModel): Builder = apply {
            this.pricingModel = pricingModel
        }

        override fun reloadThresholdAmount(reloadThresholdAmount: Money?): Builder = apply {
            this.reloadThresholdAmount = reloadThresholdAmount
        }

        override fun build(): PricingScheme =
            PricingScheme(
                price = price,
                pricingModel = checkNotNull(pricingModel) { "pricingModel is required" },
                reloadThresholdAmount = reloadThresholdAmount,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PricingScheme &&
                price == other.price &&
                pricingModel == other.pricingModel &&
                reloadThresholdAmount == other.reloadThresholdAmount)

    override fun hashCode(): Int = Objects.hash(price, pricingModel, reloadThresholdAmount)

    override fun toString(): String =
        "PricingScheme{price=$price, pricingModel=$pricingModel, reloadThresholdAmount=$reloadThresholdAmount}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PricingScheme>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): PricingModelStage = Builder()
    }
}
