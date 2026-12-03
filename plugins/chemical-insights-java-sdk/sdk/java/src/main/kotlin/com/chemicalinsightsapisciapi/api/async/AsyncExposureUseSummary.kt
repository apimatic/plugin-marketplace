package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.GetExposureUseSummaryByCichemIdError
import com.chemicalinsightsapisciapi.models.ExposureUseSummaryResponse
import com.chemicalinsightsapisciapi.requests.GetExposureUseSummaryByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Executive summary statistics aggregating exposure-use data across multiple sources */
class AsyncExposureUseSummary
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Get exposure-use executive summary by CIChem ID
     *
     * Returns an executive summary of exposure-use data for a given Chemical Insights Registry of
     * Chemicals Identifier. The summary includes aggregated counts across multiple data sources:
     * - Product Use Categories
     * - CDR Consumer Categories
     * - CDR NAICS Codes
     * - Products
     * - Reported Functions
     * - Predicted Functions (probability > 0.9)
     * - List Presence Keywords
     *
     * Results are ordered by display_order for consistent UI presentation.
     */
    fun getExposureUseSummaryByCichemId(
        request: GetExposureUseSummaryByCichemIdRequest
    ): CompletableFuture<List<ExposureUseSummaryResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ExposureUseSummaryResponse>>(),
            errorType = GetExposureUseSummaryByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get exposure-use executive summary by CIChem ID
     *
     * Returns an executive summary of exposure-use data for a given Chemical Insights Registry of
     * Chemicals Identifier. The summary includes aggregated counts across multiple data sources:
     * - Product Use Categories
     * - CDR Consumer Categories
     * - CDR NAICS Codes
     * - Products
     * - Reported Functions
     * - Predicted Functions (probability > 0.9)
     * - List Presence Keywords
     *
     * Results are ordered by display_order for consistent UI presentation.
     */
    fun getExposureUseSummaryByCichemIdAsResult(
        request: GetExposureUseSummaryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<ExposureUseSummaryResponse>, GetExposureUseSummaryByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ExposureUseSummaryResponse>>(),
            errorType = GetExposureUseSummaryByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
