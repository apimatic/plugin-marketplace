package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.request.JsonRequest
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.SearchExposurePathwaysBatchByCichemIdError
import com.chemicalinsightsapisciapi.errors.SearchExposurePathwaysByCichemIdError
import com.chemicalinsightsapisciapi.models.ExposurePathwaysFullSearchResponse
import com.chemicalinsightsapisciapi.requests.SearchExposurePathwaysBatchByCichemIdRequest
import com.chemicalinsightsapisciapi.requests.SearchExposurePathwaysByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Predicted exposure pathway probabilities from the SEEM framework for chemicals */
class AsyncExposureIntakeExposurePathways
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Batch search exposure pathways by cichem_id
     *
     * Returns exposure pathway records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun searchExposurePathwaysBatchByCichemId(
        request: SearchExposurePathwaysBatchByCichemIdRequest
    ): CompletableFuture<ExposurePathwaysFullSearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/intake/pathways/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ExposurePathwaysFullSearchResponse>(),
            errorType = SearchExposurePathwaysBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search exposure pathways by cichem_id
     *
     * Returns exposure pathway records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun searchExposurePathwaysBatchByCichemIdAsResult(
        request: SearchExposurePathwaysBatchByCichemIdRequest
    ): CompletableFuture<
        ApiResult<ExposurePathwaysFullSearchResponse, SearchExposurePathwaysBatchByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/intake/pathways/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ExposurePathwaysFullSearchResponse>(),
            errorType = SearchExposurePathwaysBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search exposure pathways by CiChem ID
     *
     * Returns predicted exposure pathway probabilities for a given Chemical Insights Chemical
     * Identifier.
     */
    fun searchExposurePathwaysByCichemId(
        request: SearchExposurePathwaysByCichemIdRequest
    ): CompletableFuture<ExposurePathwaysFullSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/intake/pathways/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ExposurePathwaysFullSearchResponse>(),
            errorType = SearchExposurePathwaysByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search exposure pathways by CiChem ID
     *
     * Returns predicted exposure pathway probabilities for a given Chemical Insights Chemical
     * Identifier.
     */
    fun searchExposurePathwaysByCichemIdAsResult(
        request: SearchExposurePathwaysByCichemIdRequest
    ): CompletableFuture<
        ApiResult<ExposurePathwaysFullSearchResponse, SearchExposurePathwaysByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/intake/pathways/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ExposurePathwaysFullSearchResponse>(),
            errorType = SearchExposurePathwaysByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
