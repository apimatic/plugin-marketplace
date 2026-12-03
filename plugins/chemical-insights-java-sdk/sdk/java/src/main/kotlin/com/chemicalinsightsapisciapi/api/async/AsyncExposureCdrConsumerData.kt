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
import com.chemicalinsightsapisciapi.errors.SearchCdrConsumerDataBatchByCichemIdError
import com.chemicalinsightsapisciapi.errors.SearchCdrConsumerDataByCichemIdError
import com.chemicalinsightsapisciapi.models.CdrConsumerDataFullSearchResponse
import com.chemicalinsightsapisciapi.models.CdrConsumerDataResponse
import com.chemicalinsightsapisciapi.requests.SearchCdrConsumerDataBatchByCichemIdRequest
import com.chemicalinsightsapisciapi.requests.SearchCdrConsumerDataByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** EPA CDR Consumer and Commercial use data */
class AsyncExposureCdrConsumerData
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Batch search CDR consumer data by cichem_id
     *
     * Returns CDR consumer data records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun searchCdrConsumerDataBatchByCichemId(
        request: SearchCdrConsumerDataBatchByCichemIdRequest
    ): CompletableFuture<CdrConsumerDataFullSearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/cdr/consumer/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<CdrConsumerDataFullSearchResponse>(),
            errorType = SearchCdrConsumerDataBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search CDR consumer data by cichem_id
     *
     * Returns CDR consumer data records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun searchCdrConsumerDataBatchByCichemIdAsResult(
        request: SearchCdrConsumerDataBatchByCichemIdRequest
    ): CompletableFuture<
        ApiResult<CdrConsumerDataFullSearchResponse, SearchCdrConsumerDataBatchByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/cdr/consumer/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<CdrConsumerDataFullSearchResponse>(),
            errorType = SearchCdrConsumerDataBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search CDR consumer data by CIChem ID
     *
     * Returns CDR consumer and commercial use data for a given Chemical Insights Registry of
     * Chemicals Identifier.
     */
    fun searchCdrConsumerDataByCichemId(
        request: SearchCdrConsumerDataByCichemIdRequest
    ): CompletableFuture<CdrConsumerDataResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/use/cdr/consumer/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrConsumerDataResponse>(),
            errorType = SearchCdrConsumerDataByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search CDR consumer data by CIChem ID
     *
     * Returns CDR consumer and commercial use data for a given Chemical Insights Registry of
     * Chemicals Identifier.
     */
    fun searchCdrConsumerDataByCichemIdAsResult(
        request: SearchCdrConsumerDataByCichemIdRequest
    ): CompletableFuture<ApiResult<CdrConsumerDataResponse, SearchCdrConsumerDataByCichemIdError>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/use/cdr/consumer/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrConsumerDataResponse>(),
            errorType = SearchCdrConsumerDataByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
