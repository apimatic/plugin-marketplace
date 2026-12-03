package com.chemicalinsightsapisciapi.core.enums

import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

abstract class IntEnum internal constructor(value: Long, known: Boolean) :
    TypedEnum<Long>(value, known) {

    @get:JvmName("value")
    val value: Long
        get() = rawValue

    fun hasValue(raw: Long): Boolean = rawValue == raw
}

internal abstract class IntEnumSerializer<TEnum : IntEnum>(
    known: Map<Long, TEnum>,
    unknown: (Long) -> TEnum,
) : TypedEnumSerializer<Long, TEnum>(PrimitiveKind.LONG, known, unknown) {

    override fun read(decoder: Decoder): Long = decoder.decodeLong()

    override fun write(encoder: Encoder, value: Long) = encoder.encodeLong(value)
}
