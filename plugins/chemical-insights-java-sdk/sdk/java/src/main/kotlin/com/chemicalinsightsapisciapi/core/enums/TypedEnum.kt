package com.chemicalinsightsapisciapi.core.enums

import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

sealed class TypedEnum<TValue>(
    internal val rawValue: TValue,
    private val known: Boolean,
) {

    fun isKnown(): Boolean = known

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is TypedEnum<*> && other.javaClass == javaClass && other.rawValue == rawValue)

    final override fun hashCode(): Int = rawValue.hashCode()

    final override fun toString(): String = rawValue.toString()
}

internal abstract class TypedEnumSerializer<TValue, TEnum : TypedEnum<TValue>>(
    kind: PrimitiveKind,
    private val known: Map<TValue, TEnum>,
    private val unknown: (TValue) -> TEnum,
) : KSerializer<TEnum> {

    final override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor(javaClass.name, kind)

    protected abstract fun read(decoder: Decoder): TValue

    protected abstract fun write(encoder: Encoder, value: TValue)

    final override fun serialize(encoder: Encoder, value: TEnum) = write(encoder, value.rawValue)

    final override fun deserialize(decoder: Decoder): TEnum =
        read(decoder).let { raw -> known[raw] ?: unknown(raw) }
}
