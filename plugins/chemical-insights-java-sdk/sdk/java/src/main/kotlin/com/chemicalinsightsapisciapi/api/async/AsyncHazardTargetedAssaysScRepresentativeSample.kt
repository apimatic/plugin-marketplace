package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.SearchScRepresentativeSampleByAeidError
import com.chemicalinsightsapisciapi.errors.SearchScRepresentativeSampleByCichemIdError
import com.chemicalinsightsapisciapi.models.ScRepresentativeSampleSearchResponse
import com.chemicalinsightsapisciapi.requests.SearchScRepresentativeSampleByAeidRequest
import com.chemicalinsightsapisciapi.requests.SearchScRepresentativeSampleByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Representative sc sample per (aeid, substance): consensus hitcall at lowest tested conc. */
class AsyncHazardTargetedAssaysScRepresentativeSample
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search sc representative sample by aeid
     *
     * Returns sc representative sample records for the given invitrodb assay endpoint id (aeid).
     */
    fun searchScRepresentativeSampleByAeid(
        request: SearchScRepresentativeSampleByAeidRequest
    ): CompletableFuture<ScRepresentativeSampleSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/representative/search/by-aeid/{aeid}"
                ),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScRepresentativeSampleSearchResponse>(),
            errorType = SearchScRepresentativeSampleByAeidError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search sc representative sample by aeid
     *
     * Returns sc representative sample records for the given invitrodb assay endpoint id (aeid).
     */
    fun searchScRepresentativeSampleByAeidAsResult(
        request: SearchScRepresentativeSampleByAeidRequest
    ): CompletableFuture<
        ApiResult<ScRepresentativeSampleSearchResponse, SearchScRepresentativeSampleByAeidError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/representative/search/by-aeid/{aeid}"
                ),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScRepresentativeSampleSearchResponse>(),
            errorType = SearchScRepresentativeSampleByAeidError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search sc representative sample by CIChem id
     *
     * Returns sc representative sample records for the given CIChem checksum chemical identifier.
     */
    fun searchScRepresentativeSampleByCichemId(
        request: SearchScRepresentativeSampleByCichemIdRequest
    ): CompletableFuture<ScRepresentativeSampleSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/representative/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScRepresentativeSampleSearchResponse>(),
            errorType = SearchScRepresentativeSampleByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search sc representative sample by CIChem id
     *
     * Returns sc representative sample records for the given CIChem checksum chemical identifier.
     */
    fun searchScRepresentativeSampleByCichemIdAsResult(
        request: SearchScRepresentativeSampleByCichemIdRequest
    ): CompletableFuture<
        ApiResult<ScRepresentativeSampleSearchResponse, SearchScRepresentativeSampleByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/representative/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScRepresentativeSampleSearchResponse>(),
            errorType = SearchScRepresentativeSampleByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
