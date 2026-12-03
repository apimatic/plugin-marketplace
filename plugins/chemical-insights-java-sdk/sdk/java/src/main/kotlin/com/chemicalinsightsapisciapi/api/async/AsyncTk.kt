package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.GetByCichemId5Error
import com.chemicalinsightsapisciapi.errors.GetMetricsError
import com.chemicalinsightsapisciapi.models.HttkMetricsResponse
import com.chemicalinsightsapisciapi.models.TkExecSummaryResponse
import com.chemicalinsightsapisciapi.requests.GetByCichemId5Request
import java.util.concurrent.CompletableFuture

/** Toxicokinetics (TK) executive summary data availability across multiple tables */
class AsyncTk internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search TK data availability by CiChem ID
     *
     * Returns a summary of TK data availability for a specific chemical identifier across multiple
     * tables. Checks existence in mv_chemicals, mv_httk, mv_invivo (human), mv_invivo (non-human),
     * and mv_ivive tables.
     */
    fun getByCichemId5(
        request: GetByCichemId5Request
    ): CompletableFuture<List<TkExecSummaryResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/ivive/tk/exec-summary/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<TkExecSummaryResponse>>(),
            errorType = GetByCichemId5Error.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search TK data availability by CiChem ID
     *
     * Returns a summary of TK data availability for a specific chemical identifier across multiple
     * tables. Checks existence in mv_chemicals, mv_httk, mv_invivo (human), mv_invivo (non-human),
     * and mv_ivive tables.
     */
    fun getByCichemId5AsResult(
        request: GetByCichemId5Request
    ): CompletableFuture<ApiResult<List<TkExecSummaryResponse>, GetByCichemId5Error>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/ivive/tk/exec-summary/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<TkExecSummaryResponse>>(),
            errorType = GetByCichemId5Error.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get HTTK and IVIVE metrics
     *
     * Returns aggregated metrics across HTTK and IVIVE data including unique chemical counts,
     * in-vivo data (human and animal), and HTTK measurements (measured and predicted).
     */
    fun getMetrics(): CompletableFuture<List<HttkMetricsResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/ivive/tk/exec-summary"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HttkMetricsResponse>>(),
            errorType = GetMetricsError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get HTTK and IVIVE metrics
     *
     * Returns aggregated metrics across HTTK and IVIVE data including unique chemical counts,
     * in-vivo data (human and animal), and HTTK measurements (measured and predicted).
     */
    fun getMetricsAsResult():
        CompletableFuture<ApiResult<List<HttkMetricsResponse>, GetMetricsError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/ivive/tk/exec-summary"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HttkMetricsResponse>>(),
            errorType = GetMetricsError.errorType,
            auth = AuthScheme.none(),
        )
}
