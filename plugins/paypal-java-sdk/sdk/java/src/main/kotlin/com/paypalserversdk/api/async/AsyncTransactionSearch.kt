package com.paypalserversdk.api.async

import com.paypalserversdk.AuthSchemes
import com.paypalserversdk.Server
import com.paypalserversdk.core.RawClient
import com.paypalserversdk.core.errorresponse.RawError
import com.paypalserversdk.core.errorresponse.RawErrorType
import com.paypalserversdk.core.http.HttpMethod
import com.paypalserversdk.core.models.ApiResult
import com.paypalserversdk.core.models.Param
import com.paypalserversdk.core.request.EmptyBody
import com.paypalserversdk.core.response.JsonResponse
import com.paypalserversdk.errors.SearchBalancesError
import com.paypalserversdk.models.BalancesResponse
import com.paypalserversdk.models.SearchResponse
import com.paypalserversdk.requests.SearchBalancesRequest
import com.paypalserversdk.requests.SearchTransactionsRequest
import java.util.concurrent.CompletableFuture

/**
 * Use the `/transactions` resource to list transactions and the `/balances` resource to list
 * balances.
 */
class AsyncTransactionSearch
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * List all balances
     *
     * List all balances. Specify date time to list balances for that time that appear in the
     * response. Notes: It takes a maximum of three hours for balances to appear in the list
     * balances call. This call lists balances upto the previous three years.
     */
    fun searchBalances(request: SearchBalancesRequest): CompletableFuture<BalancesResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v1/reporting/balances"),
            templateParams = emptyList(),
            queryParams =
                listOf(
                    Param("as_of_time", request.asOfTime),
                    Param("currency_code", request.currencyCode),
                ),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BalancesResponse>(),
            errorType = SearchBalancesError.errorType,
            auth = auth.oauth2,
        )

    /**
     * List all balances
     *
     * List all balances. Specify date time to list balances for that time that appear in the
     * response. Notes: It takes a maximum of three hours for balances to appear in the list
     * balances call. This call lists balances upto the previous three years.
     */
    fun searchBalancesAsResult(
        request: SearchBalancesRequest
    ): CompletableFuture<ApiResult<BalancesResponse, SearchBalancesError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v1/reporting/balances"),
            templateParams = emptyList(),
            queryParams =
                listOf(
                    Param("as_of_time", request.asOfTime),
                    Param("currency_code", request.currencyCode),
                ),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BalancesResponse>(),
            errorType = SearchBalancesError.errorType,
            auth = auth.oauth2,
        )

    /**
     * List transactions
     *
     * Lists transactions. Specify one or more query parameters to filter the transaction that
     * appear in the response. Notes: If you specify one or more optional query parameters, the
     * ending_balance response field is empty. It takes a maximum of three hours for executed
     * transactions to appear in the list transactions call. This call lists transaction for the
     * previous three years.
     */
    fun searchTransactions(request: SearchTransactionsRequest): CompletableFuture<SearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v1/reporting/transactions"),
            templateParams = emptyList(),
            queryParams =
                listOf(
                    Param("start_date", request.startDate),
                    Param("end_date", request.endDate),
                    Param("transaction_id", request.transactionId),
                    Param("transaction_type", request.transactionType),
                    Param("transaction_status", request.transactionStatus),
                    Param("transaction_amount", request.transactionAmount),
                    Param("transaction_currency", request.transactionCurrency),
                    Param("payment_instrument_type", request.paymentInstrumentType),
                    Param("store_id", request.storeId),
                    Param("terminal_id", request.terminalId),
                    Param("fields", request.fields),
                    Param("balance_affecting_records_only", request.balanceAffectingRecordsOnly),
                    Param("page_size", request.pageSize),
                    Param("page", request.page),
                ),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<SearchResponse>(),
            errorType = RawErrorType,
            auth = auth.oauth2,
        )

    /**
     * List transactions
     *
     * Lists transactions. Specify one or more query parameters to filter the transaction that
     * appear in the response. Notes: If you specify one or more optional query parameters, the
     * ending_balance response field is empty. It takes a maximum of three hours for executed
     * transactions to appear in the list transactions call. This call lists transaction for the
     * previous three years.
     */
    fun searchTransactionsAsResult(
        request: SearchTransactionsRequest
    ): CompletableFuture<ApiResult<SearchResponse, RawError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v1/reporting/transactions"),
            templateParams = emptyList(),
            queryParams =
                listOf(
                    Param("start_date", request.startDate),
                    Param("end_date", request.endDate),
                    Param("transaction_id", request.transactionId),
                    Param("transaction_type", request.transactionType),
                    Param("transaction_status", request.transactionStatus),
                    Param("transaction_amount", request.transactionAmount),
                    Param("transaction_currency", request.transactionCurrency),
                    Param("payment_instrument_type", request.paymentInstrumentType),
                    Param("store_id", request.storeId),
                    Param("terminal_id", request.terminalId),
                    Param("fields", request.fields),
                    Param("balance_affecting_records_only", request.balanceAffectingRecordsOnly),
                    Param("page_size", request.pageSize),
                    Param("page", request.page),
                ),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<SearchResponse>(),
            errorType = RawErrorType,
            auth = auth.oauth2,
        )
}
