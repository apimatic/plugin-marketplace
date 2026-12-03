package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.SearchPucDefinitionsByPucShortError
import com.chemicalinsightsapisciapi.models.PucDefinitionDetailSearchResponse
import com.chemicalinsightsapisciapi.requests.SearchPucDefinitionsByPucShortRequest
import java.util.concurrent.CompletableFuture

/** Product Use Category definitions */
class AsyncExposureUsePucDefinitions
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search PUC definitions by short name
     *
     * Returns PUC definition records for a given PUC short name value (exact match, uses index).
     */
    fun searchPucDefinitionsByPucShort(
        request: SearchPucDefinitionsByPucShortRequest
    ): CompletableFuture<PucDefinitionDetailSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/use/puc-definitions/search/by-puc-short/{pucShort}"),
            templateParams = listOf(TemplateParam("pucShort", request.pucShort)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PucDefinitionDetailSearchResponse>(),
            errorType = SearchPucDefinitionsByPucShortError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search PUC definitions by short name
     *
     * Returns PUC definition records for a given PUC short name value (exact match, uses index).
     */
    fun searchPucDefinitionsByPucShortAsResult(
        request: SearchPucDefinitionsByPucShortRequest
    ): CompletableFuture<
        ApiResult<PucDefinitionDetailSearchResponse, SearchPucDefinitionsByPucShortError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/use/puc-definitions/search/by-puc-short/{pucShort}"),
            templateParams = listOf(TemplateParam("pucShort", request.pucShort)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PucDefinitionDetailSearchResponse>(),
            errorType = SearchPucDefinitionsByPucShortError.errorType,
            auth = AuthScheme.none(),
        )
}
