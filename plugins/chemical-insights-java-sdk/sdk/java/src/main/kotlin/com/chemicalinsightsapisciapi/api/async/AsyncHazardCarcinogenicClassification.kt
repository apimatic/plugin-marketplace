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
import com.chemicalinsightsapisciapi.errors.SearchCarcinogenicClassificationBatchByCichemIdError
import com.chemicalinsightsapisciapi.errors.SearchCarcinogenicClassificationByCichemIdError
import com.chemicalinsightsapisciapi.models.CarcinogenicClassificationSearchResponse
import com.chemicalinsightsapisciapi.requests.SearchCarcinogenicClassificationBatchByCichemIdRequest
import com.chemicalinsightsapisciapi.requests.SearchCarcinogenicClassificationByCichemIdRequest
import java.util.concurrent.CompletableFuture

class AsyncHazardCarcinogenicClassification
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Batch search carcinogenic classification by cichem_id
     *
     * Returns carcinogenic classification records for a batch of Chemical Insights Unique Chemical
     * IDs.
     */
    fun searchCarcinogenicClassificationBatchByCichemId(
        request: SearchCarcinogenicClassificationBatchByCichemIdRequest
    ): CompletableFuture<CarcinogenicClassificationSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/carcinogenic-classifications/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<CarcinogenicClassificationSearchResponse>(),
            errorType = SearchCarcinogenicClassificationBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search carcinogenic classification by cichem_id
     *
     * Returns carcinogenic classification records for a batch of Chemical Insights Unique Chemical
     * IDs.
     */
    fun searchCarcinogenicClassificationBatchByCichemIdAsResult(
        request: SearchCarcinogenicClassificationBatchByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            CarcinogenicClassificationSearchResponse,
            SearchCarcinogenicClassificationBatchByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/carcinogenic-classifications/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<CarcinogenicClassificationSearchResponse>(),
            errorType = SearchCarcinogenicClassificationBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search carcinogenic classification by cichem_id
     *
     * Returns carcinogenic classification records for one Chemical Insights Unique Chemical ID.
     * Empty matches return data=[].
     */
    fun searchCarcinogenicClassificationByCichemId(
        request: SearchCarcinogenicClassificationByCichemIdRequest
    ): CompletableFuture<CarcinogenicClassificationSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/carcinogenic-classifications/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CarcinogenicClassificationSearchResponse>(),
            errorType = SearchCarcinogenicClassificationByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search carcinogenic classification by cichem_id
     *
     * Returns carcinogenic classification records for one Chemical Insights Unique Chemical ID.
     * Empty matches return data=[].
     */
    fun searchCarcinogenicClassificationByCichemIdAsResult(
        request: SearchCarcinogenicClassificationByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            CarcinogenicClassificationSearchResponse,
            SearchCarcinogenicClassificationByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/carcinogenic-classifications/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CarcinogenicClassificationSearchResponse>(),
            errorType = SearchCarcinogenicClassificationByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
