<!-- Generated file — do not edit; regenerated with the SDK. -->

# Ivive — operations

Accessor: `client.ivive()` · Async: `client.async().ivive()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/Ivive.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncIvive.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### batchSearchByCichemIds

- **Route**: `POST /exposure/ivive/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<IviveFullResponse> batchSearchByCichemIds(BatchSearchByCichemIdsRequest request)`
  - builder: `BatchSearchByCichemIdsRequest.builder().body(…).build()`
- **Result**: `ApiResult<List<IviveFullResponse>, BatchSearchByCichemIdsError> batchSearchByCichemIdsAsResult(BatchSearchByCichemIdsRequest request)`
- **Error**: `BatchSearchByCichemIdsException` holding `BatchSearchByCichemIdsError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `BatchSearchByCichemIdsRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/BatchSearchByCichemIdsRequest.kt` |
| `IviveBatchRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/IviveBatchRequest.kt` |
| `IviveFullResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/IviveFullResponse.kt` |
| `BatchSearchByCichemIdsError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIdsError.kt` |
| `BatchSearchByCichemIdsException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIdsError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### getByCichemId6

- **Route**: `GET /exposure/ivive/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<IviveFullResponse> getByCichemId6(GetByCichemId6Request request)`
  - builder: `GetByCichemId6Request.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<IviveFullResponse>, GetByCichemId6Error> getByCichemId6AsResult(GetByCichemId6Request request)`
- **Error**: `GetByCichemId6Exception` holding `GetByCichemId6Error` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetByCichemId6Request` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetByCichemId6Request.kt` |
| `IviveFullResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/IviveFullResponse.kt` |
| `GetByCichemId6Error` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId6Error.kt` |
| `GetByCichemId6Exception` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId6Error.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

