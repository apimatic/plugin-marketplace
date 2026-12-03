package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.SearchScBioactivitySummaryByAssayListByAssayListIdError
import com.chemicalinsightsapisciapi.errors.SearchScBioactivitySummaryByAssayListByAssayListNameError
import com.chemicalinsightsapisciapi.errors.SearchScBioactivitySummaryByAssayListByCichemIdError
import com.chemicalinsightsapisciapi.models.ScBioactivitySummaryByAssayListSearchResponse
import com.chemicalinsightsapisciapi.requests.SearchScBioactivitySummaryByAssayListByAssayListIdRequest
import com.chemicalinsightsapisciapi.requests.SearchScBioactivitySummaryByAssayListByAssayListNameRequest
import com.chemicalinsightsapisciapi.requests.SearchScBioactivitySummaryByAssayListByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Per-substance x assay-list sc summary: tested/active counts, % active, % screened. */
class AsyncHazardTargetedAssaysScBioactivitySummaryByAssayList
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search sc bioactivity summary by assay list by assay list id
     *
     * Returns sc bioactivity summary by assay list records for the given invitrodb assay list
     * (collection) id (exact match).
     */
    fun searchScBioactivitySummaryByAssayListByAssayListId(
        request: SearchScBioactivitySummaryByAssayListByAssayListIdRequest
    ): CompletableFuture<ScBioactivitySummaryByAssayListSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/summary/assay-list/search/by-assay-list-id/{assayListId}"
                ),
            templateParams = listOf(TemplateParam("assayListId", request.assayListId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScBioactivitySummaryByAssayListSearchResponse>(),
            errorType = SearchScBioactivitySummaryByAssayListByAssayListIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search sc bioactivity summary by assay list by assay list id
     *
     * Returns sc bioactivity summary by assay list records for the given invitrodb assay list
     * (collection) id (exact match).
     */
    fun searchScBioactivitySummaryByAssayListByAssayListIdAsResult(
        request: SearchScBioactivitySummaryByAssayListByAssayListIdRequest
    ): CompletableFuture<
        ApiResult<
            ScBioactivitySummaryByAssayListSearchResponse,
            SearchScBioactivitySummaryByAssayListByAssayListIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/summary/assay-list/search/by-assay-list-id/{assayListId}"
                ),
            templateParams = listOf(TemplateParam("assayListId", request.assayListId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScBioactivitySummaryByAssayListSearchResponse>(),
            errorType = SearchScBioactivitySummaryByAssayListByAssayListIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search sc bioactivity summary by assay list by assay list name
     *
     * Returns sc bioactivity summary by assay list records whose assay collection (list) name
     * contains the given value, using a case-insensitive partial match (ILIKE).
     */
    fun searchScBioactivitySummaryByAssayListByAssayListName(
        request: SearchScBioactivitySummaryByAssayListByAssayListNameRequest
    ): CompletableFuture<ScBioactivitySummaryByAssayListSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/summary/assay-list/search/by-assay-list-name/{assayListName}"
                ),
            templateParams = listOf(TemplateParam("assayListName", request.assayListName)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScBioactivitySummaryByAssayListSearchResponse>(),
            errorType = SearchScBioactivitySummaryByAssayListByAssayListNameError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search sc bioactivity summary by assay list by assay list name
     *
     * Returns sc bioactivity summary by assay list records whose assay collection (list) name
     * contains the given value, using a case-insensitive partial match (ILIKE).
     */
    fun searchScBioactivitySummaryByAssayListByAssayListNameAsResult(
        request: SearchScBioactivitySummaryByAssayListByAssayListNameRequest
    ): CompletableFuture<
        ApiResult<
            ScBioactivitySummaryByAssayListSearchResponse,
            SearchScBioactivitySummaryByAssayListByAssayListNameError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/summary/assay-list/search/by-assay-list-name/{assayListName}"
                ),
            templateParams = listOf(TemplateParam("assayListName", request.assayListName)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScBioactivitySummaryByAssayListSearchResponse>(),
            errorType = SearchScBioactivitySummaryByAssayListByAssayListNameError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search sc bioactivity summary by assay list by CIChem id
     *
     * Returns sc bioactivity summary by assay list records for the given CIChem checksum chemical
     * identifier (exact match).
     */
    fun searchScBioactivitySummaryByAssayListByCichemId(
        request: SearchScBioactivitySummaryByAssayListByCichemIdRequest
    ): CompletableFuture<ScBioactivitySummaryByAssayListSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/summary/assay-list/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScBioactivitySummaryByAssayListSearchResponse>(),
            errorType = SearchScBioactivitySummaryByAssayListByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search sc bioactivity summary by assay list by CIChem id
     *
     * Returns sc bioactivity summary by assay list records for the given CIChem checksum chemical
     * identifier (exact match).
     */
    fun searchScBioactivitySummaryByAssayListByCichemIdAsResult(
        request: SearchScBioactivitySummaryByAssayListByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            ScBioactivitySummaryByAssayListSearchResponse,
            SearchScBioactivitySummaryByAssayListByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/summary/assay-list/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScBioactivitySummaryByAssayListSearchResponse>(),
            errorType = SearchScBioactivitySummaryByAssayListByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
