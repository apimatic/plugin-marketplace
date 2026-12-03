package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.models.TemplateParam
import com.chemicalinsightsapisciapi.core.request.EmptyBody
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.SearchAssayAnnotationsByAeidError
import com.chemicalinsightsapisciapi.errors.SearchAssayAnnotationsByAssayNameError
import com.chemicalinsightsapisciapi.errors.SearchAssayAnnotationsByNcbiTaxonIdError
import com.chemicalinsightsapisciapi.errors.SearchAssayAnnotationsByOfficialSymbolError
import com.chemicalinsightsapisciapi.errors.SearchAssayAnnotationsByTissueError
import com.chemicalinsightsapisciapi.models.AssayAnnotationsSearchResponse
import com.chemicalinsightsapisciapi.requests.SearchAssayAnnotationsByAeidRequest
import com.chemicalinsightsapisciapi.requests.SearchAssayAnnotationsByAssayNameRequest
import com.chemicalinsightsapisciapi.requests.SearchAssayAnnotationsByNcbiTaxonIdRequest
import com.chemicalinsightsapisciapi.requests.SearchAssayAnnotationsByOfficialSymbolRequest
import com.chemicalinsightsapisciapi.requests.SearchAssayAnnotationsByTissueRequest
import java.util.concurrent.CompletableFuture

/** Per-endpoint (aeid) assay-design annotations: assay/source/target/gene metadata. */
class AsyncHazardTargetedAssaysAssayAnnotation
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Search assay annotations by aeid
     *
     * Returns assay annotation records for an invitrodb assay endpoint id (aeid).
     */
    fun searchAssayAnnotationsByAeid(
        request: SearchAssayAnnotationsByAeidRequest
    ): CompletableFuture<AssayAnnotationsSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/assay-annotation/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationsSearchResponse>(),
            errorType = SearchAssayAnnotationsByAeidError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search assay annotations by aeid
     *
     * Returns assay annotation records for an invitrodb assay endpoint id (aeid).
     */
    fun searchAssayAnnotationsByAeidAsResult(
        request: SearchAssayAnnotationsByAeidRequest
    ): CompletableFuture<
        ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByAeidError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/assay-annotation/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationsSearchResponse>(),
            errorType = SearchAssayAnnotationsByAeidError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search assay annotations by assay name
     *
     * Returns assay annotation records matching a human-readable assay name (case-insensitive).
     */
    fun searchAssayAnnotationsByAssayName(
        request: SearchAssayAnnotationsByAssayNameRequest
    ): CompletableFuture<AssayAnnotationsSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/assay-annotation/search/by-assay-name/{assayName}"
                ),
            templateParams = listOf(TemplateParam("assayName", request.assayName)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationsSearchResponse>(),
            errorType = SearchAssayAnnotationsByAssayNameError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search assay annotations by assay name
     *
     * Returns assay annotation records matching a human-readable assay name (case-insensitive).
     */
    fun searchAssayAnnotationsByAssayNameAsResult(
        request: SearchAssayAnnotationsByAssayNameRequest
    ): CompletableFuture<
        ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByAssayNameError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/assay-annotation/search/by-assay-name/{assayName}"
                ),
            templateParams = listOf(TemplateParam("assayName", request.assayName)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationsSearchResponse>(),
            errorType = SearchAssayAnnotationsByAssayNameError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search assay annotations by NCBI taxon id
     *
     * Returns assay annotation records for a NCBI taxonomy id of the assay organism.
     */
    fun searchAssayAnnotationsByNcbiTaxonId(
        request: SearchAssayAnnotationsByNcbiTaxonIdRequest
    ): CompletableFuture<AssayAnnotationsSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/assay-annotation/search/by-ncbi-taxon-id/{ncbiTaxonId}"
                ),
            templateParams = listOf(TemplateParam("ncbiTaxonId", request.ncbiTaxonId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationsSearchResponse>(),
            errorType = SearchAssayAnnotationsByNcbiTaxonIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search assay annotations by NCBI taxon id
     *
     * Returns assay annotation records for a NCBI taxonomy id of the assay organism.
     */
    fun searchAssayAnnotationsByNcbiTaxonIdAsResult(
        request: SearchAssayAnnotationsByNcbiTaxonIdRequest
    ): CompletableFuture<
        ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByNcbiTaxonIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/assay-annotation/search/by-ncbi-taxon-id/{ncbiTaxonId}"
                ),
            templateParams = listOf(TemplateParam("ncbiTaxonId", request.ncbiTaxonId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationsSearchResponse>(),
            errorType = SearchAssayAnnotationsByNcbiTaxonIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search assay annotations by official gene symbol
     *
     * Returns assay annotation records whose semicolon-delimited official gene symbol list contains
     * the given symbol (case-insensitive, partial match).
     */
    fun searchAssayAnnotationsByOfficialSymbol(
        request: SearchAssayAnnotationsByOfficialSymbolRequest
    ): CompletableFuture<AssayAnnotationsSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/assay-annotation/search/by-official-symbol/{symbol}"
                ),
            templateParams = listOf(TemplateParam("symbol", request.symbol)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationsSearchResponse>(),
            errorType = SearchAssayAnnotationsByOfficialSymbolError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search assay annotations by official gene symbol
     *
     * Returns assay annotation records whose semicolon-delimited official gene symbol list contains
     * the given symbol (case-insensitive, partial match).
     */
    fun searchAssayAnnotationsByOfficialSymbolAsResult(
        request: SearchAssayAnnotationsByOfficialSymbolRequest
    ): CompletableFuture<
        ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByOfficialSymbolError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/assay-annotation/search/by-official-symbol/{symbol}"
                ),
            templateParams = listOf(TemplateParam("symbol", request.symbol)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationsSearchResponse>(),
            errorType = SearchAssayAnnotationsByOfficialSymbolError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search assay annotations by tissue
     *
     * Returns assay annotation records matching a tissue of origin (case-insensitive).
     */
    fun searchAssayAnnotationsByTissue(
        request: SearchAssayAnnotationsByTissueRequest
    ): CompletableFuture<AssayAnnotationsSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/assay-annotation/search/by-tissue/{tissue}"
                ),
            templateParams = listOf(TemplateParam("tissue", request.tissue)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationsSearchResponse>(),
            errorType = SearchAssayAnnotationsByTissueError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Search assay annotations by tissue
     *
     * Returns assay annotation records matching a tissue of origin (case-insensitive).
     */
    fun searchAssayAnnotationsByTissueAsResult(
        request: SearchAssayAnnotationsByTissueRequest
    ): CompletableFuture<
        ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByTissueError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/assay-annotation/search/by-tissue/{tissue}"
                ),
            templateParams = listOf(TemplateParam("tissue", request.tissue)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationsSearchResponse>(),
            errorType = SearchAssayAnnotationsByTissueError.errorType,
            auth = AuthScheme.none(),
        )
}
