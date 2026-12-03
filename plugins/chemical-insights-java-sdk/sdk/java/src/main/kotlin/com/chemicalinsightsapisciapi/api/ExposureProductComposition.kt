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
import com.chemicalinsightsapisciapi.errors.SearchProductCompositionsBatchByCichemIdError
import com.chemicalinsightsapisciapi.errors.SearchProductCompositionsByCichemIdError
import com.chemicalinsightsapisciapi.models.ProductCompositionFullSearchResponse
import com.chemicalinsightsapisciapi.models.ProductCompositionResponse
import com.chemicalinsightsapisciapi.requests.SearchProductCompositionsBatchByCichemIdRequest
import com.chemicalinsightsapisciapi.requests.SearchProductCompositionsByCichemIdRequest

/** Composition of consumer products in CiExpo-Use */
class ExposureProductComposition
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Batch search product compositions by cichem_id
     *
     * Returns product composition records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun searchProductCompositionsBatchByCichemId(
        request: SearchProductCompositionsBatchByCichemIdRequest
    ): ProductCompositionFullSearchResponse =
        rawClient.execute(
            urlTemplate = server.default_("/exposure/use/product/composition/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ProductCompositionFullSearchResponse>(),
            errorType = SearchProductCompositionsBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search product compositions by cichem_id
     *
     * Returns product composition records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun searchProductCompositionsBatchByCichemIdAsResult(
        request: SearchProductCompositionsBatchByCichemIdRequest
    ): ApiResult<
        ProductCompositionFullSearchResponse,
        SearchProductCompositionsBatchByCichemIdError,
    > =
        rawClient.executeResult(
            urlTemplate = server.default_("/exposure/use/product/composition/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ProductCompositionFullSearchResponse>(),
            errorType = SearchProductCompositionsBatchByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search product compositions by CIChem ID
     *
     * Returns product compositions for a given Chemical Insights Registry of Chemicals Identifier.
     */
    fun searchProductCompositionsByCichemId(
        request: SearchProductCompositionsByCichemIdRequest
    ): ProductCompositionResponse =
        rawClient.execute(
            urlTemplate =
                server.default_("/exposure/use/product/composition/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ProductCompositionResponse>(),
            errorType = SearchProductCompositionsByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search product compositions by CIChem ID
     *
     * Returns product compositions for a given Chemical Insights Registry of Chemicals Identifier.
     */
    fun searchProductCompositionsByCichemIdAsResult(
        request: SearchProductCompositionsByCichemIdRequest
    ): ApiResult<ProductCompositionResponse, SearchProductCompositionsByCichemIdError> =
        rawClient.executeResult(
            urlTemplate =
                server.default_("/exposure/use/product/composition/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ProductCompositionResponse>(),
            errorType = SearchProductCompositionsByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
