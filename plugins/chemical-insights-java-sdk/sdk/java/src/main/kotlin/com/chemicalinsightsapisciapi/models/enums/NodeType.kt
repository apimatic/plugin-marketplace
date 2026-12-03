package com.chemicalinsightsapisciapi.models.enums

import com.chemicalinsightsapisciapi.core.enums.StringEnum
import com.chemicalinsightsapisciapi.core.enums.StringEnumSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.util.Collections
import java.util.Optional
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Open: a value this SDK was not generated with reads as an instance whose `known()` is
 * `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = NodeType.Serializer::class)
class NodeType private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        ARRAY,
        BINARY,
        BOOLEAN,
        MISSING,
        NULL,
        NUMBER,
        OBJECT,
        POJO,
        STRING,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<NodeType>(KNOWN, { raw -> NodeType(raw, Known._UNKNOWN) })

    companion object {
        @JvmField val ARRAY: NodeType = NodeType("ARRAY", Known.ARRAY)

        @JvmField val BINARY: NodeType = NodeType("BINARY", Known.BINARY)

        @JvmField val BOOLEAN: NodeType = NodeType("BOOLEAN", Known.BOOLEAN)

        @JvmField val MISSING: NodeType = NodeType("MISSING", Known.MISSING)

        @JvmField val NULL: NodeType = NodeType("NULL", Known.NULL)

        @JvmField val NUMBER: NodeType = NodeType("NUMBER", Known.NUMBER)

        @JvmField val OBJECT: NodeType = NodeType("OBJECT", Known.OBJECT)

        @JvmField val POJO: NodeType = NodeType("POJO", Known.POJO)

        @JvmField val STRING: NodeType = NodeType("STRING", Known.STRING)

        private val KNOWN: Map<String, NodeType> =
            listOf(ARRAY, BINARY, BOOLEAN, MISSING, NULL, NUMBER, OBJECT, POJO, STRING)
                .associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<NodeType> = Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<NodeType> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
