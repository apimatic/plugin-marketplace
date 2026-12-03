package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import com.chemicalinsightsapisciapi.models.enums.Status
import java.time.OffsetDateTime
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Status summary for an exposure cache */
@Serializable(with = CacheStatusResponse.Serializer::class)
@KeepGeneratedSerializer
class CacheStatusResponse
private constructor(
    /** Cache bean name */
    @SerialName("cacheName") @get:JvmName("cacheName") val cacheName: String? = null,
    /** Current cache status */
    @SerialName("status") @get:JvmName("status") val status: Status? = null,
    /** Timestamp of the last successful refresh */
    @SerialName("lastRefreshed")
    @get:JvmName("lastRefreshed")
    val lastRefreshed: @Contextual OffsetDateTime? = null,
) : JsonSerializable {

    interface FinalStage {
        fun cacheName(cacheName: String?): FinalStage

        fun status(status: Status?): FinalStage

        fun lastRefreshed(lastRefreshed: OffsetDateTime?): FinalStage

        fun build(): CacheStatusResponse
    }

    private class Builder : FinalStage {
        private var cacheName: String? = null
        private var status: Status? = null
        private var lastRefreshed: OffsetDateTime? = null

        constructor()

        constructor(from: CacheStatusResponse) {
            cacheName = from.cacheName
            status = from.status
            lastRefreshed = from.lastRefreshed
        }

        override fun cacheName(cacheName: String?): Builder = apply { this.cacheName = cacheName }

        override fun status(status: Status?): Builder = apply { this.status = status }

        override fun lastRefreshed(lastRefreshed: OffsetDateTime?): Builder = apply {
            this.lastRefreshed = lastRefreshed
        }

        override fun build(): CacheStatusResponse =
            CacheStatusResponse(
                cacheName = cacheName,
                status = status,
                lastRefreshed = lastRefreshed,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CacheStatusResponse &&
                cacheName == other.cacheName &&
                status == other.status &&
                lastRefreshed == other.lastRefreshed)

    override fun hashCode(): Int = Objects.hash(cacheName, status, lastRefreshed)

    override fun toString(): String =
        "CacheStatusResponse{cacheName=$cacheName, status=$status, lastRefreshed=$lastRefreshed}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CacheStatusResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
