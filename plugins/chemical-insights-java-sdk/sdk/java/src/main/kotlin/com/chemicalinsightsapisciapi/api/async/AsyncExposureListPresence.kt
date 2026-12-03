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
import com.chemicalinsightsapisciapi.errors.GetListPresenceByCichemIdError
import com.chemicalinsightsapisciapi.errors.SearchListPresenceBatchByCichemIdError
import com.chemicalinsightsapisciapi.models.ListPresenceFullSearchResponse
import com.chemicalinsightsapisciapi.models.ListPresenceResponse
import com.chemicalinsightsapisciapi.requests.GetListPresenceByCichemIdRequest
import com.chemicalinsightsapisciapi.requests.SearchListPresenceBatchByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** List presence data for chemicals in CiExpo-Use */
class AsyncExposureListPresence
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search list presence data by CIChem ID
     *
     * Returns list presence data for a given Chemical Insights Registry of Chemicals Identifier.
     */
    fun getListPresenceByCichemId(
        request: GetListPresenceByCichemIdRequest
    ): CompletableFuture<ListPresenceResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/use/list-presence/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ListPresenceResponse>(),
            errorType = GetListPresenceByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search list presence data by CIChem ID
     *
     * Returns list presence data for a given Chemical Insights Registry of Chemicals Identifier.
     */
    fun getListPresenceByCichemIdAsResult(
        request: GetListPresenceByCichemIdRequest
    ): CompletableFuture<ApiResult<ListPresenceResponse, GetListPresenceByCichemIdError>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/use/list-presence/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ListPresenceResponse>(),
            errorType = GetListPresenceByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search list presence data by cichem_id
     *
     * Returns list presence data records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun searchListPresenceBatchByCichemId(
        request: SearchListPresenceBatchByCichemIdRequest
    ): CompletableFuture<ListPresenceFullSearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/list-presence/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ListPresenceFullSearchResponse>(),
            errorType = SearchListPresenceBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search list presence data by cichem_id
     *
     * Returns list presence data records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun searchListPresenceBatchByCichemIdAsResult(
        request: SearchListPresenceBatchByCichemIdRequest
    ): CompletableFuture<
        ApiResult<ListPresenceFullSearchResponse, SearchListPresenceBatchByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/list-presence/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ListPresenceFullSearchResponse>(),
            errorType = SearchListPresenceBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
