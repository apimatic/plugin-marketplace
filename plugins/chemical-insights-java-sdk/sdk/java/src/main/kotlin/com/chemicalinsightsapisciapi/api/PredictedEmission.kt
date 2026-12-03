package com.chemicalinsightsapisciapi.api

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

/** Predicted chemical emission data by compartment and activity */
class PredictedEmission
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Batch search predicted emissions by chemical IDs
     *
     * Returns predicted emission records for multiple chemical IDs. Supports projection selection.
     */
    fun batchPredictedEmissionByCichemId(
        request: BatchPredictedEmissionByCichemIdRequest
    ): List<String> =
        rawClient.execute(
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
    ): ApiResult<List<String>, BatchPredictedEmissionByCichemIdError> =
        rawClient.executeResult(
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
    ): List<String> =
        rawClient.execute(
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
    ): ApiResult<List<String>, GetPredictedEmissionByCichemIdError> =
        rawClient.executeResult(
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
