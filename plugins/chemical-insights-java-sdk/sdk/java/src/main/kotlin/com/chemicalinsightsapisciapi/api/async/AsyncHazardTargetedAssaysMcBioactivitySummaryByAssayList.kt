package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.SearchMcBioactivitySummaryByAssayListByAssayListIdError
import com.chemicalinsightsapisciapi.errors.SearchMcBioactivitySummaryByAssayListByAssayListNameError
import com.chemicalinsightsapisciapi.errors.SearchMcBioactivitySummaryByAssayListByCichemIdError
import com.chemicalinsightsapisciapi.models.McBioactivitySummaryByAssayListSearchResponse
import com.chemicalinsightsapisciapi.requests.SearchMcBioactivitySummaryByAssayListByAssayListIdRequest
import com.chemicalinsightsapisciapi.requests.SearchMcBioactivitySummaryByAssayListByAssayListNameRequest
import com.chemicalinsightsapisciapi.requests.SearchMcBioactivitySummaryByAssayListByCichemIdRequest
import java.util.concurrent.CompletableFuture

/**
 * Per-substance x assay-list mc summary: tested/active counts, % active, % screened, AC50
 * range/median.
 */
class AsyncHazardTargetedAssaysMcBioactivitySummaryByAssayList
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search mc bioactivity summary by assay list by assay list id
     *
     * Returns mc bioactivity summary by assay list records for the given invitrodb assay list
     * (collection) id (exact match).
     */
    fun searchMcBioactivitySummaryByAssayListByAssayListId(
        request: SearchMcBioactivitySummaryByAssayListByAssayListIdRequest
    ): CompletableFuture<McBioactivitySummaryByAssayListSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/summary/assay-list/search/by-assay-list-id/{assayListId}"
                ),
            templateParams = listOf(TemplateParam("assayListId", request.assayListId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McBioactivitySummaryByAssayListSearchResponse>(),
            errorType = SearchMcBioactivitySummaryByAssayListByAssayListIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search mc bioactivity summary by assay list by assay list id
     *
     * Returns mc bioactivity summary by assay list records for the given invitrodb assay list
     * (collection) id (exact match).
     */
    fun searchMcBioactivitySummaryByAssayListByAssayListIdAsResult(
        request: SearchMcBioactivitySummaryByAssayListByAssayListIdRequest
    ): CompletableFuture<
        ApiResult<
            McBioactivitySummaryByAssayListSearchResponse,
            SearchMcBioactivitySummaryByAssayListByAssayListIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/summary/assay-list/search/by-assay-list-id/{assayListId}"
                ),
            templateParams = listOf(TemplateParam("assayListId", request.assayListId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McBioactivitySummaryByAssayListSearchResponse>(),
            errorType = SearchMcBioactivitySummaryByAssayListByAssayListIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search mc bioactivity summary by assay list by assay list name
     *
     * Returns mc bioactivity summary by assay list records whose assay collection (list) name
     * contains the given value, using a case-insensitive partial match (ILIKE).
     */
    fun searchMcBioactivitySummaryByAssayListByAssayListName(
        request: SearchMcBioactivitySummaryByAssayListByAssayListNameRequest
    ): CompletableFuture<McBioactivitySummaryByAssayListSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/summary/assay-list/search/by-assay-list-name/{assayListName}"
                ),
            templateParams = listOf(TemplateParam("assayListName", request.assayListName)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McBioactivitySummaryByAssayListSearchResponse>(),
            errorType = SearchMcBioactivitySummaryByAssayListByAssayListNameError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search mc bioactivity summary by assay list by assay list name
     *
     * Returns mc bioactivity summary by assay list records whose assay collection (list) name
     * contains the given value, using a case-insensitive partial match (ILIKE).
     */
    fun searchMcBioactivitySummaryByAssayListByAssayListNameAsResult(
        request: SearchMcBioactivitySummaryByAssayListByAssayListNameRequest
    ): CompletableFuture<
        ApiResult<
            McBioactivitySummaryByAssayListSearchResponse,
            SearchMcBioactivitySummaryByAssayListByAssayListNameError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/summary/assay-list/search/by-assay-list-name/{assayListName}"
                ),
            templateParams = listOf(TemplateParam("assayListName", request.assayListName)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McBioactivitySummaryByAssayListSearchResponse>(),
            errorType = SearchMcBioactivitySummaryByAssayListByAssayListNameError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search mc bioactivity summary by assay list by CIChem id
     *
     * Returns mc bioactivity summary by assay list records for the given CIChem checksum chemical
     * identifier (exact match).
     */
    fun searchMcBioactivitySummaryByAssayListByCichemId(
        request: SearchMcBioactivitySummaryByAssayListByCichemIdRequest
    ): CompletableFuture<McBioactivitySummaryByAssayListSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/summary/assay-list/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McBioactivitySummaryByAssayListSearchResponse>(),
            errorType = SearchMcBioactivitySummaryByAssayListByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search mc bioactivity summary by assay list by CIChem id
     *
     * Returns mc bioactivity summary by assay list records for the given CIChem checksum chemical
     * identifier (exact match).
     */
    fun searchMcBioactivitySummaryByAssayListByCichemIdAsResult(
        request: SearchMcBioactivitySummaryByAssayListByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            McBioactivitySummaryByAssayListSearchResponse,
            SearchMcBioactivitySummaryByAssayListByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/summary/assay-list/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McBioactivitySummaryByAssayListSearchResponse>(),
            errorType = SearchMcBioactivitySummaryByAssayListByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
