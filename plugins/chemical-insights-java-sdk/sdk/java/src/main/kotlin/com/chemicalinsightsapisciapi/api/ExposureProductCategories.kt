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
import com.chemicalinsightsapisciapi.errors.SearchProductCategoriesBatchByCichemIdError
import com.chemicalinsightsapisciapi.errors.SearchProductCategoriesByCichemIdError
import com.chemicalinsightsapisciapi.models.ProductCategoryFullSearchResponse
import com.chemicalinsightsapisciapi.models.ProductCategoryResponse
import com.chemicalinsightsapisciapi.requests.SearchProductCategoriesBatchByCichemIdRequest
import com.chemicalinsightsapisciapi.requests.SearchProductCategoriesByCichemIdRequest

/** Summary of product category occurrence in CiExpo-Use */
class ExposureProductCategories
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Batch search product categories by cichem_id
     *
     * Returns product category records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun searchProductCategoriesBatchByCichemId(
        request: SearchProductCategoriesBatchByCichemIdRequest
    ): ProductCategoryFullSearchResponse =
        rawClient.execute(
            urlTemplate = server.default_("/exposure/use/product/category/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ProductCategoryFullSearchResponse>(),
            errorType = SearchProductCategoriesBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search product categories by cichem_id
     *
     * Returns product category records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun searchProductCategoriesBatchByCichemIdAsResult(
        request: SearchProductCategoriesBatchByCichemIdRequest
    ): ApiResult<ProductCategoryFullSearchResponse, SearchProductCategoriesBatchByCichemIdError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/exposure/use/product/category/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ProductCategoryFullSearchResponse>(),
            errorType = SearchProductCategoriesBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search product categories by CIChem ID
     *
     * Returns product categories for a given Chemical Insights Registry of Chemicals Identifier.
     */
    fun searchProductCategoriesByCichemId(
        request: SearchProductCategoriesByCichemIdRequest
    ): ProductCategoryResponse =
        rawClient.execute(
            urlTemplate =
                server.default_("/exposure/use/product/category/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ProductCategoryResponse>(),
            errorType = SearchProductCategoriesByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search product categories by CIChem ID
     *
     * Returns product categories for a given Chemical Insights Registry of Chemicals Identifier.
     */
    fun searchProductCategoriesByCichemIdAsResult(
        request: SearchProductCategoriesByCichemIdRequest
    ): ApiResult<ProductCategoryResponse, SearchProductCategoriesByCichemIdError> =
        rawClient.executeResult(
            urlTemplate =
                server.default_("/exposure/use/product/category/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ProductCategoryResponse>(),
            errorType = SearchProductCategoriesByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
