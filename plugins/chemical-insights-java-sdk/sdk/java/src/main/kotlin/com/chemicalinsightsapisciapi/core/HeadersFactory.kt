package com.chemicalinsightsapisciapi.core

import com.chemicalinsightsapisciapi.core.models.HeaderParam
import java.util.Locale

internal class HeadersFactory(private val defaultParams: List<HeaderParam> = emptyList()) {

    fun create(headerParams: List<HeaderParam>): List<Pair<String, String>> {
        val merged = LinkedHashMap<String, HeaderParam>()
        for ((header, value) in defaultParams + headerParams) {
            if (value == null) continue
            val key = header.lowercase(Locale.ROOT)
            merged[key] = HeaderParam(merged[key]?.key ?: header, value)
        }
        return buildList {
            for (header in merged.values) {
                val items = ParameterFlattener.flatten(header.value)
                if (items.isEmpty()) continue
                val separator = if (header.key.equals("Cookie", ignoreCase = true)) "; " else ","
                add(header.key to items.joinToString(separator))
            }
        }
    }
}
