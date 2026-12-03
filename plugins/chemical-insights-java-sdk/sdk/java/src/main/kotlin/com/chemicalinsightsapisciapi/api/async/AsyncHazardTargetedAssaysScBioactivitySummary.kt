package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.SearchScBioactivitySummaryByCichemIdError
import com.chemicalinsightsapisciapi.models.ScBioactivitySummarySearchResponse
import com.chemicalinsightsapisciapi.requests.SearchScBioactivitySummaryByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Per-substance sc summary: tested/active endpoint counts and % active. */
class AsyncHazardTargetedAssaysScBioactivitySummary
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search sc bioactivity summary by CIChem id
     *
     * Returns sc bioactivity summary records for the given CIChem checksum chemical identifier.
     */
    fun searchScBioactivitySummaryByCichemId(
        request: SearchScBioactivitySummaryByCichemIdRequest
    ): CompletableFuture<ScBioactivitySummarySearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/summary/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScBioactivitySummarySearchResponse>(),
            errorType = SearchScBioactivitySummaryByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search sc bioactivity summary by CIChem id
     *
     * Returns sc bioactivity summary records for the given CIChem checksum chemical identifier.
     */
    fun searchScBioactivitySummaryByCichemIdAsResult(
        request: SearchScBioactivitySummaryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<ScBioactivitySummarySearchResponse, SearchScBioactivitySummaryByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/summary/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScBioactivitySummarySearchResponse>(),
            errorType = SearchScBioactivitySummaryByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
