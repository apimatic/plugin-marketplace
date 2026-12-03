package com.chemicalinsightsapisciapi.api.async

import com.chemicalinsightsapisciapi.Server
import com.chemicalinsightsapisciapi.core.RawClient
import com.chemicalinsightsapisciapi.core.auth.AuthScheme
import com.chemicalinsightsapisciapi.core.http.HttpMethod
import com.chemicalinsightsapisciapi.core.models.ApiResult
import com.chemicalinsightsapisciapi.core.request.TextRequest
import com.chemicalinsightsapisciapi.core.response.JsonResponse
import com.chemicalinsightsapisciapi.errors.PostByEqualError
import com.chemicalinsightsapisciapi.models.ChemicalBatchSearchResponse
import com.chemicalinsightsapisciapi.requests.PostByEqualRequest
import java.util.concurrent.CompletableFuture

/** Read-only chemical search by modified search value */
class AsyncChemicalSearch
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Batch search chemicals by modified value equality
     *
     * Accepts UTF-8 newline-separated terms (LF, CRLF or CR). Trims each line and ignores blank
     * lines. Uses the same normalization and equality lookup as GET equal, with no prefix/contains
     * fallback. Defaults (configurable): at most 1,000 nonblank terms, 255 characters per trimmed
     * term, and 1,048,576 request-body bytes. Validates the whole batch before lookup. Returns all
     * exact matches, grouped by input order and ordered by rank, search value and id within each
     * term. Repeated inputs and duplicate chemicals are retained. isDuplicate is true if a nonblank
     * cichemId was already returned in this request, otherwise false. Each unmatched term returns
     * one row with null chemical fields, the submitted searchValue, existing no-match messages in
     * searchMsg and CASRN/InChIKey suggestions when available. Matched rows have empty searchMsg
     * and suggestions. No projection, sorting or result truncation.
     */
    fun postByEqual(
        request: PostByEqualRequest
    ): CompletableFuture<List<ChemicalBatchSearchResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/search/equal"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = TextRequest(request.body),
            responseType = JsonResponse.of<List<ChemicalBatchSearchResponse>>(),
            errorType = PostByEqualError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Batch search chemicals by modified value equality
     *
     * Accepts UTF-8 newline-separated terms (LF, CRLF or CR). Trims each line and ignores blank
     * lines. Uses the same normalization and equality lookup as GET equal, with no prefix/contains
     * fallback. Defaults (configurable): at most 1,000 nonblank terms, 255 characters per trimmed
     * term, and 1,048,576 request-body bytes. Validates the whole batch before lookup. Returns all
     * exact matches, grouped by input order and ordered by rank, search value and id within each
     * term. Repeated inputs and duplicate chemicals are retained. isDuplicate is true if a nonblank
     * cichemId was already returned in this request, otherwise false. Each unmatched term returns
     * one row with null chemical fields, the submitted searchValue, existing no-match messages in
     * searchMsg and CASRN/InChIKey suggestions when available. Matched rows have empty searchMsg
     * and suggestions. No projection, sorting or result truncation.
     */
    fun postByEqualAsResult(
        request: PostByEqualRequest
    ): CompletableFuture<ApiResult<List<ChemicalBatchSearchResponse>, PostByEqualError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/search/equal"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = TextRequest(request.body),
            responseType = JsonResponse.of<List<ChemicalBatchSearchResponse>>(),
            errorType = PostByEqualError.errorType,
            auth = AuthScheme.none(),
        )
}
