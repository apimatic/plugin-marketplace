package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.SubscriptionPricingModel
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The pricing scheme details. */
@Serializable(with = SubscriptionPricingScheme.Serializer::class)
@KeepGeneratedSerializer
class SubscriptionPricingScheme
private constructor(
    /** The version of the pricing scheme. */
    @SerialName("version") @get:JvmName("version") val version: Int? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("fixed_price") @get:JvmName("fixedPrice") val fixedPrice: Money? = null,
    /** The pricing model for tiered plan. The `tiers` parameter is required. */
    @SerialName("pricing_model")
    @get:JvmName("pricingModel")
    val pricingModel: SubscriptionPricingModel? = null,
    /**
     * An array of pricing tiers which are used for billing volume/tiered plans. pricing_model field
     * has to be specified.
     */
    @SerialName("tiers") @get:JvmName("tiers") val tiers: List<PricingTier>? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("create_time") @get:JvmName("createTime") val createTime: String? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("update_time") @get:JvmName("updateTime") val updateTime: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun version(version: Int?): FinalStage

        fun fixedPrice(fixedPrice: Money?): FinalStage

        fun pricingModel(pricingModel: SubscriptionPricingModel?): FinalStage

        fun tiers(tiers: List<PricingTier>?): FinalStage

        fun createTime(createTime: String?): FinalStage

        fun updateTime(updateTime: String?): FinalStage

        fun build(): SubscriptionPricingScheme
    }

    private class Builder : FinalStage {
        private var version: Int? = null
        private var fixedPrice: Money? = null
        private var pricingModel: SubscriptionPricingModel? = null
        private var tiers: List<PricingTier>? = null
        private var createTime: String? = null
        private var updateTime: String? = null

        constructor()

        constructor(from: SubscriptionPricingScheme) {
            version = from.version
            fixedPrice = from.fixedPrice
            pricingModel = from.pricingModel
            tiers = from.tiers
            createTime = from.createTime
            updateTime = from.updateTime
        }

        override fun version(version: Int?): Builder = apply { this.version = version }

        override fun fixedPrice(fixedPrice: Money?): Builder = apply {
            this.fixedPrice = fixedPrice
        }

        override fun pricingModel(pricingModel: SubscriptionPricingModel?): Builder = apply {
            this.pricingModel = pricingModel
        }

        override fun tiers(tiers: List<PricingTier>?): Builder = apply { this.tiers = tiers }

        override fun createTime(createTime: String?): Builder = apply {
            this.createTime = createTime
        }

        override fun updateTime(updateTime: String?): Builder = apply {
            this.updateTime = updateTime
        }

        override fun build(): SubscriptionPricingScheme =
            SubscriptionPricingScheme(
                version = version,
                fixedPrice = fixedPrice,
                pricingModel = pricingModel,
                tiers = tiers?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                createTime = createTime,
                updateTime = updateTime,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SubscriptionPricingScheme &&
                version == other.version &&
                fixedPrice == other.fixedPrice &&
                pricingModel == other.pricingModel &&
                tiers == other.tiers &&
                createTime == other.createTime &&
                updateTime == other.updateTime)

    override fun hashCode(): Int =
        Objects.hash(version, fixedPrice, pricingModel, tiers, createTime, updateTime)

    override fun toString(): String =
        "SubscriptionPricingScheme{version=$version, fixedPrice=$fixedPrice, pricingModel=$pricingModel, tiers=$tiers, createTime=$createTime, updateTime=$updateTime}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<SubscriptionPricingScheme>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
