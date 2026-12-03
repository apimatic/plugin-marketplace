package com.chemicalinsightsapisciapi.api

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.ListUseCollectionsError
import com.chemicalinsightsapisciapi.models.UseCollectionsCollectionResponse

/** Exposure data collections definitions */
class ExposureUseCollections
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * List use collection data
     *
     * Returns all grouped unique collection definitions including derived totalChemicals.
     */
    fun listUseCollections(): List<UseCollectionsCollectionResponse> =
        rawClient.execute(
            urlTemplate = server.default_("/exposure/use/collections"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<UseCollectionsCollectionResponse>>(),
            errorType = ListUseCollectionsError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * List use collection data
     *
     * Returns all grouped unique collection definitions including derived totalChemicals.
     */
    fun listUseCollectionsAsResult():
        ApiResult<List<UseCollectionsCollectionResponse>, ListUseCollectionsError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/exposure/use/collections"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<UseCollectionsCollectionResponse>>(),
            errorType = ListUseCollectionsError.errorType,
            auth = AuthScheme.none(),
        )
}
