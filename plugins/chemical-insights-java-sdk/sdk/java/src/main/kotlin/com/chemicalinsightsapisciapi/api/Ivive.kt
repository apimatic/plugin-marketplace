package com.chemicalinsightsapisciapi.api

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.request.JsonRequest
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.BatchSearchByCichemIdsError
import com.chemicalinsightsapisciapi.errors.GetByCichemId6Error
import com.chemicalinsightsapisciapi.models.IviveFullResponse
import com.chemicalinsightsapisciapi.requests.BatchSearchByCichemIdsRequest
import com.chemicalinsightsapisciapi.requests.GetByCichemId6Request

/**
 * IVIVE factors predicted with HTTK, typically steady-state plasma concentration (Css) as a
 * function of unit exposure, used to convert in vitro bioactive concentrations into administered
 * equivalent doses.
 */
class Ivive internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Batch search IVIVE data by CiChem ID
     *
     * Returns IVIVE factors predicted with HTTK for multiple Chemical Insights identifiers. These
     * factors convert in vitro bioactive concentrations into administered equivalent doses. Maximum
     * batch size: 1000.
     */
    fun batchSearchByCichemIds(request: BatchSearchByCichemIdsRequest): List<IviveFullResponse> =
        rawClient.execute(
            urlTemplate = server.default_("/exposure/ivive/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<IviveFullResponse>>(),
            errorType = BatchSearchByCichemIdsError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search IVIVE data by CiChem ID
     *
     * Returns IVIVE factors predicted with HTTK for multiple Chemical Insights identifiers. These
     * factors convert in vitro bioactive concentrations into administered equivalent doses. Maximum
     * batch size: 1000.
     */
    fun batchSearchByCichemIdsAsResult(
        request: BatchSearchByCichemIdsRequest
    ): ApiResult<List<IviveFullResponse>, BatchSearchByCichemIdsError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/exposure/ivive/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<IviveFullResponse>>(),
            errorType = BatchSearchByCichemIdsError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search IVIVE data by CiChem ID
     *
     * Returns IVIVE factors predicted with HTTK for a specific Chemical Insights identifier. These
     * factors convert in vitro bioactive concentrations into administered equivalent doses.
     */
    fun getByCichemId6(request: GetByCichemId6Request): List<IviveFullResponse> =
        rawClient.execute(
            urlTemplate = server.default_("/exposure/ivive/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<IviveFullResponse>>(),
            errorType = GetByCichemId6Error.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search IVIVE data by CiChem ID
     *
     * Returns IVIVE factors predicted with HTTK for a specific Chemical Insights identifier. These
     * factors convert in vitro bioactive concentrations into administered equivalent doses.
     */
    fun getByCichemId6AsResult(
        request: GetByCichemId6Request
    ): ApiResult<List<IviveFullResponse>, GetByCichemId6Error> =
        rawClient.executeResult(
            urlTemplate = server.default_("/exposure/ivive/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<IviveFullResponse>>(),
            errorType = GetByCichemId6Error.errorType,
            auth = AuthScheme.none(),
        )
}
