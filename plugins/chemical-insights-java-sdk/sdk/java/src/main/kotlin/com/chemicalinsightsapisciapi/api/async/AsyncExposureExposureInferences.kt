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
import com.chemicalinsightsapisciapi.errors.GetExposureInferencesByCichemIdError
import com.chemicalinsightsapisciapi.errors.GetExposureInferencesByCichemIdsError
import com.chemicalinsightsapisciapi.models.ExposureInferencesFullResponse
import com.chemicalinsightsapisciapi.requests.GetExposureInferencesByCichemIdRequest
import com.chemicalinsightsapisciapi.requests.GetExposureInferencesByCichemIdsRequest
import java.util.concurrent.CompletableFuture

/** Exposures inferred from biomonitoring */
class AsyncExposureExposureInferences
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Find exposure inferences by CiChem ID
     *
     * Returns exposure inference records for a given Chemical Insights Chemical Identifier.
     */
    fun getExposureInferencesByCichemId(
        request: GetExposureInferencesByCichemIdRequest
    ): CompletableFuture<List<ExposureInferencesFullResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/intake/inferences/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ExposureInferencesFullResponse>>(),
            errorType = GetExposureInferencesByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Find exposure inferences by CiChem ID
     *
     * Returns exposure inference records for a given Chemical Insights Chemical Identifier.
     */
    fun getExposureInferencesByCichemIdAsResult(
        request: GetExposureInferencesByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<ExposureInferencesFullResponse>, GetExposureInferencesByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/intake/inferences/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ExposureInferencesFullResponse>>(),
            errorType = GetExposureInferencesByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Find exposure inferences by list of CiChem IDs
     *
     * Returns exposure inference records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun getExposureInferencesByCichemIds(
        request: GetExposureInferencesByCichemIdsRequest
    ): CompletableFuture<List<ExposureInferencesFullResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/intake/inferences/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<ExposureInferencesFullResponse>>(),
            errorType = GetExposureInferencesByCichemIdsError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Find exposure inferences by list of CiChem IDs
     *
     * Returns exposure inference records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun getExposureInferencesByCichemIdsAsResult(
        request: GetExposureInferencesByCichemIdsRequest
    ): CompletableFuture<
        ApiResult<List<ExposureInferencesFullResponse>, GetExposureInferencesByCichemIdsError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/intake/inferences/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<ExposureInferencesFullResponse>>(),
            errorType = GetExposureInferencesByCichemIdsError.errorType,
            auth = AuthScheme.none(),
        )
}
