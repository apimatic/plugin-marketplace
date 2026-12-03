package com.chemicalinsightsapisciapi.core.enums

import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

abstract class StringEnum internal constructor(value: String, known: Boolean) :
    TypedEnum<String>(value, known) {

    @get:JvmName("value")
    val value: String
        get() = rawValue

    fun hasValue(raw: String): Boolean = rawValue == raw
}

internal abstract class StringEnumSerializer<TEnum : StringEnum>(
    known: Map<String, TEnum>,
    unknown: (String) -> TEnum,
) : TypedEnumSerializer<String, TEnum>(PrimitiveKind.STRING, known, unknown) {

    override fun read(decoder: Decoder): String = decoder.decodeString()

    override fun write(encoder: Encoder, value: String) = encoder.encodeString(value)
}
