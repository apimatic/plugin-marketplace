package com.chemicalinsightsapisciapi.api

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.BinaryContent
import com.chemicalinsightsapisciapi.core.models.Param
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.BinaryResponse
import com.chemicalinsightsapisciapi.errors.GetImageByChemicalIdError
import com.chemicalinsightsapisciapi.requests.GetImageByChemicalIdRequest

/** Chemical structure image rendering from SMILES */
class ChemicalImage
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Render chemical structure image
     *
     * Returns a PNG or SVG image of the chemical structure rendered from the SMILES string for the
     * given cichem_id.
     */
    fun getImageByChemicalId(request: GetImageByChemicalIdRequest): BinaryContent =
        rawClient.execute(
            urlTemplate = server.default_("/chemical/image/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("type", request.type)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = BinaryResponse,
            errorType = GetImageByChemicalIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Render chemical structure image
     *
     * Returns a PNG or SVG image of the chemical structure rendered from the SMILES string for the
     * given cichem_id.
     */
    fun getImageByChemicalIdAsResult(
        request: GetImageByChemicalIdRequest
    ): ApiResult<BinaryContent, GetImageByChemicalIdError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/chemical/image/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("type", request.type)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = BinaryResponse,
            errorType = GetImageByChemicalIdError.errorType,
            auth = AuthScheme.none(),
        )
}
