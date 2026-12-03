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
import com.chemicalinsightsapisciapi.errors.BatchPredictedEmissionByCichemIdError
import com.chemicalinsightsapisciapi.errors.GetPredictedEmissionByCichemIdError
import com.chemicalinsightsapisciapi.requests.BatchPredictedEmissionByCichemIdRequest
import com.chemicalinsightsapisciapi.requests.GetPredictedEmissionByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Predicted chemical emission data by compartment and activity */
class AsyncPredictedEmission
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Batch search predicted emissions by chemical IDs
     *
     * Returns predicted emission records for multiple chemical IDs. Supports projection selection.
     */
    fun batchPredictedEmissionByCichemId(
        request: BatchPredictedEmissionByCichemIdRequest
    ): CompletableFuture<List<String>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/emission/predicted/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<String>>(),
            errorType = BatchPredictedEmissionByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search predicted emissions by chemical IDs
     *
     * Returns predicted emission records for multiple chemical IDs. Supports projection selection.
     */
    fun batchPredictedEmissionByCichemIdAsResult(
        request: BatchPredictedEmissionByCichemIdRequest
    ): CompletableFuture<ApiResult<List<String>, BatchPredictedEmissionByCichemIdError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/emission/predicted/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<String>>(),
            errorType = BatchPredictedEmissionByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search predicted emissions by chemical ID
     *
     * Returns predicted emission records for the given chemical ID. Supports optional projection
     * parameter to control response detail level.
     */
    fun getPredictedEmissionByCichemId(
        request: GetPredictedEmissionByCichemIdRequest
    ): CompletableFuture<List<String>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/emission/predicted/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<String>>(),
            errorType = GetPredictedEmissionByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search predicted emissions by chemical ID
     *
     * Returns predicted emission records for the given chemical ID. Supports optional projection
     * parameter to control response detail level.
     */
    fun getPredictedEmissionByCichemIdAsResult(
        request: GetPredictedEmissionByCichemIdRequest
    ): CompletableFuture<ApiResult<List<String>, GetPredictedEmissionByCichemIdError>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/emission/predicted/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<String>>(),
            errorType = GetPredictedEmissionByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
