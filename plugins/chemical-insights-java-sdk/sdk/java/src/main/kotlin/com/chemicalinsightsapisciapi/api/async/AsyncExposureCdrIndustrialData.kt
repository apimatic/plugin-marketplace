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
import com.chemicalinsightsapisciapi.errors.SearchCdrIndustrialDataBatchByCichemIdError
import com.chemicalinsightsapisciapi.errors.SearchCdrIndustrialDataByCichemIdError
import com.chemicalinsightsapisciapi.models.CdrIndustrialDataFullSearchResponse
import com.chemicalinsightsapisciapi.models.CdrIndustrialDataResponse
import com.chemicalinsightsapisciapi.requests.SearchCdrIndustrialDataBatchByCichemIdRequest
import com.chemicalinsightsapisciapi.requests.SearchCdrIndustrialDataByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** EPA CDR Industrial use data */
class AsyncExposureCdrIndustrialData
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Batch search CDR industrial data by cichem_id
     *
     * Returns CDR industrial data records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun searchCdrIndustrialDataBatchByCichemId(
        request: SearchCdrIndustrialDataBatchByCichemIdRequest
    ): CompletableFuture<CdrIndustrialDataFullSearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/cdr/industrial/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<CdrIndustrialDataFullSearchResponse>(),
            errorType = SearchCdrIndustrialDataBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search CDR industrial data by cichem_id
     *
     * Returns CDR industrial data records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun searchCdrIndustrialDataBatchByCichemIdAsResult(
        request: SearchCdrIndustrialDataBatchByCichemIdRequest
    ): CompletableFuture<
        ApiResult<CdrIndustrialDataFullSearchResponse, SearchCdrIndustrialDataBatchByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/cdr/industrial/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<CdrIndustrialDataFullSearchResponse>(),
            errorType = SearchCdrIndustrialDataBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search CDR industrial data by CIChem ID
     *
     * Returns CDR industrial use data for a given Chemical Insights Registry of Chemicals
     * Identifier.
     */
    fun searchCdrIndustrialDataByCichemId(
        request: SearchCdrIndustrialDataByCichemIdRequest
    ): CompletableFuture<CdrIndustrialDataResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/use/cdr/industrial/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrIndustrialDataResponse>(),
            errorType = SearchCdrIndustrialDataByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search CDR industrial data by CIChem ID
     *
     * Returns CDR industrial use data for a given Chemical Insights Registry of Chemicals
     * Identifier.
     */
    fun searchCdrIndustrialDataByCichemIdAsResult(
        request: SearchCdrIndustrialDataByCichemIdRequest
    ): CompletableFuture<
        ApiResult<CdrIndustrialDataResponse, SearchCdrIndustrialDataByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/use/cdr/industrial/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrIndustrialDataResponse>(),
            errorType = SearchCdrIndustrialDataByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
