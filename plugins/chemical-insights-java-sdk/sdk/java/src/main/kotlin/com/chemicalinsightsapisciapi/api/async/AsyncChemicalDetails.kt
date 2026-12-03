package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.Param
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.List1Error
import com.chemicalinsightsapisciapi.models.ChemicalDetailsListResponse
import com.chemicalinsightsapisciapi.requests.List1Request
import java.util.concurrent.CompletableFuture

/** Read-only chemical details lookup operations */
class AsyncChemicalDetails
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * List chemical details
     *
     * Returns full records ordered by cichem_id and id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun list1(request: List1Request): CompletableFuture<ChemicalDetailsListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/details"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalDetailsListResponse>(),
            errorType = List1Error.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * List chemical details
     *
     * Returns full records ordered by cichem_id and id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun list1AsResult(
        request: List1Request
    ): CompletableFuture<ApiResult<ChemicalDetailsListResponse, List1Error>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/details"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalDetailsListResponse>(),
            errorType = List1Error.errorType,
            auth = AuthScheme.none(),
        )
}
