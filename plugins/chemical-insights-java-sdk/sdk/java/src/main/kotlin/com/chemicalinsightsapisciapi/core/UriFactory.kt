package com.chemicalinsightsapisciapi.core

import com.chemicalinsightsapisciapi.core.models.Param
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.models.UrlTemplate
import java.net.URI

internal class UriFactory(
    private val templateParameterFactory: TemplateParameterFactory,
    private val queryParameterFactory: QueryParameterFactory,
) {

    fun create(
        urlTemplate: UrlTemplate,
        templateParams: List<TemplateParam>,
        queryParams: List<Param>,
    ): URI {
        val hostPath = templateParameterFactory.create(urlTemplate, templateParams)
        val query = queryParameterFactory.serialize(queryParams)
        return URI.create(if (query.isEmpty()) hostPath else "$hostPath?$query")
    }
}

internal class TemplateParameterFactory(
    private val defaultParams: List<TemplateParam> = emptyList()
) {

    fun create(urlTemplate: UrlTemplate, templateParams: List<TemplateParam>): String {
        val baseUrl = urlTemplate.baseUrl.expand(urlTemplate.variables)
        val path = urlTemplate.path.expand(templateParams + defaultParams)
        return baseUrl.trimEnd('/') + "/" + path.trimStart('/')
    }

    private fun String.expand(params: List<TemplateParam>): String =
        params.fold(this) { template, (key, value) ->
            template.replace(
                "{$key}",
                ParameterFlattener.flatten(value).joinToString(",", transform = ::percentEncode),
            )
        }
}

internal class QueryParameterFactory(private val defaultParams: List<Param> = emptyList()) {

    fun serialize(queryParams: List<Param>): String =
        (defaultParams + queryParams).flatMap(ParameterFlattener::flatten).joinToString("&") { field
            ->
            val delimiter = if (field.delimiter == ",") "," else percentEncode(field.delimiter)
            val value = field.items.joinToString(delimiter, transform = ::percentEncode)
            "${percentEncode(field.key)}=$value"
        }
}
