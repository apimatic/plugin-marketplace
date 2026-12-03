package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.SearchBioactivityByAeidError
import com.chemicalinsightsapisciapi.models.BioactivitySearchResponse
import com.chemicalinsightsapisciapi.requests.SearchBioactivityByAeidRequest
import java.util.concurrent.CompletableFuture

/**
 * Per mc endpoint bioactivity with sc representative overlay, AEDs, cytotox and assay annotations.
 */
class AsyncHazardTargetedAssaysBioactivity
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search bioactivity by aeid
     *
     * Returns bioactivity records for the given invitrodb assay endpoint id (aeid).
     */
    fun searchBioactivityByAeid(
        request: SearchBioactivityByAeidRequest
    ): CompletableFuture<BioactivitySearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/bioactivity/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivitySearchResponse>(),
            errorType = SearchBioactivityByAeidError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search bioactivity by aeid
     *
     * Returns bioactivity records for the given invitrodb assay endpoint id (aeid).
     */
    fun searchBioactivityByAeidAsResult(
        request: SearchBioactivityByAeidRequest
    ): CompletableFuture<ApiResult<BioactivitySearchResponse, SearchBioactivityByAeidError>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/bioactivity/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivitySearchResponse>(),
            errorType = SearchBioactivityByAeidError.errorType,
            auth = AuthScheme.none(),
        )
}
