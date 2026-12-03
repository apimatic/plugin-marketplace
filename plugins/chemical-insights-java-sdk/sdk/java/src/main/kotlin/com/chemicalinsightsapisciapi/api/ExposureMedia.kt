package com.chemicalinsightsapisciapi.api

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.GetAllMediaError
import com.chemicalinsightsapisciapi.errors.GetMediaByCichemIdError
import com.chemicalinsightsapisciapi.models.MediaResponse
import com.chemicalinsightsapisciapi.requests.GetMediaByCichemIdRequest

/** Query harmonized media occurrence data from sample summaries and study detections */
class ExposureMedia
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Get all distinct harmonized media
     *
     * Returns all distinct harmonized medium values from sample summaries (with
     * detection_count > 0) and study detections.
     */
    fun getAllMedia(): List<MediaResponse> =
        rawClient.execute(
            urlTemplate = server.default_("/exposure/media"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<MediaResponse>>(),
            errorType = GetAllMediaError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get all distinct harmonized media
     *
     * Returns all distinct harmonized medium values from sample summaries (with
     * detection_count > 0) and study detections.
     */
    fun getAllMediaAsResult(): ApiResult<List<MediaResponse>, GetAllMediaError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/exposure/media"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<MediaResponse>>(),
            errorType = GetAllMediaError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get distinct harmonized media by CICHEM ID
     *
     * Returns distinct harmonized medium values for a specific CICHEM ID from sample summaries
     * (with detection_count > 0) and study detections.
     */
    fun getMediaByCichemId(request: GetMediaByCichemIdRequest): List<MediaResponse> =
        rawClient.execute(
            urlTemplate = server.default_("/exposure/media/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<MediaResponse>>(),
            errorType = GetMediaByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get distinct harmonized media by CICHEM ID
     *
     * Returns distinct harmonized medium values for a specific CICHEM ID from sample summaries
     * (with detection_count > 0) and study detections.
     */
    fun getMediaByCichemIdAsResult(
        request: GetMediaByCichemIdRequest
    ): ApiResult<List<MediaResponse>, GetMediaByCichemIdError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/exposure/media/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<MediaResponse>>(),
            errorType = GetMediaByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
