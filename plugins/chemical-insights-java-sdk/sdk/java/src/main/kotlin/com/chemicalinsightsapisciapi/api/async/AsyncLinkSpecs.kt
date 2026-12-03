package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.GetAllLinkSpecsError
import com.chemicalinsightsapisciapi.models.LinkSpecResponse
import java.util.concurrent.CompletableFuture

/**
 * Read access to UI link specifications used by the Navigator frontend for building dynamic links.
 */
class AsyncLinkSpecs
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Get all active UI link specifications
     *
     * Returns all active link specifications from ui.ui_link_spec, ordered by link_key. Only rows
     * where is_active = true are returned. The frontend loads this at startup and resolves link
     * behavior by linkKey. Returns an empty array when no active records are configured.
     */
    fun getAllLinkSpecs(): CompletableFuture<List<LinkSpecResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/ui-config/link-specs"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<LinkSpecResponse>>(),
            errorType = GetAllLinkSpecsError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get all active UI link specifications
     *
     * Returns all active link specifications from ui.ui_link_spec, ordered by link_key. Only rows
     * where is_active = true are returned. The frontend loads this at startup and resolves link
     * behavior by linkKey. Returns an empty array when no active records are configured.
     */
    fun getAllLinkSpecsAsResult():
        CompletableFuture<ApiResult<List<LinkSpecResponse>, GetAllLinkSpecsError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/ui-config/link-specs"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<LinkSpecResponse>>(),
            errorType = GetAllLinkSpecsError.errorType,
            auth = AuthScheme.none(),
        )
}
