package com.chemicalinsightsapisciapi.core.json

import java.math.BigDecimal
import java.net.URI
import java.time.DateTimeException
import java.time.LocalDate
import java.time.OffsetDateTime
import java.util.Base64
import java.util.UUID
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonEncoder
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.JsonUnquotedLiteral

internal object Rfc3339DateTimeSerializer : KSerializer<OffsetDateTime> {
    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor(javaClass.name, PrimitiveKind.STRING)

    override fun serialize(encoder: Encoder, value: OffsetDateTime) =
        encoder.encodeString(DateTimeFormats.formatRfc3339(value))

    override fun deserialize(decoder: Decoder): OffsetDateTime =
        parsing(decoder.decodeString(), "an RFC 3339 date-time", DateTimeFormats::parseRfc3339)
}

internal object Rfc1123DateTimeSerializer : KSerializer<OffsetDateTime> {
    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor(javaClass.name, PrimitiveKind.STRING)

    override fun serialize(encoder: Encoder, value: OffsetDateTime) =
        encoder.encodeString(DateTimeFormats.formatRfc1123(value))

    override fun deserialize(decoder: Decoder): OffsetDateTime =
        parsing(decoder.decodeString(), "an RFC 1123 date-time", DateTimeFormats::parseRfc1123)
}

internal object UnixDateTimeSerializer : KSerializer<OffsetDateTime> {
    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor(javaClass.name, PrimitiveKind.LONG)

    override fun serialize(encoder: Encoder, value: OffsetDateTime) =
        encoder.encodeLong(DateTimeFormats.formatUnix(value))

    override fun deserialize(decoder: Decoder): OffsetDateTime {
        val element = decoder.asJsonDecoder(descriptor.serialName).decodeJsonElement()
        val primitive = element as? JsonPrimitive
        if (primitive == null || primitive is JsonNull)
            throw SerializationException("Expected a Unix timestamp but found $element")
        return parsing(primitive.content, "a Unix timestamp", DateTimeFormats::parseUnix)
    }
}

internal object IsoDateSerializer : KSerializer<LocalDate> {
    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor(javaClass.name, PrimitiveKind.STRING)

    override fun serialize(encoder: Encoder, value: LocalDate) =
        encoder.encodeString(DateTimeFormats.formatIsoDate(value))

    override fun deserialize(decoder: Decoder): LocalDate =
        parsing(decoder.decodeString(), "an ISO date", DateTimeFormats::parseIsoDate)
}

internal object BigDecimalSerializer : KSerializer<BigDecimal> {
    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor(javaClass.name, PrimitiveKind.STRING)

    override fun serialize(encoder: Encoder, value: BigDecimal) =
        encoder
            .asJsonEncoder(descriptor.serialName)
            .encodeJsonElement(JsonUnquotedLiteral(value.toPlainString()))

    override fun deserialize(decoder: Decoder): BigDecimal {
        val primitive =
            decoder.asJsonDecoder(descriptor.serialName).decodeJsonElement() as? JsonPrimitive
        if (primitive == null || primitive is JsonNull)
            throw SerializationException("Expected a decimal number")
        return parsing(primitive.content, "a decimal number", ::BigDecimal)
    }
}

internal object UuidSerializer : KSerializer<UUID> {
    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor(javaClass.name, PrimitiveKind.STRING)

    override fun serialize(encoder: Encoder, value: UUID) = encoder.encodeString(value.toString())

    override fun deserialize(decoder: Decoder): UUID =
        parsing(decoder.decodeString(), "a UUID", UUID::fromString)
}

internal object UriSerializer : KSerializer<URI> {
    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor(javaClass.name, PrimitiveKind.STRING)

    override fun serialize(encoder: Encoder, value: URI) = encoder.encodeString(value.toString())

    override fun deserialize(decoder: Decoder): URI =
        parsing(decoder.decodeString(), "a URI", URI::create)
}

internal object Base64ByteArraySerializer : KSerializer<ByteArray> {
    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor(javaClass.name, PrimitiveKind.STRING)

    override fun serialize(encoder: Encoder, value: ByteArray) =
        encoder.encodeString(Base64.getEncoder().encodeToString(value))

    override fun deserialize(decoder: Decoder): ByteArray =
        parsing(decoder.decodeString(), "base64", Base64.getDecoder()::decode)
}

private inline fun <T> parsing(text: String, format: String, parse: (String) -> T): T =
    try {
        parse(text)
    } catch (e: DateTimeException) {
        throw SerializationException("'$text' is not $format", e)
    } catch (e: IllegalArgumentException) {
        throw SerializationException("'$text' is not $format", e)
    }

private fun Decoder.asJsonDecoder(serialName: String): JsonDecoder =
    this as? JsonDecoder
        ?: throw SerializationException("$serialName can only be decoded from JSON")

private fun Encoder.asJsonEncoder(serialName: String): JsonEncoder =
    this as? JsonEncoder ?: throw SerializationException("$serialName can only be encoded to JSON")
