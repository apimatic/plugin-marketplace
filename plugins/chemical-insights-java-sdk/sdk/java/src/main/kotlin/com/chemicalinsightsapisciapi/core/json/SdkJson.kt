package com.chemicalinsightsapisciapi.core.json

import java.math.BigDecimal
import java.net.URI
import java.time.LocalDate
import java.time.OffsetDateTime
import java.util.UUID
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerializationStrategy
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.modules.SerializersModule

internal object SdkJson {
    val instance: Json = Json {
        encodeDefaults = false
        explicitNulls = true
        ignoreUnknownKeys = true
        isLenient = false
        coerceInputValues = false
        allowSpecialFloatingPointValues = false
        allowStructuredMapKeys = false
        prettyPrint = false
        useAlternativeNames = false
        serializersModule = serializersModule(Rfc3339DateTimeSerializer)
    }

    fun serializersModule(dateTime: KSerializer<OffsetDateTime>): SerializersModule =
        SerializersModule {
            contextual(OffsetDateTime::class, dateTime)
            contextual(LocalDate::class, IsoDateSerializer)
            contextual(BigDecimal::class, BigDecimalSerializer)
            contextual(UUID::class, UuidSerializer)
            contextual(URI::class, UriSerializer)
            contextual(ByteArray::class, Base64ByteArraySerializer)
        }

    /**
     * An `Any?` as a JSON tree, by runtime type: a generated type encodes itself, containers
     * recurse; no reflection.
     */
    fun toJsonElement(value: Any?): JsonElement =
        when (value) {
            null -> JsonNull
            is JsonElement -> value
            is JsonSerializable -> value.toJsonElement()
            is String -> JsonPrimitive(value)
            is Boolean -> JsonPrimitive(value)
            is Int,
            is Long,
            is Short,
            is Byte,
            is Double,
            is Float -> JsonPrimitive(value as Number)
            is BigDecimal -> encode(BigDecimalSerializer, value)
            is OffsetDateTime -> encode(Rfc3339DateTimeSerializer, value)
            is LocalDate -> encode(IsoDateSerializer, value)
            is UUID -> encode(UuidSerializer, value)
            is URI -> encode(UriSerializer, value)
            is ByteArray -> encode(Base64ByteArraySerializer, value)
            is Map<*, *> ->
                JsonObject(
                    value.entries.associate { (key, item) -> keyText(key) to toJsonElement(item) }
                )
            is Iterable<*> -> JsonArray(value.map(::toJsonElement))
            is Array<*> -> JsonArray(value.map(::toJsonElement))
            else ->
                throw IllegalArgumentException(
                    "Cannot encode a ${value.javaClass.name} as JSON: it is neither a generated type nor a wire value."
                )
        }

    /** A map key takes the same walk and must come out a JSON string or number. */
    private fun keyText(key: Any?): String {
        val element = toJsonElement(key)
        if (element is JsonNull || element !is JsonPrimitive) {
            throw IllegalArgumentException(
                "A map key must render as a JSON string or number; ${describe(key)} renders as $element."
            )
        }
        return if (element.isString) element.content else element.toString()
    }

    private fun describe(key: Any?): String = if (key == null) "null" else "a ${key.javaClass.name}"

    private fun <T> encode(serializer: SerializationStrategy<T>, value: T): JsonElement =
        instance.encodeToJsonElement(serializer, value)
}
