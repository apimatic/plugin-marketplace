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
import com.chemicalinsightsapisciapi.errors.BatchSearchByCichemIds3Error
import com.chemicalinsightsapisciapi.errors.GetByCichemId9Error
import com.chemicalinsightsapisciapi.models.HttkFullResponse
import com.chemicalinsightsapisciapi.requests.BatchSearchByCichemIds3Request
import com.chemicalinsightsapisciapi.requests.GetByCichemId9Request
import java.util.concurrent.CompletableFuture

/**
 * Toxicokinetic parameters predicted using HTTK models, including chemical half-life and total
 * clearance.
 */
class AsyncHttk internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Batch search HTTK data by CiChem ID
     *
     * Returns toxicokinetic parameters predicted using HTTK models, including chemical half-life
     * and total clearance, for multiple Chemical Insights identifiers. Maximum batch size: 1000.
     */
    fun batchSearchByCichemIds3(
        request: BatchSearchByCichemIds3Request
    ): CompletableFuture<List<HttkFullResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/ivive/httk/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<HttkFullResponse>>(),
            errorType = BatchSearchByCichemIds3Error.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search HTTK data by CiChem ID
     *
     * Returns toxicokinetic parameters predicted using HTTK models, including chemical half-life
     * and total clearance, for multiple Chemical Insights identifiers. Maximum batch size: 1000.
     */
    fun batchSearchByCichemIds3AsResult(
        request: BatchSearchByCichemIds3Request
    ): CompletableFuture<ApiResult<List<HttkFullResponse>, BatchSearchByCichemIds3Error>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/ivive/httk/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<HttkFullResponse>>(),
            errorType = BatchSearchByCichemIds3Error.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search HTTK data by CiChem ID
     *
     * Returns toxicokinetic parameters predicted using HTTK models, including chemical half-life
     * and total clearance, for a specific Chemical Insights identifier.
     */
    fun getByCichemId9(request: GetByCichemId9Request): CompletableFuture<List<HttkFullResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/ivive/httk/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HttkFullResponse>>(),
            errorType = GetByCichemId9Error.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search HTTK data by CiChem ID
     *
     * Returns toxicokinetic parameters predicted using HTTK models, including chemical half-life
     * and total clearance, for a specific Chemical Insights identifier.
     */
    fun getByCichemId9AsResult(
        request: GetByCichemId9Request
    ): CompletableFuture<ApiResult<List<HttkFullResponse>, GetByCichemId9Error>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/ivive/httk/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HttkFullResponse>>(),
            errorType = GetByCichemId9Error.errorType,
            auth = AuthScheme.none(),
        )
}
