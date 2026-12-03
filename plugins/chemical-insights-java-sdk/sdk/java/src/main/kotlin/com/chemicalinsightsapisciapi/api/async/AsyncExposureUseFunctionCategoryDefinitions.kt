package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.SearchFunctionCategoryDefinitionsByFunctionCategoryError
import com.chemicalinsightsapisciapi.models.FunctionCategoryDefinitionDetailSearchResponse
import com.chemicalinsightsapisciapi.requests.SearchFunctionCategoryDefinitionsByFunctionCategoryRequest
import java.util.concurrent.CompletableFuture

/** Function category definitions */
class AsyncExposureUseFunctionCategoryDefinitions
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search function category definitions by function category
     *
     * Returns function category definition records for a given function category value.
     */
    fun searchFunctionCategoryDefinitionsByFunctionCategory(
        request: SearchFunctionCategoryDefinitionsByFunctionCategoryRequest
    ): CompletableFuture<FunctionCategoryDefinitionDetailSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/functional/category-definitions/search/by-function-category/{functionCategory}"
                ),
            templateParams = listOf(TemplateParam("functionCategory", request.functionCategory)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<FunctionCategoryDefinitionDetailSearchResponse>(),
            errorType = SearchFunctionCategoryDefinitionsByFunctionCategoryError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search function category definitions by function category
     *
     * Returns function category definition records for a given function category value.
     */
    fun searchFunctionCategoryDefinitionsByFunctionCategoryAsResult(
        request: SearchFunctionCategoryDefinitionsByFunctionCategoryRequest
    ): CompletableFuture<
        ApiResult<
            FunctionCategoryDefinitionDetailSearchResponse,
            SearchFunctionCategoryDefinitionsByFunctionCategoryError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/functional/category-definitions/search/by-function-category/{functionCategory}"
                ),
            templateParams = listOf(TemplateParam("functionCategory", request.functionCategory)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<FunctionCategoryDefinitionDetailSearchResponse>(),
            errorType = SearchFunctionCategoryDefinitionsByFunctionCategoryError.errorType,
            auth = AuthScheme.none(),
        )
}
