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
import com.chemicalinsightsapisciapi.errors.BatchSearchByCichemIds2Error
import com.chemicalinsightsapisciapi.errors.GetByCichemId8Error
import com.chemicalinsightsapisciapi.models.InvitrotkFullResponse
import com.chemicalinsightsapisciapi.requests.BatchSearchByCichemIds2Request
import com.chemicalinsightsapisciapi.requests.GetByCichemId8Request

/**
 * In vitro measurements of toxicokinetic properties, including chemical-specific intrinsic hepatic
 * clearance (Clint) and fraction unbound in plasma (fup), measured in vitro or predicted with a
 * QSPR model.
 */
class Invitrotk internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Batch search in vitro TK data by CiChem ID
     *
     * Returns in vitro measurements of toxicokinetic properties, including chemical-specific
     * intrinsic hepatic clearance (Clint) and fraction unbound in plasma (fup), for multiple
     * Chemical Insights identifiers. Maximum batch size: 1000.
     */
    fun batchSearchByCichemIds2(
        request: BatchSearchByCichemIds2Request
    ): List<InvitrotkFullResponse> =
        rawClient.execute(
            urlTemplate = server.default_("/exposure/ivive/invitrotk/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<InvitrotkFullResponse>>(),
            errorType = BatchSearchByCichemIds2Error.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search in vitro TK data by CiChem ID
     *
     * Returns in vitro measurements of toxicokinetic properties, including chemical-specific
     * intrinsic hepatic clearance (Clint) and fraction unbound in plasma (fup), for multiple
     * Chemical Insights identifiers. Maximum batch size: 1000.
     */
    fun batchSearchByCichemIds2AsResult(
        request: BatchSearchByCichemIds2Request
    ): ApiResult<List<InvitrotkFullResponse>, BatchSearchByCichemIds2Error> =
        rawClient.executeResult(
            urlTemplate = server.default_("/exposure/ivive/invitrotk/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<InvitrotkFullResponse>>(),
            errorType = BatchSearchByCichemIds2Error.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search in vitro TK data by CiChem ID
     *
     * Returns in vitro measurements of toxicokinetic properties, including chemical-specific
     * intrinsic hepatic clearance (Clint) and fraction unbound in plasma (fup), for a specific
     * Chemical Insights identifier.
     */
    fun getByCichemId8(request: GetByCichemId8Request): List<InvitrotkFullResponse> =
        rawClient.execute(
            urlTemplate =
                server.default_("/exposure/ivive/invitrotk/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<InvitrotkFullResponse>>(),
            errorType = GetByCichemId8Error.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search in vitro TK data by CiChem ID
     *
     * Returns in vitro measurements of toxicokinetic properties, including chemical-specific
     * intrinsic hepatic clearance (Clint) and fraction unbound in plasma (fup), for a specific
     * Chemical Insights identifier.
     */
    fun getByCichemId8AsResult(
        request: GetByCichemId8Request
    ): ApiResult<List<InvitrotkFullResponse>, GetByCichemId8Error> =
        rawClient.executeResult(
            urlTemplate =
                server.default_("/exposure/ivive/invitrotk/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<InvitrotkFullResponse>>(),
            errorType = GetByCichemId8Error.errorType,
            auth = AuthScheme.none(),
        )
}
