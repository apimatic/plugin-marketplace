package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.SearchScAllDataByAeidError
import com.chemicalinsightsapisciapi.errors.SearchScAllDataByCichemIdError
import com.chemicalinsightsapisciapi.models.ScAllDataSearchResponse
import com.chemicalinsightsapisciapi.requests.SearchScAllDataByAeidRequest
import com.chemicalinsightsapisciapi.requests.SearchScAllDataByCichemIdRequest
import java.util.concurrent.CompletableFuture

/**
 * Single-concentration (sc) points joined to chemical/sample and endpoint; one row per sc1 point.
 */
class AsyncHazardTargetedAssaysScAllData
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search sc all data by aeid
     *
     * Returns sc all data records for the given invitrodb assay endpoint id (aeid).
     */
    fun searchScAllDataByAeid(
        request: SearchScAllDataByAeidRequest
    ): CompletableFuture<ScAllDataSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/bioactivity/sc/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScAllDataSearchResponse>(),
            errorType = SearchScAllDataByAeidError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search sc all data by aeid
     *
     * Returns sc all data records for the given invitrodb assay endpoint id (aeid).
     */
    fun searchScAllDataByAeidAsResult(
        request: SearchScAllDataByAeidRequest
    ): CompletableFuture<ApiResult<ScAllDataSearchResponse, SearchScAllDataByAeidError>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/bioactivity/sc/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScAllDataSearchResponse>(),
            errorType = SearchScAllDataByAeidError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search sc all data by CIChem id
     *
     * Returns sc all data records for the given CIChem checksum chemical identifier.
     */
    fun searchScAllDataByCichemId(
        request: SearchScAllDataByCichemIdRequest
    ): CompletableFuture<ScAllDataSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScAllDataSearchResponse>(),
            errorType = SearchScAllDataByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search sc all data by CIChem id
     *
     * Returns sc all data records for the given CIChem checksum chemical identifier.
     */
    fun searchScAllDataByCichemIdAsResult(
        request: SearchScAllDataByCichemIdRequest
    ): CompletableFuture<ApiResult<ScAllDataSearchResponse, SearchScAllDataByCichemIdError>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScAllDataSearchResponse>(),
            errorType = SearchScAllDataByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
