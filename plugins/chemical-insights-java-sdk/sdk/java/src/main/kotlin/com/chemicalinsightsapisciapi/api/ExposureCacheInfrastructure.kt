package com.chemicalinsightsapisciapi.api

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

/** Exposure card cache snapshot and refresh status */
class ExposureCacheInfrastructure
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Get exposure cache statuses
     *
     * Returns the list of exposure cache names, statuses, and last successful refresh timestamps.
     */
    fun getExposureCacheStatuses(): List<CacheStatusResponse> =
        rawClient.execute(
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
        ApiResult<List<CacheStatusResponse>, GetExposureCacheStatusesError> =
        rawClient.executeResult(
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
    fun getExposureCardSnapshot(): List<ExposureCardResponse> =
        rawClient.execute(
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
        ApiResult<List<ExposureCardResponse>, GetExposureCardSnapshotError> =
        rawClient.executeResult(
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
