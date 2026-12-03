package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.SearchMcRepresentativeSampleByAeidError
import com.chemicalinsightsapisciapi.models.McRepresentativeSampleSearchResponse
import com.chemicalinsightsapisciapi.requests.SearchMcRepresentativeSampleByAeidRequest
import java.util.concurrent.CompletableFuture

/** Representative mc sample per (aeid, substance): consensus active/inactive, single row. */
class AsyncHazardTargetedAssaysMcRepresentativeSample
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search mc representative sample by aeid
     *
     * Returns mc representative sample records for the given invitrodb assay endpoint id (aeid).
     */
    fun searchMcRepresentativeSampleByAeid(
        request: SearchMcRepresentativeSampleByAeidRequest
    ): CompletableFuture<McRepresentativeSampleSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/representative/search/by-aeid/{aeid}"
                ),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McRepresentativeSampleSearchResponse>(),
            errorType = SearchMcRepresentativeSampleByAeidError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search mc representative sample by aeid
     *
     * Returns mc representative sample records for the given invitrodb assay endpoint id (aeid).
     */
    fun searchMcRepresentativeSampleByAeidAsResult(
        request: SearchMcRepresentativeSampleByAeidRequest
    ): CompletableFuture<
        ApiResult<McRepresentativeSampleSearchResponse, SearchMcRepresentativeSampleByAeidError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/representative/search/by-aeid/{aeid}"
                ),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McRepresentativeSampleSearchResponse>(),
            errorType = SearchMcRepresentativeSampleByAeidError.errorType,
            auth = AuthScheme.none(),
        )
}
