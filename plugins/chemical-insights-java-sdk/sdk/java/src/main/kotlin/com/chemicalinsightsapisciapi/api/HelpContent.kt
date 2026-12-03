package com.chemicalinsightsapisciapi.api

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.GetAllHelpContentError
import com.chemicalinsightsapisciapi.models.HelpContentResponse

/**
 * Read access to UI help content configuration used by the Navigator frontend for tooltips and
 * panel help text.
 */
class HelpContent
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Get all UI help content records
     *
     * Returns all help content records from ui.ui_help_content, ordered by lookup_key. The frontend
     * loads this at startup and resolves tooltip or panel help by lookupKey. Returns an empty array
     * when no records are configured.
     */
    fun getAllHelpContent(): List<HelpContentResponse> =
        rawClient.execute(
            urlTemplate = server.default_("/ui-config/help-content"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HelpContentResponse>>(),
            errorType = GetAllHelpContentError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get all UI help content records
     *
     * Returns all help content records from ui.ui_help_content, ordered by lookup_key. The frontend
     * loads this at startup and resolves tooltip or panel help by lookupKey. Returns an empty array
     * when no records are configured.
     */
    fun getAllHelpContentAsResult(): ApiResult<List<HelpContentResponse>, GetAllHelpContentError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/ui-config/help-content"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HelpContentResponse>>(),
            errorType = GetAllHelpContentError.errorType,
            auth = AuthScheme.none(),
        )
}
