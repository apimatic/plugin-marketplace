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

/** The incentive details. */
@Serializable(with = IncentiveInformation.Serializer::class)
@KeepGeneratedSerializer
class IncentiveInformation
private constructor(
    /** An array of incentive details. */
    @SerialName("incentive_details")
    @get:JvmName("incentiveDetails")
    val incentiveDetails: List<IncentiveDetails>? = null
) : JsonSerializable {

    interface FinalStage {
        fun incentiveDetails(incentiveDetails: List<IncentiveDetails>?): FinalStage

        fun build(): IncentiveInformation
    }

    private class Builder : FinalStage {
        private var incentiveDetails: List<IncentiveDetails>? = null

        constructor()

        constructor(from: IncentiveInformation) {
            incentiveDetails = from.incentiveDetails
        }

        override fun incentiveDetails(incentiveDetails: List<IncentiveDetails>?): Builder = apply {
            this.incentiveDetails = incentiveDetails
        }

        override fun build(): IncentiveInformation =
            IncentiveInformation(
                incentiveDetails =
                    incentiveDetails?.let { items ->
                        Collections.unmodifiableList(ArrayList(items))
                    }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is IncentiveInformation && incentiveDetails == other.incentiveDetails)

    override fun hashCode(): Int = Objects.hash(incentiveDetails)

    override fun toString(): String = "IncentiveInformation{incentiveDetails=$incentiveDetails}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<IncentiveInformation>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
