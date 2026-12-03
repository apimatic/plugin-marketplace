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
import com.chemicalinsightsapisciapi.errors.SearchCollectedFunctionalUseBatchByCichemIdError
import com.chemicalinsightsapisciapi.errors.SearchCollectedFunctionalUseByCichemIdError
import com.chemicalinsightsapisciapi.errors.SearchPredictedFunctionalUseBatchByCichemIdError
import com.chemicalinsightsapisciapi.errors.SearchPredictedFunctionalUseByCichemIdError
import com.chemicalinsightsapisciapi.models.FunctionalUseFullSearchResponse
import com.chemicalinsightsapisciapi.models.FunctionalUseResponse
import com.chemicalinsightsapisciapi.models.PredictedFunctionalUseFullSearchResponse
import com.chemicalinsightsapisciapi.models.PredictedFunctionalUseResponse
import com.chemicalinsightsapisciapi.requests.SearchCollectedFunctionalUseBatchByCichemIdRequest
import com.chemicalinsightsapisciapi.requests.SearchCollectedFunctionalUseByCichemIdRequest
import com.chemicalinsightsapisciapi.requests.SearchPredictedFunctionalUseBatchByCichemIdRequest
import com.chemicalinsightsapisciapi.requests.SearchPredictedFunctionalUseByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Exposure - Collected and Predicted Data on Functional Use. */
class AsyncExposureFunctionalUse
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Batch search collected functional use data by cichem_id
     *
     * Returns collected functional use data records for a batch of Chemical Insights Chemical
     * Identifiers.
     */
    fun searchCollectedFunctionalUseBatchByCichemId(
        request: SearchCollectedFunctionalUseBatchByCichemIdRequest
    ): CompletableFuture<FunctionalUseFullSearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/functional/collected/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<FunctionalUseFullSearchResponse>(),
            errorType = SearchCollectedFunctionalUseBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search collected functional use data by cichem_id
     *
     * Returns collected functional use data records for a batch of Chemical Insights Chemical
     * Identifiers.
     */
    fun searchCollectedFunctionalUseBatchByCichemIdAsResult(
        request: SearchCollectedFunctionalUseBatchByCichemIdRequest
    ): CompletableFuture<
        ApiResult<FunctionalUseFullSearchResponse, SearchCollectedFunctionalUseBatchByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/functional/collected/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<FunctionalUseFullSearchResponse>(),
            errorType = SearchCollectedFunctionalUseBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search collected functional use data by CIChem ID
     *
     * Returns collected functional use data for a given Chemical Insights Chemical Identifier.
     */
    fun searchCollectedFunctionalUseByCichemId(
        request: SearchCollectedFunctionalUseByCichemIdRequest
    ): CompletableFuture<FunctionalUseResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/functional/collected/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<FunctionalUseResponse>(),
            errorType = SearchCollectedFunctionalUseByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search collected functional use data by CIChem ID
     *
     * Returns collected functional use data for a given Chemical Insights Chemical Identifier.
     */
    fun searchCollectedFunctionalUseByCichemIdAsResult(
        request: SearchCollectedFunctionalUseByCichemIdRequest
    ): CompletableFuture<
        ApiResult<FunctionalUseResponse, SearchCollectedFunctionalUseByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/functional/collected/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<FunctionalUseResponse>(),
            errorType = SearchCollectedFunctionalUseByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search predicted functional use by cichem_id
     *
     * Returns predicted functional use for a batch of Chemical Insights Chemical Identifiers.
     */
    fun searchPredictedFunctionalUseBatchByCichemId(
        request: SearchPredictedFunctionalUseBatchByCichemIdRequest
    ): CompletableFuture<PredictedFunctionalUseFullSearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/functional/predicted/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<PredictedFunctionalUseFullSearchResponse>(),
            errorType = SearchPredictedFunctionalUseBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search predicted functional use by cichem_id
     *
     * Returns predicted functional use for a batch of Chemical Insights Chemical Identifiers.
     */
    fun searchPredictedFunctionalUseBatchByCichemIdAsResult(
        request: SearchPredictedFunctionalUseBatchByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            PredictedFunctionalUseFullSearchResponse,
            SearchPredictedFunctionalUseBatchByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/functional/predicted/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<PredictedFunctionalUseFullSearchResponse>(),
            errorType = SearchPredictedFunctionalUseBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search predicted functional use data by CIChem ID
     *
     * Returns predicted functional use data for a given Chemical Insights Chemical Identifier.
     */
    fun searchPredictedFunctionalUseByCichemId(
        request: SearchPredictedFunctionalUseByCichemIdRequest
    ): CompletableFuture<PredictedFunctionalUseResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/functional/predicted/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PredictedFunctionalUseResponse>(),
            errorType = SearchPredictedFunctionalUseByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search predicted functional use data by CIChem ID
     *
     * Returns predicted functional use data for a given Chemical Insights Chemical Identifier.
     */
    fun searchPredictedFunctionalUseByCichemIdAsResult(
        request: SearchPredictedFunctionalUseByCichemIdRequest
    ): CompletableFuture<
        ApiResult<PredictedFunctionalUseResponse, SearchPredictedFunctionalUseByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/functional/predicted/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PredictedFunctionalUseResponse>(),
            errorType = SearchPredictedFunctionalUseByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
