package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.Param
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.request.JsonRequest
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.IntegrateError
import com.chemicalinsightsapisciapi.errors.List2Error
import com.chemicalinsightsapisciapi.models.CollectionChemicalIntegrateResponse
import com.chemicalinsightsapisciapi.models.CollectionChemicalListResponse
import com.chemicalinsightsapisciapi.requests.IntegrateRequest
import com.chemicalinsightsapisciapi.requests.List2Request
import java.util.concurrent.CompletableFuture

/** Read-only collection to chemical link lookup operations */
class AsyncCollectionChemicals
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Integrate chemicals across collection groups
     *
     * Returns chemicals from the union of collection ids within each group and the intersection
     * across groups. Supports up to three groups and five collection ids per group. Empty groups
     * are ignored; zero effective groups and no matches return an empty array.
     */
    fun integrate(
        request: IntegrateRequest
    ): CompletableFuture<List<CollectionChemicalIntegrateResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/collection/chemicals/integrate"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<CollectionChemicalIntegrateResponse>>(),
            errorType = IntegrateError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Integrate chemicals across collection groups
     *
     * Returns chemicals from the union of collection ids within each group and the intersection
     * across groups. Supports up to three groups and five collection ids per group. Empty groups
     * are ignored; zero effective groups and no matches return an empty array.
     */
    fun integrateAsResult(
        request: IntegrateRequest
    ): CompletableFuture<ApiResult<List<CollectionChemicalIntegrateResponse>, IntegrateError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/collection/chemicals/integrate"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<CollectionChemicalIntegrateResponse>>(),
            errorType = IntegrateError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * List collection-chemical links
     *
     * Returns link records ordered by internal id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun list2(request: List2Request): CompletableFuture<CollectionChemicalListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/collection/chemicals"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CollectionChemicalListResponse>(),
            errorType = List2Error.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * List collection-chemical links
     *
     * Returns link records ordered by internal id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun list2AsResult(
        request: List2Request
    ): CompletableFuture<ApiResult<CollectionChemicalListResponse, List2Error>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/collection/chemicals"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CollectionChemicalListResponse>(),
            errorType = List2Error.errorType,
            auth = AuthScheme.none(),
        )
}
