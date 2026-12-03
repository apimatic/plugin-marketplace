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
import com.chemicalinsightsapisciapi.models.QcLevelResponse
import java.util.concurrent.CompletableFuture

/** Read-only access to QC level reference data. */
class AsyncQcLevels
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Get all QC levels
     *
     * Returns all records from mv_qc_levels ordered by weight ascending, then id ascending.
     */
    fun getAll(): CompletableFuture<List<QcLevelResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/qc-level"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<QcLevelResponse>>(),
            errorType = RawErrorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get all QC levels
     *
     * Returns all records from mv_qc_levels ordered by weight ascending, then id ascending.
     */
    fun getAllAsResult(): CompletableFuture<ApiResult<List<QcLevelResponse>, RawError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/qc-level"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<QcLevelResponse>>(),
            errorType = RawErrorType,
            auth = AuthScheme.none(),
        )
}
