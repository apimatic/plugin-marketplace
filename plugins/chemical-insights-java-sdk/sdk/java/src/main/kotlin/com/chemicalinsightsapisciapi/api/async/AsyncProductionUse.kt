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
import com.chemicalinsightsapisciapi.errors.BatchProductionUseByCichemIdError
import com.chemicalinsightsapisciapi.errors.GetProductionUseByCichemIdError
import com.chemicalinsightsapisciapi.requests.BatchProductionUseByCichemIdRequest
import com.chemicalinsightsapisciapi.requests.GetProductionUseByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Chemical production and use volume data with min/central/max ranges */
class AsyncProductionUse
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Batch search production/use records by chemical IDs
     *
     * Returns production and use volume records for multiple chemical IDs. Supports projection
     * selection.
     */
    fun batchProductionUseByCichemId(
        request: BatchProductionUseByCichemIdRequest
    ): CompletableFuture<List<String>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/emission/production-use/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<String>>(),
            errorType = BatchProductionUseByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search production/use records by chemical IDs
     *
     * Returns production and use volume records for multiple chemical IDs. Supports projection
     * selection.
     */
    fun batchProductionUseByCichemIdAsResult(
        request: BatchProductionUseByCichemIdRequest
    ): CompletableFuture<ApiResult<List<String>, BatchProductionUseByCichemIdError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/emission/production-use/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<String>>(),
            errorType = BatchProductionUseByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search production/use records by chemical ID
     *
     * Returns production and use volume records for the given chemical ID. Supports optional
     * projection parameter to control response detail level.
     */
    fun getProductionUseByCichemId(
        request: GetProductionUseByCichemIdRequest
    ): CompletableFuture<List<String>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/emission/production-use/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<String>>(),
            errorType = GetProductionUseByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search production/use records by chemical ID
     *
     * Returns production and use volume records for the given chemical ID. Supports optional
     * projection parameter to control response detail level.
     */
    fun getProductionUseByCichemIdAsResult(
        request: GetProductionUseByCichemIdRequest
    ): CompletableFuture<ApiResult<List<String>, GetProductionUseByCichemIdError>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/emission/production-use/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<String>>(),
            errorType = GetProductionUseByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
