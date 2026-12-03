package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.GetExposureIntakeSummaryByCichemIdError
import com.chemicalinsightsapisciapi.models.ExposureIntakeSummaryResponse
import com.chemicalinsightsapisciapi.requests.GetExposureIntakeSummaryByCichemIdRequest
import java.util.concurrent.CompletableFuture

/**
 * Exposure intake data combining prediction and inference data for Total demographic using
 * SEEM3-Consensus method
 */
class AsyncExposureIntakeSummary
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Get exposure-intake summary by CIChem ID
     *
     * Returns exposure-intake data for a given Chemical Insights Registry of Chemicals Identifier.
     * The data combines exposure predictions with exposure inferences for the Total demographic
     * using the SEEM3-Consensus method.
     *
     * The response includes:
     * - Percentile and rank values from both inference and prediction data
     * - 50th percentile (p50) exposure values from both sources
     * - Chemical identifier, method, and demographic information
     *
     * Returns an empty list if no data is found for the given CIChem ID.
     */
    fun getExposureIntakeSummaryByCichemId(
        request: GetExposureIntakeSummaryByCichemIdRequest
    ): CompletableFuture<List<ExposureIntakeSummaryResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/intake/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ExposureIntakeSummaryResponse>>(),
            errorType = GetExposureIntakeSummaryByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get exposure-intake summary by CIChem ID
     *
     * Returns exposure-intake data for a given Chemical Insights Registry of Chemicals Identifier.
     * The data combines exposure predictions with exposure inferences for the Total demographic
     * using the SEEM3-Consensus method.
     *
     * The response includes:
     * - Percentile and rank values from both inference and prediction data
     * - 50th percentile (p50) exposure values from both sources
     * - Chemical identifier, method, and demographic information
     *
     * Returns an empty list if no data is found for the given CIChem ID.
     */
    fun getExposureIntakeSummaryByCichemIdAsResult(
        request: GetExposureIntakeSummaryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<ExposureIntakeSummaryResponse>, GetExposureIntakeSummaryByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/intake/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ExposureIntakeSummaryResponse>>(),
            errorType = GetExposureIntakeSummaryByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
