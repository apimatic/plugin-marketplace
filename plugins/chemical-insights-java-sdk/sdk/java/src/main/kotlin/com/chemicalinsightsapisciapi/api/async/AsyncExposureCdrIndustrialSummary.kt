package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.SearchCdrIndustrialSummaryByCichemIdError
import com.chemicalinsightsapisciapi.models.CdrIndustrialSummaryResponse
import com.chemicalinsightsapisciapi.requests.SearchCdrIndustrialSummaryByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Summary of industrial use North American Industry Classification System categories in EPA CDR */
class AsyncExposureCdrIndustrialSummary
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search CDR industrial summary by CIChem ID
     *
     * Returns summary of industrial use NAICS categories for a given Chemical Insights Registry of
     * Chemicals Identifier.
     */
    fun searchCdrIndustrialSummaryByCichemId(
        request: SearchCdrIndustrialSummaryByCichemIdRequest
    ): CompletableFuture<CdrIndustrialSummaryResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/cdr/industrial/summary/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrIndustrialSummaryResponse>(),
            errorType = SearchCdrIndustrialSummaryByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search CDR industrial summary by CIChem ID
     *
     * Returns summary of industrial use NAICS categories for a given Chemical Insights Registry of
     * Chemicals Identifier.
     */
    fun searchCdrIndustrialSummaryByCichemIdAsResult(
        request: SearchCdrIndustrialSummaryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<CdrIndustrialSummaryResponse, SearchCdrIndustrialSummaryByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/cdr/industrial/summary/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrIndustrialSummaryResponse>(),
            errorType = SearchCdrIndustrialSummaryByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
