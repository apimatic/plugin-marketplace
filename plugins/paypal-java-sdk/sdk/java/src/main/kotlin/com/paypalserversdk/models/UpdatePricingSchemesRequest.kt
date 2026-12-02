package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The update pricing scheme request details. */
@Serializable(with = UpdatePricingSchemesRequest.Serializer::class)
@KeepGeneratedSerializer
class UpdatePricingSchemesRequest
private constructor(
    /** An array of pricing schemes. */
    @SerialName("pricing_schemes")
    @get:JvmName("pricingSchemes")
    val pricingSchemes: List<UpdatePricingScheme>
) : JsonSerializable {

    interface PricingSchemesStage {
        fun pricingSchemes(pricingSchemes: List<UpdatePricingScheme>): FinalStage
    }

    interface FinalStage {
        fun pricingSchemes(pricingSchemes: List<UpdatePricingScheme>): FinalStage

        fun build(): UpdatePricingSchemesRequest
    }

    private class Builder : PricingSchemesStage, FinalStage {
        private var pricingSchemes: List<UpdatePricingScheme>? = null

        constructor()

        constructor(from: UpdatePricingSchemesRequest) {
            pricingSchemes = from.pricingSchemes
        }

        override fun pricingSchemes(pricingSchemes: List<UpdatePricingScheme>): Builder = apply {
            this.pricingSchemes = pricingSchemes
        }

        override fun build(): UpdatePricingSchemesRequest =
            UpdatePricingSchemesRequest(
                pricingSchemes =
                    Collections.unmodifiableList(
                        ArrayList(checkNotNull(pricingSchemes) { "pricingSchemes is required" })
                    )
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is UpdatePricingSchemesRequest && pricingSchemes == other.pricingSchemes)

    override fun hashCode(): Int = Objects.hash(pricingSchemes)

    override fun toString(): String = "UpdatePricingSchemesRequest{pricingSchemes=$pricingSchemes}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<UpdatePricingSchemesRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): PricingSchemesStage = Builder()
    }
}
