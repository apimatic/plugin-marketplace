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
import com.chemicalinsightsapisciapi.errors.CreateColumnsError
import com.chemicalinsightsapisciapi.errors.CreateGridError
import com.chemicalinsightsapisciapi.errors.GetByGridKeyError
import com.chemicalinsightsapisciapi.models.GridColumnCreatedResponse
import com.chemicalinsightsapisciapi.models.GridConfigResponse
import com.chemicalinsightsapisciapi.requests.CreateColumnsRequest
import com.chemicalinsightsapisciapi.requests.CreateGridRequest
import com.chemicalinsightsapisciapi.requests.GetByGridKeyRequest
import java.util.concurrent.CompletableFuture

/** Read and write access to UI grid configuration (grid metadata and column definitions). */
class AsyncGridConfig
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Create one or more columns for an existing grid
     *
     * Creates column definitions in ui.ui_grid_column for the given grid. Accepts a non-empty array
     * of column definitions. All columns are validated before any are inserted (all-or-nothing).
     * fieldName, displayOrder, and rowGroupIndex must be unique within the submitted array and
     * across existing columns.
     */
    fun createColumns(
        request: CreateColumnsRequest
    ): CompletableFuture<List<GridColumnCreatedResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/ui-config/grid/{gridKey}/columns"),
            templateParams = listOf(TemplateParam("gridKey", request.gridKey)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<GridColumnCreatedResponse>>(),
            errorType = CreateColumnsError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Create one or more columns for an existing grid
     *
     * Creates column definitions in ui.ui_grid_column for the given grid. Accepts a non-empty array
     * of column definitions. All columns are validated before any are inserted (all-or-nothing).
     * fieldName, displayOrder, and rowGroupIndex must be unique within the submitted array and
     * across existing columns.
     */
    fun createColumnsAsResult(
        request: CreateColumnsRequest
    ): CompletableFuture<ApiResult<List<GridColumnCreatedResponse>, CreateColumnsError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/ui-config/grid/{gridKey}/columns"),
            templateParams = listOf(TemplateParam("gridKey", request.gridKey)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<GridColumnCreatedResponse>>(),
            errorType = CreateColumnsError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Create a grid configuration
     *
     * Creates a new grid record in ui.ui_grid. Returns the created grid with an empty columns list.
     */
    fun createGrid(request: CreateGridRequest): CompletableFuture<GridConfigResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/ui-config/grid"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<GridConfigResponse>(),
            errorType = CreateGridError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Create a grid configuration
     *
     * Creates a new grid record in ui.ui_grid. Returns the created grid with an empty columns list.
     */
    fun createGridAsResult(
        request: CreateGridRequest
    ): CompletableFuture<ApiResult<GridConfigResponse, CreateGridError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/ui-config/grid"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<GridConfigResponse>(),
            errorType = CreateGridError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get grid configuration by grid key
     *
     * Returns the grid configuration including ordered active column definitions for the given
     * unique grid key. Only active grids and active columns are returned. Columns are ordered by
     * display order. When detailGridKey is set, the detail grid is loaded and included one level
     * deep.
     */
    fun getByGridKey(request: GetByGridKeyRequest): CompletableFuture<GridConfigResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/ui-config/grid/search/by-grid-key/{gridKey}"),
            templateParams = listOf(TemplateParam("gridKey", request.gridKey)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<GridConfigResponse>(),
            errorType = GetByGridKeyError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get grid configuration by grid key
     *
     * Returns the grid configuration including ordered active column definitions for the given
     * unique grid key. Only active grids and active columns are returned. Columns are ordered by
     * display order. When detailGridKey is set, the detail grid is loaded and included one level
     * deep.
     */
    fun getByGridKeyAsResult(
        request: GetByGridKeyRequest
    ): CompletableFuture<ApiResult<GridConfigResponse, GetByGridKeyError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/ui-config/grid/search/by-grid-key/{gridKey}"),
            templateParams = listOf(TemplateParam("gridKey", request.gridKey)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<GridConfigResponse>(),
            errorType = GetByGridKeyError.errorType,
            auth = AuthScheme.none(),
        )
}
