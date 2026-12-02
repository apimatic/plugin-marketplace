package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Profile information of the sender or receiver. */
@Serializable(with = ParticipantMetadata.Serializer::class)
@KeepGeneratedSerializer
class ParticipantMetadata
private constructor(
    /**
     * An Internet Protocol address (IP address). This address assigns a numerical label to each
     * device that is connected to a computer network through the Internet Protocol. Supports IPv4
     * and IPv6 addresses.
     */
    @SerialName("ip_address") @get:JvmName("ipAddress") val ipAddress: String? = null
) : JsonSerializable {

    interface FinalStage {
        fun ipAddress(ipAddress: String?): FinalStage

        fun build(): ParticipantMetadata
    }

    private class Builder : FinalStage {
        private var ipAddress: String? = null

        constructor()

        constructor(from: ParticipantMetadata) {
            ipAddress = from.ipAddress
        }

        override fun ipAddress(ipAddress: String?): Builder = apply { this.ipAddress = ipAddress }

        override fun build(): ParticipantMetadata = ParticipantMetadata(ipAddress = ipAddress)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is ParticipantMetadata && ipAddress == other.ipAddress)

    override fun hashCode(): Int = Objects.hash(ipAddress)

    override fun toString(): String = "ParticipantMetadata{ipAddress=$ipAddress}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ParticipantMetadata>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
