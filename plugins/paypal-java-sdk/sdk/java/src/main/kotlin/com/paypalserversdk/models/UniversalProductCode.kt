package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.UpcType
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The Universal Product Code of the item. */
@Serializable(with = UniversalProductCode.Serializer::class)
@KeepGeneratedSerializer
class UniversalProductCode
private constructor(
    /** The Universal Product Code type. */
    @SerialName("type") @get:JvmName("type") val type: UpcType,
    /** The UPC product code of the item. */
    @SerialName("code") @get:JvmName("code") val code: String,
) : JsonSerializable {

    interface TypeStage {
        fun type(type: UpcType): CodeStage
    }

    interface CodeStage {
        fun code(code: String): FinalStage
    }

    interface FinalStage {
        fun type(type: UpcType): FinalStage

        fun code(code: String): FinalStage

        fun build(): UniversalProductCode
    }

    private class Builder : TypeStage, CodeStage, FinalStage {
        private var type: UpcType? = null
        private var code: String? = null

        constructor()

        constructor(from: UniversalProductCode) {
            type = from.type
            code = from.code
        }

        override fun type(type: UpcType): Builder = apply { this.type = type }

        override fun code(code: String): Builder = apply { this.code = code }

        override fun build(): UniversalProductCode =
            UniversalProductCode(
                type = checkNotNull(type) { "type is required" },
                code = checkNotNull(code) { "code is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is UniversalProductCode && type == other.type && code == other.code)

    override fun hashCode(): Int = Objects.hash(type, code)

    override fun toString(): String = "UniversalProductCode{type=$type, code=$code}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<UniversalProductCode>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): TypeStage = Builder()
    }
}
