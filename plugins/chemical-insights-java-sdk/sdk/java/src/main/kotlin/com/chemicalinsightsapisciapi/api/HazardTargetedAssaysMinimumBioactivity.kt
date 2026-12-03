package com.chemicalinsightsapisciapi.api

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.SearchMinimumBioactivityByCichemIdError
import com.chemicalinsightsapisciapi.models.MinimumBioactivitySearchResponse
import com.chemicalinsightsapisciapi.requests.SearchMinimumBioactivityByCichemIdRequest

/** Minimum bioactive concentrations (MBC) and MBC-derived AEDs per substance. */
class HazardTargetedAssaysMinimumBioactivity
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search minimum bioactivity by CIChem id
     *
     * Returns minimum bioactivity records for the given CIChem checksum chemical identifier.
     */
    fun searchMinimumBioactivityByCichemId(
        request: SearchMinimumBioactivityByCichemIdRequest
    ): MinimumBioactivitySearchResponse =
        rawClient.execute(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/minimum/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<MinimumBioactivitySearchResponse>(),
            errorType = SearchMinimumBioactivityByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search minimum bioactivity by CIChem id
     *
     * Returns minimum bioactivity records for the given CIChem checksum chemical identifier.
     */
    fun searchMinimumBioactivityByCichemIdAsResult(
        request: SearchMinimumBioactivityByCichemIdRequest
    ): ApiResult<MinimumBioactivitySearchResponse, SearchMinimumBioactivityByCichemIdError> =
        rawClient.executeResult(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/minimum/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<MinimumBioactivitySearchResponse>(),
            errorType = SearchMinimumBioactivityByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
