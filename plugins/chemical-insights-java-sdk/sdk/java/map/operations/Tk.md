<!-- Generated file — do not edit; regenerated with the SDK. -->

# Tk — operations

Accessor: `client.tk()` · Async: `client.async().tk()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/Tk.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncTk.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### getByCichemId5

- **Route**: `GET /exposure/ivive/tk/exec-summary/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<TkExecSummaryResponse> getByCichemId5(GetByCichemId5Request request)`
  - builder: `GetByCichemId5Request.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<TkExecSummaryResponse>, GetByCichemId5Error> getByCichemId5AsResult(GetByCichemId5Request request)`
- **Error**: `GetByCichemId5Exception` holding `GetByCichemId5Error` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetByCichemId5Request` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetByCichemId5Request.kt` |
| `TkExecSummaryResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/TkExecSummaryResponse.kt` |
| `GetByCichemId5Error` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId5Error.kt` |
| `GetByCichemId5Exception` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId5Error.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### getMetrics

- **Route**: `GET /exposure/ivive/tk/exec-summary`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<HttkMetricsResponse> getMetrics()`
- **Result**: `ApiResult<List<HttkMetricsResponse>, GetMetricsError> getMetricsAsResult()`
- **Error**: `GetMetricsException` holding `GetMetricsError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HttkMetricsResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/HttkMetricsResponse.kt` |
| `GetMetricsError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetMetricsError.kt` |
| `GetMetricsException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetMetricsError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

