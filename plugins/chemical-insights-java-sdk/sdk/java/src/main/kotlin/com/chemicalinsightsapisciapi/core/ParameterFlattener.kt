package com.chemicalinsightsapisciapi.core

import com.chemicalinsightsapisciapi.core.json.SdkJson
import com.chemicalinsightsapisciapi.core.models.Param
import com.chemicalinsightsapisciapi.core.models.SerializationFormat
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

internal object ParameterFlattener {

    /**
     * The fields of a keyed parameter; a keyless parameter must be an object and spreads its
     * properties.
     */
    fun flatten(param: Param): List<Field> {
        val element = SdkJson.toJsonElement(param.value)
        val key =
            param.key
                ?: return when (element) {
                    is JsonNull -> emptyList()
                    is JsonObject ->
                        element.entries.flatMap { (name, value) ->
                            flatten(name, value, param.format)
                        }
                    is JsonArray ->
                        throw IllegalArgumentException(
                            "A keyless parameter must be an object; its value serialized as an array."
                        )
                    is JsonPrimitive ->
                        throw IllegalArgumentException(
                            "A keyless parameter must be an object; its value serialized as a primitive."
                        )
                }
        return flatten(key, element, param.format)
    }

    /**
     * The texts of a path or header value: one per item for an array of primitives, otherwise one
     * text.
     */
    fun flatten(value: Any?): List<String> =
        when (val element = SdkJson.toJsonElement(value)) {
            is JsonNull -> emptyList()
            is JsonObject -> listOf(element.toString())
            is JsonArray ->
                if (element.all { item -> item is JsonPrimitive }) element.map(::text)
                else listOf(element.toString())
            is JsonPrimitive -> listOf(text(element))
        }

    private fun flatten(
        key: String,
        element: JsonElement,
        format: SerializationFormat,
    ): List<Field> =
        when {
            isAbsent(element) -> emptyList()
            element is JsonArray ->
                when (format) {
                    is SerializationFormat.Delimited ->
                        listOf(Field(key, element.map(::text), format.delimiter))
                    is SerializationFormat.Repeated ->
                        element.flatMapIndexed { index, item ->
                            flatten(format.itemKey(key, index), item, format)
                        }
                }
            element is JsonObject ->
                when (format) {
                    is SerializationFormat.Delimited ->
                        listOf(
                            Field(
                                key,
                                element.entries
                                    .filterNot { (_, value) -> isAbsent(value) }
                                    .flatMap { (name, value) -> listOf(name, text(value)) },
                                format.delimiter,
                            )
                        )
                    is SerializationFormat.Repeated ->
                        element.entries.flatMap { (name, value) ->
                            flatten("$key[$name]", value, format)
                        }
                }
            else -> listOf(Field(key, listOf(text(element)), ""))
        }

    private fun isAbsent(element: JsonElement): Boolean =
        when (element) {
            is JsonNull -> true
            is JsonArray -> element.isEmpty()
            is JsonObject -> element.values.all(::isAbsent)
            is JsonPrimitive -> false
        }

    private fun text(element: JsonElement): String =
        when {
            isAbsent(element) -> ""
            element is JsonPrimitive && element.isString -> element.content
            else -> element.toString()
        }

    data class Field(val key: String, val items: List<String>, val delimiter: String) {
        val text: String
            get() = items.joinToString(delimiter)
    }
}
