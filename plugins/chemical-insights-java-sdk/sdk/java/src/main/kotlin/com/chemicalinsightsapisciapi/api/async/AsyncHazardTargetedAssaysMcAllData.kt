package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.SearchMcAllDataByAeidError
import com.chemicalinsightsapisciapi.errors.SearchMcAllDataByCichemIdError
import com.chemicalinsightsapisciapi.models.McAllDataSearchResponse
import com.chemicalinsightsapisciapi.requests.SearchMcAllDataByAeidRequest
import com.chemicalinsightsapisciapi.requests.SearchMcAllDataByCichemIdRequest
import java.util.concurrent.CompletableFuture

/**
 * Multi-concentration (mc) level-5 data joined to annotations, cytotox and AEDs; one row per mc5
 * sample/endpoint.
 */
class AsyncHazardTargetedAssaysMcAllData
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search mc all data by aeid
     *
     * Returns mc all data records for the given invitrodb assay endpoint id (aeid).
     */
    fun searchMcAllDataByAeid(
        request: SearchMcAllDataByAeidRequest
    ): CompletableFuture<McAllDataSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/bioactivity/mc/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McAllDataSearchResponse>(),
            errorType = SearchMcAllDataByAeidError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search mc all data by aeid
     *
     * Returns mc all data records for the given invitrodb assay endpoint id (aeid).
     */
    fun searchMcAllDataByAeidAsResult(
        request: SearchMcAllDataByAeidRequest
    ): CompletableFuture<ApiResult<McAllDataSearchResponse, SearchMcAllDataByAeidError>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/bioactivity/mc/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McAllDataSearchResponse>(),
            errorType = SearchMcAllDataByAeidError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search mc all data by CIChem id
     *
     * Returns mc all data records for the given CIChem checksum chemical identifier.
     */
    fun searchMcAllDataByCichemId(
        request: SearchMcAllDataByCichemIdRequest
    ): CompletableFuture<McAllDataSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McAllDataSearchResponse>(),
            errorType = SearchMcAllDataByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search mc all data by CIChem id
     *
     * Returns mc all data records for the given CIChem checksum chemical identifier.
     */
    fun searchMcAllDataByCichemIdAsResult(
        request: SearchMcAllDataByCichemIdRequest
    ): CompletableFuture<ApiResult<McAllDataSearchResponse, SearchMcAllDataByCichemIdError>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McAllDataSearchResponse>(),
            errorType = SearchMcAllDataByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
