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
 * The date and time stamps that are common to authorized payment, captured payment, and refund
 * transactions.
 */
@Serializable(with = ActivityTimestamps.Serializer::class)
@KeepGeneratedSerializer
class ActivityTimestamps
private constructor(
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
        fun createTime(createTime: String?): FinalStage

        fun updateTime(updateTime: String?): FinalStage

        fun build(): ActivityTimestamps
    }

    private class Builder : FinalStage {
        private var createTime: String? = null
        private var updateTime: String? = null

        constructor()

        constructor(from: ActivityTimestamps) {
            createTime = from.createTime
            updateTime = from.updateTime
        }

        override fun createTime(createTime: String?): Builder = apply {
            this.createTime = createTime
        }

        override fun updateTime(updateTime: String?): Builder = apply {
            this.updateTime = updateTime
        }

        override fun build(): ActivityTimestamps =
            ActivityTimestamps(createTime = createTime, updateTime = updateTime)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ActivityTimestamps &&
                createTime == other.createTime &&
                updateTime == other.updateTime)

    override fun hashCode(): Int = Objects.hash(createTime, updateTime)

    override fun toString(): String =
        "ActivityTimestamps{createTime=$createTime, updateTime=$updateTime}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ActivityTimestamps>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
