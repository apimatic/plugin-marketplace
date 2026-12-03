package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** TK data availability summary for a chemical across different tables */
@Serializable(with = TkExecSummaryResponse.Serializer::class)
@KeepGeneratedSerializer
class TkExecSummaryResponse
private constructor(
    /** Name of the table being checked */
    @SerialName("tableName") @get:JvmName("tableName") val tableName: String? = null,
    /** Whether data exists in this table for the chemical */
    @SerialName("result") @get:JvmName("result") val result: Boolean? = null,
) : JsonSerializable {

    interface FinalStage {
        fun tableName(tableName: String?): FinalStage

        fun result(result: Boolean?): FinalStage

        fun build(): TkExecSummaryResponse
    }

    private class Builder : FinalStage {
        private var tableName: String? = null
        private var result: Boolean? = null

        constructor()

        constructor(from: TkExecSummaryResponse) {
            tableName = from.tableName
            result = from.result
        }

        override fun tableName(tableName: String?): Builder = apply { this.tableName = tableName }

        override fun result(result: Boolean?): Builder = apply { this.result = result }

        override fun build(): TkExecSummaryResponse =
            TkExecSummaryResponse(tableName = tableName, result = result)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is TkExecSummaryResponse &&
                tableName == other.tableName &&
                result == other.result)

    override fun hashCode(): Int = Objects.hash(tableName, result)

    override fun toString(): String = "TkExecSummaryResponse{tableName=$tableName, result=$result}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<TkExecSummaryResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
