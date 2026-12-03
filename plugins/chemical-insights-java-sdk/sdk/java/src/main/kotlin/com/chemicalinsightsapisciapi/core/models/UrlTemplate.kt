package com.chemicalinsightsapisciapi.core.models

internal data class UrlTemplate(
    val baseUrl: String,
    val path: String,
    val variables: List<TemplateParam> = emptyList(),
)
