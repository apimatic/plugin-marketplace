package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.errorresponse.RawError
import com.chemicalinsightsapisciapi.core.errorresponse.RawErrorType
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.models.IdentifierTypeResponse
import java.util.concurrent.CompletableFuture

/** Read-only identifier type list operation */
class AsyncIdentifierTypes
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Get all identifier types
     *
     * Returns all records from mv_identifier_types ordered by id ascending.
     */
    fun getAll1(): CompletableFuture<List<IdentifierTypeResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/identifier-types"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<IdentifierTypeResponse>>(),
            errorType = RawErrorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get all identifier types
     *
     * Returns all records from mv_identifier_types ordered by id ascending.
     */
    fun getAll1AsResult(): CompletableFuture<ApiResult<List<IdentifierTypeResponse>, RawError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/identifier-types"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<IdentifierTypeResponse>>(),
            errorType = RawErrorType,
            auth = AuthScheme.none(),
        )
}
