package com.chemicalinsightsapisciapi.core.json

import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

/**
 * Descriptor and write come from the wrapped serializer; every decoded value passes through
 * [onRead] (kotlinx's "delegating serializer" shape).
 */
internal abstract class DelegatingSerializer<T>(
    private val delegate: KSerializer<T>,
    private val onRead: (T) -> T,
) : KSerializer<T> {

    override val descriptor: SerialDescriptor = delegate.descriptor

    override fun serialize(encoder: Encoder, value: T) = delegate.serialize(encoder, value)

    override fun deserialize(decoder: Decoder): T = onRead(delegate.deserialize(decoder))
}
