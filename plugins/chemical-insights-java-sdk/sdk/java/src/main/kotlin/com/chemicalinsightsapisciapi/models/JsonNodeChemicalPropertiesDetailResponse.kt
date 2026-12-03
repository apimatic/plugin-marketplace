package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import com.chemicalinsightsapisciapi.models.enums.NodeType
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Record-level metadata (JSON) */
@Serializable(with = JsonNodeChemicalPropertiesDetailResponse.Serializer::class)
@KeepGeneratedSerializer
class JsonNodeChemicalPropertiesDetailResponse
private constructor(
    @SerialName("string") @get:JvmName("string") val string: Boolean? = null,
    @SerialName("valueNode") @get:JvmName("valueNode") val valueNode: Boolean? = null,
    @SerialName("nodeType") @get:JvmName("nodeType") val nodeType: NodeType? = null,
    @SerialName("number") @get:JvmName("number") val number: Boolean? = null,
    @SerialName("short") @get:JvmName("short_") val short_: Boolean? = null,
    @SerialName("double") @get:JvmName("double_") val double_: Boolean? = null,
    @SerialName("bigDecimal") @get:JvmName("bigDecimal") val bigDecimal: Boolean? = null,
    @SerialName("bigInteger") @get:JvmName("bigInteger") val bigInteger: Boolean? = null,
    @SerialName("textual") @get:JvmName("textual") val textual: Boolean? = null,
    @SerialName("boolean") @get:JvmName("boolean_") val boolean_: Boolean? = null,
    @SerialName("binary") @get:JvmName("binary") val binary: Boolean? = null,
    @SerialName("missingNode") @get:JvmName("missingNode") val missingNode: Boolean? = null,
    @SerialName("object") @get:JvmName("object") val `object`: Boolean? = null,
    @SerialName("container") @get:JvmName("container") val container: Boolean? = null,
    @SerialName("integralNumber")
    @get:JvmName("integralNumber")
    val integralNumber: Boolean? = null,
    @SerialName("floatingPointNumber")
    @get:JvmName("floatingPointNumber")
    val floatingPointNumber: Boolean? = null,
    @SerialName("pojo") @get:JvmName("pojo") val pojo: Boolean? = null,
    @SerialName("int") @get:JvmName("int_") val int_: Boolean? = null,
    @SerialName("long") @get:JvmName("long_") val long_: Boolean? = null,
    @SerialName("array") @get:JvmName("array") val array: Boolean? = null,
    @SerialName("empty") @get:JvmName("empty") val empty: Boolean? = null,
    @SerialName("null") @get:JvmName("null_") val null_: Boolean? = null,
    @SerialName("float") @get:JvmName("float_") val float_: Boolean? = null,
    @SerialName("embeddedValue") @get:JvmName("embeddedValue") val embeddedValue: Boolean? = null,
) : JsonSerializable {

    interface FinalStage {
        fun string(string: Boolean?): FinalStage

        fun valueNode(valueNode: Boolean?): FinalStage

        fun nodeType(nodeType: NodeType?): FinalStage

        fun number(number: Boolean?): FinalStage

        fun short_(short_: Boolean?): FinalStage

        fun double_(double_: Boolean?): FinalStage

        fun bigDecimal(bigDecimal: Boolean?): FinalStage

        fun bigInteger(bigInteger: Boolean?): FinalStage

        fun textual(textual: Boolean?): FinalStage

        fun boolean_(boolean_: Boolean?): FinalStage

        fun binary(binary: Boolean?): FinalStage

        fun missingNode(missingNode: Boolean?): FinalStage

        fun `object`(`object`: Boolean?): FinalStage

        fun container(container: Boolean?): FinalStage

        fun integralNumber(integralNumber: Boolean?): FinalStage

        fun floatingPointNumber(floatingPointNumber: Boolean?): FinalStage

        fun pojo(pojo: Boolean?): FinalStage

        fun int_(int_: Boolean?): FinalStage

        fun long_(long_: Boolean?): FinalStage

        fun array(array: Boolean?): FinalStage

        fun empty(empty: Boolean?): FinalStage

        fun null_(null_: Boolean?): FinalStage

        fun float_(float_: Boolean?): FinalStage

        fun embeddedValue(embeddedValue: Boolean?): FinalStage

        fun build(): JsonNodeChemicalPropertiesDetailResponse
    }

    private class Builder : FinalStage {
        private var string: Boolean? = null
        private var valueNode: Boolean? = null
        private var nodeType: NodeType? = null
        private var number: Boolean? = null
        private var short_: Boolean? = null
        private var double_: Boolean? = null
        private var bigDecimal: Boolean? = null
        private var bigInteger: Boolean? = null
        private var textual: Boolean? = null
        private var boolean_: Boolean? = null
        private var binary: Boolean? = null
        private var missingNode: Boolean? = null
        private var `object`: Boolean? = null
        private var container: Boolean? = null
        private var integralNumber: Boolean? = null
        private var floatingPointNumber: Boolean? = null
        private var pojo: Boolean? = null
        private var int_: Boolean? = null
        private var long_: Boolean? = null
        private var array: Boolean? = null
        private var empty: Boolean? = null
        private var null_: Boolean? = null
        private var float_: Boolean? = null
        private var embeddedValue: Boolean? = null

        constructor()

        constructor(from: JsonNodeChemicalPropertiesDetailResponse) {
            string = from.string
            valueNode = from.valueNode
            nodeType = from.nodeType
            number = from.number
            short_ = from.short_
            double_ = from.double_
            bigDecimal = from.bigDecimal
            bigInteger = from.bigInteger
            textual = from.textual
            boolean_ = from.boolean_
            binary = from.binary
            missingNode = from.missingNode
            `object` = from.`object`
            container = from.container
            integralNumber = from.integralNumber
            floatingPointNumber = from.floatingPointNumber
            pojo = from.pojo
            int_ = from.int_
            long_ = from.long_
            array = from.array
            empty = from.empty
            null_ = from.null_
            float_ = from.float_
            embeddedValue = from.embeddedValue
        }

        override fun string(string: Boolean?): Builder = apply { this.string = string }

        override fun valueNode(valueNode: Boolean?): Builder = apply { this.valueNode = valueNode }

        override fun nodeType(nodeType: NodeType?): Builder = apply { this.nodeType = nodeType }

        override fun number(number: Boolean?): Builder = apply { this.number = number }

        override fun short_(short_: Boolean?): Builder = apply { this.short_ = short_ }

        override fun double_(double_: Boolean?): Builder = apply { this.double_ = double_ }

        override fun bigDecimal(bigDecimal: Boolean?): Builder = apply {
            this.bigDecimal = bigDecimal
        }

        override fun bigInteger(bigInteger: Boolean?): Builder = apply {
            this.bigInteger = bigInteger
        }

        override fun textual(textual: Boolean?): Builder = apply { this.textual = textual }

        override fun boolean_(boolean_: Boolean?): Builder = apply { this.boolean_ = boolean_ }

        override fun binary(binary: Boolean?): Builder = apply { this.binary = binary }

        override fun missingNode(missingNode: Boolean?): Builder = apply {
            this.missingNode = missingNode
        }

        override fun `object`(`object`: Boolean?): Builder = apply { this.`object` = `object` }

        override fun container(container: Boolean?): Builder = apply { this.container = container }

        override fun integralNumber(integralNumber: Boolean?): Builder = apply {
            this.integralNumber = integralNumber
        }

        override fun floatingPointNumber(floatingPointNumber: Boolean?): Builder = apply {
            this.floatingPointNumber = floatingPointNumber
        }

        override fun pojo(pojo: Boolean?): Builder = apply { this.pojo = pojo }

        override fun int_(int_: Boolean?): Builder = apply { this.int_ = int_ }

        override fun long_(long_: Boolean?): Builder = apply { this.long_ = long_ }

        override fun array(array: Boolean?): Builder = apply { this.array = array }

        override fun empty(empty: Boolean?): Builder = apply { this.empty = empty }

        override fun null_(null_: Boolean?): Builder = apply { this.null_ = null_ }

        override fun float_(float_: Boolean?): Builder = apply { this.float_ = float_ }

        override fun embeddedValue(embeddedValue: Boolean?): Builder = apply {
            this.embeddedValue = embeddedValue
        }

        override fun build(): JsonNodeChemicalPropertiesDetailResponse =
            JsonNodeChemicalPropertiesDetailResponse(
                string = string,
                valueNode = valueNode,
                nodeType = nodeType,
                number = number,
                short_ = short_,
                double_ = double_,
                bigDecimal = bigDecimal,
                bigInteger = bigInteger,
                textual = textual,
                boolean_ = boolean_,
                binary = binary,
                missingNode = missingNode,
                `object` = `object`,
                container = container,
                integralNumber = integralNumber,
                floatingPointNumber = floatingPointNumber,
                pojo = pojo,
                int_ = int_,
                long_ = long_,
                array = array,
                empty = empty,
                null_ = null_,
                float_ = float_,
                embeddedValue = embeddedValue,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is JsonNodeChemicalPropertiesDetailResponse &&
                string == other.string &&
                valueNode == other.valueNode &&
                nodeType == other.nodeType &&
                number == other.number &&
                short_ == other.short_ &&
                double_ == other.double_ &&
                bigDecimal == other.bigDecimal &&
                bigInteger == other.bigInteger &&
                textual == other.textual &&
                boolean_ == other.boolean_ &&
                binary == other.binary &&
                missingNode == other.missingNode &&
                `object` == other.`object` &&
                container == other.container &&
                integralNumber == other.integralNumber &&
                floatingPointNumber == other.floatingPointNumber &&
                pojo == other.pojo &&
                int_ == other.int_ &&
                long_ == other.long_ &&
                array == other.array &&
                empty == other.empty &&
                null_ == other.null_ &&
                float_ == other.float_ &&
                embeddedValue == other.embeddedValue)

    override fun hashCode(): Int =
        Objects.hash(
            string,
            valueNode,
            nodeType,
            number,
            short_,
            double_,
            bigDecimal,
            bigInteger,
            textual,
            boolean_,
            binary,
            missingNode,
            `object`,
            container,
            integralNumber,
            floatingPointNumber,
            pojo,
            int_,
            long_,
            array,
            empty,
            null_,
            float_,
            embeddedValue,
        )

    override fun toString(): String =
        "JsonNodeChemicalPropertiesDetailResponse{string=$string, valueNode=$valueNode, nodeType=$nodeType, number=$number, short_=$short_, double_=$double_, bigDecimal=$bigDecimal, bigInteger=$bigInteger, textual=$textual, boolean_=$boolean_, binary=$binary, missingNode=$missingNode, object=$`object`, container=$container, integralNumber=$integralNumber, floatingPointNumber=$floatingPointNumber, pojo=$pojo, int_=$int_, long_=$long_, array=$array, empty=$empty, null_=$null_, float_=$float_, embeddedValue=$embeddedValue}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<JsonNodeChemicalPropertiesDetailResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
