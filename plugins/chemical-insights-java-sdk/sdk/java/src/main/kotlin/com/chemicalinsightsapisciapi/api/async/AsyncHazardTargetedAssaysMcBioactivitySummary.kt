package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.SearchMcBioactivitySummaryByCichemIdError
import com.chemicalinsightsapisciapi.models.McBioactivitySummarySearchResponse
import com.chemicalinsightsapisciapi.requests.SearchMcBioactivitySummaryByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Per-substance mc summary: tested/active endpoint counts, % active, AC50 range/median. */
class AsyncHazardTargetedAssaysMcBioactivitySummary
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search mc bioactivity summary by CIChem id
     *
     * Returns mc bioactivity summary records for the given CIChem checksum chemical identifier.
     */
    fun searchMcBioactivitySummaryByCichemId(
        request: SearchMcBioactivitySummaryByCichemIdRequest
    ): CompletableFuture<McBioactivitySummarySearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/summary/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McBioactivitySummarySearchResponse>(),
            errorType = SearchMcBioactivitySummaryByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search mc bioactivity summary by CIChem id
     *
     * Returns mc bioactivity summary records for the given CIChem checksum chemical identifier.
     */
    fun searchMcBioactivitySummaryByCichemIdAsResult(
        request: SearchMcBioactivitySummaryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<McBioactivitySummarySearchResponse, SearchMcBioactivitySummaryByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/summary/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McBioactivitySummarySearchResponse>(),
            errorType = SearchMcBioactivitySummaryByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
