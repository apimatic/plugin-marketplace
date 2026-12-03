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
import com.chemicalinsightsapisciapi.errors.BatchEmissionByCichemIdError
import com.chemicalinsightsapisciapi.errors.GetEmissionByCichemIdError
import com.chemicalinsightsapisciapi.requests.BatchEmissionByCichemIdRequest
import com.chemicalinsightsapisciapi.requests.GetEmissionByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Chemical emission data by compartment and activity */
class AsyncEmission
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Batch search emissions by chemical IDs
     *
     * Returns emission records for multiple chemical IDs. Supports projection selection.
     */
    fun batchEmissionByCichemId(
        request: BatchEmissionByCichemIdRequest
    ): CompletableFuture<List<String>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/emission/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<String>>(),
            errorType = BatchEmissionByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search emissions by chemical IDs
     *
     * Returns emission records for multiple chemical IDs. Supports projection selection.
     */
    fun batchEmissionByCichemIdAsResult(
        request: BatchEmissionByCichemIdRequest
    ): CompletableFuture<ApiResult<List<String>, BatchEmissionByCichemIdError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/emission/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<String>>(),
            errorType = BatchEmissionByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search emissions by chemical ID
     *
     * Returns emission records for the given chemical ID. Supports optional projection parameter to
     * control response detail level.
     */
    fun getEmissionByCichemId(
        request: GetEmissionByCichemIdRequest
    ): CompletableFuture<List<String>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/emission/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<String>>(),
            errorType = GetEmissionByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search emissions by chemical ID
     *
     * Returns emission records for the given chemical ID. Supports optional projection parameter to
     * control response detail level.
     */
    fun getEmissionByCichemIdAsResult(
        request: GetEmissionByCichemIdRequest
    ): CompletableFuture<ApiResult<List<String>, GetEmissionByCichemIdError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/emission/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<String>>(),
            errorType = GetEmissionByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
