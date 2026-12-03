package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.SearchCdrConsumerSummaryByCichemIdError
import com.chemicalinsightsapisciapi.models.CdrConsumerSummaryResponse
import com.chemicalinsightsapisciapi.requests.SearchCdrConsumerSummaryByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Summary of commercial or consumer use categories in EPA CDR */
class AsyncExposureCdrConsumerSummary
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search CDR consumer summary by CIChem ID
     *
     * Returns summary of commercial or consumer use categories for a given Chemical Insights
     * Registry of Chemicals Identifier.
     */
    fun searchCdrConsumerSummaryByCichemId(
        request: SearchCdrConsumerSummaryByCichemIdRequest
    ): CompletableFuture<CdrConsumerSummaryResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/cdr/consumer/summary/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrConsumerSummaryResponse>(),
            errorType = SearchCdrConsumerSummaryByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search CDR consumer summary by CIChem ID
     *
     * Returns summary of commercial or consumer use categories for a given Chemical Insights
     * Registry of Chemicals Identifier.
     */
    fun searchCdrConsumerSummaryByCichemIdAsResult(
        request: SearchCdrConsumerSummaryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<CdrConsumerSummaryResponse, SearchCdrConsumerSummaryByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/cdr/consumer/summary/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrConsumerSummaryResponse>(),
            errorType = SearchCdrConsumerSummaryByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
