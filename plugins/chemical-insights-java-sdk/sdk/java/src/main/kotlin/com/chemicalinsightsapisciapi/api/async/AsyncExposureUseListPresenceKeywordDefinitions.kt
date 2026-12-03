package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.SearchListPresenceKeywordDefinitionsByKeywordError
import com.chemicalinsightsapisciapi.models.ListPresenceKeywordDefinitionDetailSearchResponse
import com.chemicalinsightsapisciapi.requests.SearchListPresenceKeywordDefinitionsByKeywordRequest
import java.util.concurrent.CompletableFuture

/** List Presence Keyword definitions */
class AsyncExposureUseListPresenceKeywordDefinitions
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search list presence keyword definitions by keyword
     *
     * Returns list presence keyword definition records for a given list presence keyword value
     * (exact match).
     */
    fun searchListPresenceKeywordDefinitionsByKeyword(
        request: SearchListPresenceKeywordDefinitionsByKeywordRequest
    ): CompletableFuture<ListPresenceKeywordDefinitionDetailSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/list-presence/keyword-definitions/search/by-keyword/{keyword}"
                ),
            templateParams = listOf(TemplateParam("keyword", request.keyword)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ListPresenceKeywordDefinitionDetailSearchResponse>(),
            errorType = SearchListPresenceKeywordDefinitionsByKeywordError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search list presence keyword definitions by keyword
     *
     * Returns list presence keyword definition records for a given list presence keyword value
     * (exact match).
     */
    fun searchListPresenceKeywordDefinitionsByKeywordAsResult(
        request: SearchListPresenceKeywordDefinitionsByKeywordRequest
    ): CompletableFuture<
        ApiResult<
            ListPresenceKeywordDefinitionDetailSearchResponse,
            SearchListPresenceKeywordDefinitionsByKeywordError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/list-presence/keyword-definitions/search/by-keyword/{keyword}"
                ),
            templateParams = listOf(TemplateParam("keyword", request.keyword)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ListPresenceKeywordDefinitionDetailSearchResponse>(),
            errorType = SearchListPresenceKeywordDefinitionsByKeywordError.errorType,
            auth = AuthScheme.none(),
        )
}
