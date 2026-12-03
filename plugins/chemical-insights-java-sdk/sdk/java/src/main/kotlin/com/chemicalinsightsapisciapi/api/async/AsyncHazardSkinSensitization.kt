package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.Param
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.request.JsonRequest
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.SearchSkinSensitizationBatchByCichemIdError
import com.chemicalinsightsapisciapi.errors.SearchSkinSensitizationByCichemIdError
import com.chemicalinsightsapisciapi.errors.SearchSkinSensitizationError
import com.chemicalinsightsapisciapi.models.SkinSensitizationSummarySearchResponse
import com.chemicalinsightsapisciapi.requests.SearchSkinSensitizationBatchByCichemIdRequest
import com.chemicalinsightsapisciapi.requests.SearchSkinSensitizationByCichemIdRequest
import com.chemicalinsightsapisciapi.requests.SearchSkinSensitizationRequest
import java.util.concurrent.CompletableFuture

class AsyncHazardSkinSensitization
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search skin sensitization by indexed query parameters
     *
     * Returns all skin sensitization records filtered by cichem_id. Results have no guaranteed
     * order.
     */
    fun searchSkinSensitization(
        request: SearchSkinSensitizationRequest
    ): CompletableFuture<SkinSensitizationSummarySearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/skin-sensitization/search"),
            templateParams = emptyList(),
            queryParams = listOf(Param("cichemId", request.cichemId)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<SkinSensitizationSummarySearchResponse>(),
            errorType = SearchSkinSensitizationError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search skin sensitization by indexed query parameters
     *
     * Returns all skin sensitization records filtered by cichem_id. Results have no guaranteed
     * order.
     */
    fun searchSkinSensitizationAsResult(
        request: SearchSkinSensitizationRequest
    ): CompletableFuture<
        ApiResult<SkinSensitizationSummarySearchResponse, SearchSkinSensitizationError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/skin-sensitization/search"),
            templateParams = emptyList(),
            queryParams = listOf(Param("cichemId", request.cichemId)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<SkinSensitizationSummarySearchResponse>(),
            errorType = SearchSkinSensitizationError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search skin sensitization by cichem_id
     *
     * Returns all skin sensitization records for a batch of Chemical Insights Unique Chemical IDs.
     * Results have no guaranteed order.
     */
    fun searchSkinSensitizationBatchByCichemId(
        request: SearchSkinSensitizationBatchByCichemIdRequest
    ): CompletableFuture<SkinSensitizationSummarySearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/skin-sensitization/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<SkinSensitizationSummarySearchResponse>(),
            errorType = SearchSkinSensitizationBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search skin sensitization by cichem_id
     *
     * Returns all skin sensitization records for a batch of Chemical Insights Unique Chemical IDs.
     * Results have no guaranteed order.
     */
    fun searchSkinSensitizationBatchByCichemIdAsResult(
        request: SearchSkinSensitizationBatchByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            SkinSensitizationSummarySearchResponse,
            SearchSkinSensitizationBatchByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/skin-sensitization/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<SkinSensitizationSummarySearchResponse>(),
            errorType = SearchSkinSensitizationBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search skin sensitization by cichem_id
     *
     * Returns all skin sensitization records for one Chemical Insights Unique Chemical ID. Results
     * have no guaranteed order. Empty matches return data=[].
     */
    fun searchSkinSensitizationByCichemId(
        request: SearchSkinSensitizationByCichemIdRequest
    ): CompletableFuture<SkinSensitizationSummarySearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/skin-sensitization/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<SkinSensitizationSummarySearchResponse>(),
            errorType = SearchSkinSensitizationByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search skin sensitization by cichem_id
     *
     * Returns all skin sensitization records for one Chemical Insights Unique Chemical ID. Results
     * have no guaranteed order. Empty matches return data=[].
     */
    fun searchSkinSensitizationByCichemIdAsResult(
        request: SearchSkinSensitizationByCichemIdRequest
    ): CompletableFuture<
        ApiResult<SkinSensitizationSummarySearchResponse, SearchSkinSensitizationByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/skin-sensitization/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<SkinSensitizationSummarySearchResponse>(),
            errorType = SearchSkinSensitizationByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
