package com.chemicalinsightsapisciapi.core.models

internal data class MultipartParam(
    val key: String?,
    val value: Any?,
    val contentType: String? = null,
) {
    constructor(value: Any?) : this(null, value)
}
