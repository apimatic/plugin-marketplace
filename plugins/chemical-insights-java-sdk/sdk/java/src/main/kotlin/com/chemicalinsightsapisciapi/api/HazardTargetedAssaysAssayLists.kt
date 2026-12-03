package com.chemicalinsightsapisciapi.api

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.SearchAssayListsByAeidError
import com.chemicalinsightsapisciapi.errors.SearchAssayListsByNameError
import com.chemicalinsightsapisciapi.models.AssayListsSearchResponse
import com.chemicalinsightsapisciapi.requests.SearchAssayListsByAeidRequest
import com.chemicalinsightsapisciapi.requests.SearchAssayListsByNameRequest

/** Curated assay lists with member endpoints (aeid) and endpoint counts. */
class HazardTargetedAssaysAssayLists
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search assay lists by aeid
     *
     * Returns assay list records containing an invitrodb assay endpoint id (aeid).
     */
    fun searchAssayListsByAeid(request: SearchAssayListsByAeidRequest): AssayListsSearchResponse =
        rawClient.execute(
            urlTemplate =
                server.default_("/hazard/targeted-assays/assay-lists/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayListsSearchResponse>(),
            errorType = SearchAssayListsByAeidError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search assay lists by aeid
     *
     * Returns assay list records containing an invitrodb assay endpoint id (aeid).
     */
    fun searchAssayListsByAeidAsResult(
        request: SearchAssayListsByAeidRequest
    ): ApiResult<AssayListsSearchResponse, SearchAssayListsByAeidError> =
        rawClient.executeResult(
            urlTemplate =
                server.default_("/hazard/targeted-assays/assay-lists/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayListsSearchResponse>(),
            errorType = SearchAssayListsByAeidError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search assay lists by name
     *
     * Returns assay list records matching an assay collection (list) name (case-insensitive).
     */
    fun searchAssayListsByName(request: SearchAssayListsByNameRequest): AssayListsSearchResponse =
        rawClient.execute(
            urlTemplate =
                server.default_("/hazard/targeted-assays/assay-lists/search/by-name/{name}"),
            templateParams = listOf(TemplateParam("name", request.name)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayListsSearchResponse>(),
            errorType = SearchAssayListsByNameError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search assay lists by name
     *
     * Returns assay list records matching an assay collection (list) name (case-insensitive).
     */
    fun searchAssayListsByNameAsResult(
        request: SearchAssayListsByNameRequest
    ): ApiResult<AssayListsSearchResponse, SearchAssayListsByNameError> =
        rawClient.executeResult(
            urlTemplate =
                server.default_("/hazard/targeted-assays/assay-lists/search/by-name/{name}"),
            templateParams = listOf(TemplateParam("name", request.name)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayListsSearchResponse>(),
            errorType = SearchAssayListsByNameError.errorType,
            auth = AuthScheme.none(),
        )
}
