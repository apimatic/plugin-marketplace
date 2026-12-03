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
import com.chemicalinsightsapisciapi.errors.SearchHtppCategoryBatchByCichemIdError
import com.chemicalinsightsapisciapi.errors.SearchHtppCategoryByCichemIdError
import com.chemicalinsightsapisciapi.models.HtppCategorySummaryResponse
import com.chemicalinsightsapisciapi.requests.SearchHtppCategoryBatchByCichemIdRequest
import com.chemicalinsightsapisciapi.requests.SearchHtppCategoryByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** HTPP (High-Throughput Phenotypic Profiling) category-level profiling data */
class AsyncHtppCategorySummary
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Batch search HTPP category by cichem_id
     *
     * Returns HTPP category records for a batch of Chemical Insights Unique Chemical IDs.
     */
    fun searchHtppCategoryBatchByCichemId(
        request: SearchHtppCategoryBatchByCichemIdRequest
    ): CompletableFuture<List<HtppCategorySummaryResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/profiling/htpp/category/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<HtppCategorySummaryResponse>>(),
            errorType = SearchHtppCategoryBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search HTPP category by cichem_id
     *
     * Returns HTPP category records for a batch of Chemical Insights Unique Chemical IDs.
     */
    fun searchHtppCategoryBatchByCichemIdAsResult(
        request: SearchHtppCategoryBatchByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<HtppCategorySummaryResponse>, SearchHtppCategoryBatchByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/profiling/htpp/category/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<HtppCategorySummaryResponse>>(),
            errorType = SearchHtppCategoryBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search HTPP category by cichem_id
     *
     * Returns HTPP category records for one Chemical Insights Unique Chemical ID. Empty matches
     * return empty list.
     */
    fun searchHtppCategoryByCichemId(
        request: SearchHtppCategoryByCichemIdRequest
    ): CompletableFuture<List<HtppCategorySummaryResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/profiling/htpp/category/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HtppCategorySummaryResponse>>(),
            errorType = SearchHtppCategoryByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search HTPP category by cichem_id
     *
     * Returns HTPP category records for one Chemical Insights Unique Chemical ID. Empty matches
     * return empty list.
     */
    fun searchHtppCategoryByCichemIdAsResult(
        request: SearchHtppCategoryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<HtppCategorySummaryResponse>, SearchHtppCategoryByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/profiling/htpp/category/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HtppCategorySummaryResponse>>(),
            errorType = SearchHtppCategoryByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
