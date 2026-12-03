package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.GetExposureCacheStatusesError
import com.chemicalinsightsapisciapi.errors.GetExposureCardSnapshotError
import com.chemicalinsightsapisciapi.models.CacheStatusResponse
import com.chemicalinsightsapisciapi.models.ExposureCardResponse
import java.util.concurrent.CompletableFuture

/** Exposure card cache snapshot and refresh status */
class AsyncExposureCacheInfrastructure
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Get exposure cache statuses
     *
     * Returns the list of exposure cache names, statuses, and last successful refresh timestamps.
     */
    fun getExposureCacheStatuses(): CompletableFuture<List<CacheStatusResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/caches"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<CacheStatusResponse>>(),
            errorType = GetExposureCacheStatusesError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get exposure cache statuses
     *
     * Returns the list of exposure cache names, statuses, and last successful refresh timestamps.
     */
    fun getExposureCacheStatusesAsResult():
        CompletableFuture<ApiResult<List<CacheStatusResponse>, GetExposureCacheStatusesError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/caches"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<CacheStatusResponse>>(),
            errorType = GetExposureCacheStatusesError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get the exposure card snapshot
     *
     * Returns the current exposure card cache snapshot with per-source cichemCount and global
     * totalCount values. During refresh the endpoint returns an empty array.
     */
    fun getExposureCardSnapshot(): CompletableFuture<List<ExposureCardResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ExposureCardResponse>>(),
            errorType = GetExposureCardSnapshotError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get the exposure card snapshot
     *
     * Returns the current exposure card cache snapshot with per-source cichemCount and global
     * totalCount values. During refresh the endpoint returns an empty array.
     */
    fun getExposureCardSnapshotAsResult():
        CompletableFuture<ApiResult<List<ExposureCardResponse>, GetExposureCardSnapshotError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ExposureCardResponse>>(),
            errorType = GetExposureCardSnapshotError.errorType,
            auth = AuthScheme.none(),
        )
}
