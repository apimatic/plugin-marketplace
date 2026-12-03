package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.Param
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.ListError
import com.chemicalinsightsapisciapi.models.ChemicalPropertiesListResponse
import com.chemicalinsightsapisciapi.requests.ListRequest
import java.util.concurrent.CompletableFuture

/** Chemical property records for a single cichem_id. */
class AsyncChemicalProperties
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * List raw chemical properties
     *
     * Returns raw records ordered by cichem_id and id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun list(request: ListRequest): CompletableFuture<ChemicalPropertiesListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/properties"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalPropertiesListResponse>(),
            errorType = ListError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * List raw chemical properties
     *
     * Returns raw records ordered by cichem_id and id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun listAsResult(
        request: ListRequest
    ): CompletableFuture<ApiResult<ChemicalPropertiesListResponse, ListError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/properties"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalPropertiesListResponse>(),
            errorType = ListError.errorType,
            auth = AuthScheme.none(),
        )
}
