package com.chemicalinsightsapisciapi.core.json

import kotlinx.serialization.json.JsonElement

/**
 * Implemented by every generated type (model, enum, union root) so that a value held as `Any?` in a
 * parameter can be encoded when the flattener runs, through the serializer the type is bound with
 * rather than a lookup by class: the type encodes itself with its own `Serializer` and [SdkJson],
 * from inside its own class, where the serializer and the value have the same static type, so no
 * caller ever holds an erased serializer or casts. The port's `JsonConvertible` with the same
 * member, made internal; the member is hidden from Java with `@JvmSynthetic`, so no kotlinx type
 * reaches a Java caller.
 */
internal interface JsonSerializable {
    @JvmSynthetic fun toJsonElement(): JsonElement
}
