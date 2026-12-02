<!-- Generated file — do not edit; regenerated with the SDK. -->

# TransactionSearch — operations

Accessor: `client.transactionSearch()` · Async: `client.async().transactionSearch()` · Source: `src/main/kotlin/com/paypalserversdk/api/TransactionSearch.kt` · Async source: `src/main/kotlin/com/paypalserversdk/api/async/AsyncTransactionSearch.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchBalances

- **Route**: `GET /v1/reporting/balances`
- **Auth**: `oauth2`
- **Signature**: `BalancesResponse searchBalances(SearchBalancesRequest request)`
  - builder: `SearchBalancesRequest.builder().build()`
  - optional: `.asOfTime(…)` · `.currencyCode(…)`
- **Result**: `ApiResult<BalancesResponse, SearchBalancesError> searchBalancesAsResult(SearchBalancesRequest request)`
- **Error**: `SearchBalancesException` holding `SearchBalancesError` — **Case A (typed)**
- **Error accessors**: `Optional<DefaultError> defaultError()` [400, 403, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchBalancesRequest` | `src/main/kotlin/com/paypalserversdk/requests/SearchBalancesRequest.kt` |
| `BalancesResponse` | `src/main/kotlin/com/paypalserversdk/models/BalancesResponse.kt` |
| `SearchBalancesError` | `src/main/kotlin/com/paypalserversdk/errors/SearchBalancesError.kt` |
| `SearchBalancesException` | `src/main/kotlin/com/paypalserversdk/errors/SearchBalancesError.kt` |
| `DefaultError` | `src/main/kotlin/com/paypalserversdk/models/DefaultError.kt` |

### searchTransactions

- **Route**: `GET /v1/reporting/transactions`
- **Auth**: `oauth2`
- **Signature**: `SearchResponse searchTransactions(SearchTransactionsRequest request)`
  - builder: `SearchTransactionsRequest.builder().startDate(…).endDate(…).build()`
  - optional: `.transactionId(…)` · `.transactionType(…)` · `.transactionStatus(…)` · `.transactionAmount(…)` · `.transactionCurrency(…)` · `.paymentInstrumentType(…)` · `.storeId(…)` · `.terminalId(…)` · `.fields(…)` · `.balanceAffectingRecordsOnly(…)` · `.pageSize(…)` · `.page(…)`
- **Result**: `ApiResult<SearchResponse, RawError> searchTransactionsAsResult(SearchTransactionsRequest request)`
- **Error**: `RawErrorException` holding `RawError` — **Case B**

| Type | Source |
| --- | --- |
| `SearchTransactionsRequest` | `src/main/kotlin/com/paypalserversdk/requests/SearchTransactionsRequest.kt` |
| `SearchResponse` | `src/main/kotlin/com/paypalserversdk/models/SearchResponse.kt` |

