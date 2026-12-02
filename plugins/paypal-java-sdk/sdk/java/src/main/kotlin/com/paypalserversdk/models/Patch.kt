package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.PatchOp
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The JSON patch object to apply partial updates to resources. */
@Serializable(with = Patch.Serializer::class)
@KeepGeneratedSerializer
class Patch
private constructor(
    /** The operation. */
    @SerialName("op") @get:JvmName("op") val op: PatchOp,
    /** The JSON Pointer to the target document location at which to complete the operation. */
    @SerialName("path") @get:JvmName("path") val path: String? = null,
    /**
     * The value to apply. The remove, copy, and move operations do not require a value. Since JSON
     * Patch allows any type for value, the type property is not specified.
     */
    @SerialName("value") @get:JvmName("value") val value: JsonElement? = null,
    /**
     * The JSON Pointer to the target document location from which to move the value. Required for
     * the move operation.
     */
    @SerialName("from") @get:JvmName("from") val from: String? = null,
) : JsonSerializable {

    interface OpStage {
        fun op(op: PatchOp): FinalStage
    }

    interface FinalStage {
        fun op(op: PatchOp): FinalStage

        fun path(path: String?): FinalStage

        fun value(value: JsonElement?): FinalStage

        fun from(from: String?): FinalStage

        fun build(): Patch
    }

    private class Builder : OpStage, FinalStage {
        private var op: PatchOp? = null
        private var path: String? = null
        private var value: JsonElement? = null
        private var from: String? = null

        constructor()

        constructor(from2: Patch) {
            op = from2.op
            path = from2.path
            value = from2.value
            from = from2.from
        }

        override fun op(op: PatchOp): Builder = apply { this.op = op }

        override fun path(path: String?): Builder = apply { this.path = path }

        override fun value(value: JsonElement?): Builder = apply { this.value = value }

        override fun from(from: String?): Builder = apply { this.from = from }

        override fun build(): Patch =
            Patch(
                op = checkNotNull(op) { "op is required" },
                path = path,
                value = value,
                from = from,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is Patch &&
                op == other.op &&
                path == other.path &&
                value == other.value &&
                from == other.from)

    override fun hashCode(): Int = Objects.hash(op, path, value, from)

    override fun toString(): String = "Patch{op=$op, path=$path, value=$value, from=$from}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<Patch>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): OpStage = Builder()
    }
}
