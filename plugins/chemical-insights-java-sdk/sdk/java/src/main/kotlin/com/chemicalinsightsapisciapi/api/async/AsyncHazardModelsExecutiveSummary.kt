package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.GetByCichemId2Error
import com.chemicalinsightsapisciapi.models.HazardModelsExecSummaryResponse
import com.chemicalinsightsapisciapi.requests.GetByCichemId2Request
import java.util.concurrent.CompletableFuture

/**
 * Executive summary of hazard model data availability and result classification across
 * bioactivity-based and structure-based models for a chemical
 */
class AsyncHazardModelsExecutiveSummary
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search hazard models executive summary by CIChem ID
     *
     * Returns a fixed-shape executive summary (always 5 rows) indicating data presence and result
     * classification for the following hazard models: ToxCast AR pathway model 2017, ToxCast ER
     * pathway model 2017, OPERA COMPARA, OPERA CERAPP, and OPERA CATMoS. Each row's 'present' is 1
     * when a positive (bioactivity models) or reliable (structure-based models) result is found,
     * otherwise 0.
     */
    fun getByCichemId2(
        request: GetByCichemId2Request
    ): CompletableFuture<List<HazardModelsExecSummaryResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/models/exec-summary/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HazardModelsExecSummaryResponse>>(),
            errorType = GetByCichemId2Error.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search hazard models executive summary by CIChem ID
     *
     * Returns a fixed-shape executive summary (always 5 rows) indicating data presence and result
     * classification for the following hazard models: ToxCast AR pathway model 2017, ToxCast ER
     * pathway model 2017, OPERA COMPARA, OPERA CERAPP, and OPERA CATMoS. Each row's 'present' is 1
     * when a positive (bioactivity models) or reliable (structure-based models) result is found,
     * otherwise 0.
     */
    fun getByCichemId2AsResult(
        request: GetByCichemId2Request
    ): CompletableFuture<ApiResult<List<HazardModelsExecSummaryResponse>, GetByCichemId2Error>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/models/exec-summary/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HazardModelsExecSummaryResponse>>(),
            errorType = GetByCichemId2Error.errorType,
            auth = AuthScheme.none(),
        )
}
