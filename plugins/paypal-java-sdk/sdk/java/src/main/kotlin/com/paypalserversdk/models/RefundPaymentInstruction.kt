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

/**
 * Any additional payments instructions during refund payment processing. This object is only
 * applicable to merchants that have been enabled for PayPal Commerce Platform for Marketplaces and
 * Platforms capability. Please speak to your account manager if you want to use this capability.
 */
@Serializable(with = RefundPaymentInstruction.Serializer::class)
@KeepGeneratedSerializer
class RefundPaymentInstruction
private constructor(
    /**
     * Specifies the amount that the API caller will contribute to the refund being processed. The
     * amount needs to be lower than platform_fees amount originally captured or the amount that is
     * remaining if multiple refunds have been processed. This field is only applicable to merchants
     * that have been enabled for PayPal Commerce Platform for Marketplaces and Platforms
     * capability. Please speak to your account manager if you want to use this capability.
     */
    @SerialName("platform_fees")
    @get:JvmName("platformFees")
    val platformFees: List<RefundPlatformFee>? = null
) : JsonSerializable {

    interface FinalStage {
        fun platformFees(platformFees: List<RefundPlatformFee>?): FinalStage

        fun build(): RefundPaymentInstruction
    }

    private class Builder : FinalStage {
        private var platformFees: List<RefundPlatformFee>? = null

        constructor()

        constructor(from: RefundPaymentInstruction) {
            platformFees = from.platformFees
        }

        override fun platformFees(platformFees: List<RefundPlatformFee>?): Builder = apply {
            this.platformFees = platformFees
        }

        override fun build(): RefundPaymentInstruction =
            RefundPaymentInstruction(
                platformFees =
                    platformFees?.let { items -> Collections.unmodifiableList(ArrayList(items)) }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is RefundPaymentInstruction && platformFees == other.platformFees)

    override fun hashCode(): Int = Objects.hash(platformFees)

    override fun toString(): String = "RefundPaymentInstruction{platformFees=$platformFees}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<RefundPaymentInstruction>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
