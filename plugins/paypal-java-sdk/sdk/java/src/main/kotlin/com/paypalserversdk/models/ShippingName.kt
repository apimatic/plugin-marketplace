package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The name of the party. */
@Serializable(with = ShippingName.Serializer::class)
@KeepGeneratedSerializer
class ShippingName
private constructor(
    /** When the party is a person, the party's full name. */
    @SerialName("full_name") @get:JvmName("fullName") val fullName: String? = null
) : JsonSerializable {

    interface FinalStage {
        fun fullName(fullName: String?): FinalStage

        fun build(): ShippingName
    }

    private class Builder : FinalStage {
        private var fullName: String? = null

        constructor()

        constructor(from: ShippingName) {
            fullName = from.fullName
        }

        override fun fullName(fullName: String?): Builder = apply { this.fullName = fullName }

        override fun build(): ShippingName = ShippingName(fullName = fullName)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is ShippingName && fullName == other.fullName)

    override fun hashCode(): Int = Objects.hash(fullName)

    override fun toString(): String = "ShippingName{fullName=$fullName}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ShippingName>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
