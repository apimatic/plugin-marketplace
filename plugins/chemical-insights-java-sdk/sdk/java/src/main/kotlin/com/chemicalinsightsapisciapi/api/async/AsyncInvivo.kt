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
import com.chemicalinsightsapisciapi.errors.BatchSearchByCichemIds1Error
import com.chemicalinsightsapisciapi.errors.GetByCichemId7Error
import com.chemicalinsightsapisciapi.models.InvivoFullResponse
import com.chemicalinsightsapisciapi.requests.BatchSearchByCichemIds1Request
import com.chemicalinsightsapisciapi.requests.GetByCichemId7Request
import java.util.concurrent.CompletableFuture

/**
 * In vivo experimental measurements of toxicokinetic properties, mostly from animal studies, with
 * human data used by default when available.
 */
class AsyncInvivo
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Batch search in vivo data by CiChem ID
     *
     * Returns in vivo experimental measurements of toxicokinetic properties, mostly from animal
     * studies, for multiple Chemical Insights identifiers. Human data are used by default when
     * available. Maximum batch size: 1000.
     */
    fun batchSearchByCichemIds1(
        request: BatchSearchByCichemIds1Request
    ): CompletableFuture<List<InvivoFullResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/ivive/invivo/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<InvivoFullResponse>>(),
            errorType = BatchSearchByCichemIds1Error.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search in vivo data by CiChem ID
     *
     * Returns in vivo experimental measurements of toxicokinetic properties, mostly from animal
     * studies, for multiple Chemical Insights identifiers. Human data are used by default when
     * available. Maximum batch size: 1000.
     */
    fun batchSearchByCichemIds1AsResult(
        request: BatchSearchByCichemIds1Request
    ): CompletableFuture<ApiResult<List<InvivoFullResponse>, BatchSearchByCichemIds1Error>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/ivive/invivo/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<InvivoFullResponse>>(),
            errorType = BatchSearchByCichemIds1Error.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search in vivo data by CiChem ID
     *
     * Returns in vivo experimental measurements of toxicokinetic properties, mostly from animal
     * studies, for a specific Chemical Insights identifier. Human data are used by default when
     * available.
     */
    fun getByCichemId7(
        request: GetByCichemId7Request
    ): CompletableFuture<List<InvivoFullResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/ivive/invivo/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<InvivoFullResponse>>(),
            errorType = GetByCichemId7Error.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search in vivo data by CiChem ID
     *
     * Returns in vivo experimental measurements of toxicokinetic properties, mostly from animal
     * studies, for a specific Chemical Insights identifier. Human data are used by default when
     * available.
     */
    fun getByCichemId7AsResult(
        request: GetByCichemId7Request
    ): CompletableFuture<ApiResult<List<InvivoFullResponse>, GetByCichemId7Error>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/ivive/invivo/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<InvivoFullResponse>>(),
            errorType = GetByCichemId7Error.errorType,
            auth = AuthScheme.none(),
        )
}
