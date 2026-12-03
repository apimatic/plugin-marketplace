<!-- Generated file — do not edit; regenerated with the SDK. -->

# Httk — operations

Accessor: `client.httk()` · Async: `client.async().httk()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/Httk.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHttk.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### batchSearchByCichemIds3

- **Route**: `POST /exposure/ivive/httk/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<HttkFullResponse> batchSearchByCichemIds3(BatchSearchByCichemIds3Request request)`
  - builder: `BatchSearchByCichemIds3Request.builder().body(…).build()`
- **Result**: `ApiResult<List<HttkFullResponse>, BatchSearchByCichemIds3Error> batchSearchByCichemIds3AsResult(BatchSearchByCichemIds3Request request)`
- **Error**: `BatchSearchByCichemIds3Exception` holding `BatchSearchByCichemIds3Error` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `BatchSearchByCichemIds3Request` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/BatchSearchByCichemIds3Request.kt` |
| `HttkBatchRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/HttkBatchRequest.kt` |
| `HttkFullResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/HttkFullResponse.kt` |
| `BatchSearchByCichemIds3Error` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds3Error.kt` |
| `BatchSearchByCichemIds3Exception` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds3Error.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### getByCichemId9

- **Route**: `GET /exposure/ivive/httk/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<HttkFullResponse> getByCichemId9(GetByCichemId9Request request)`
  - builder: `GetByCichemId9Request.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<HttkFullResponse>, GetByCichemId9Error> getByCichemId9AsResult(GetByCichemId9Request request)`
- **Error**: `GetByCichemId9Exception` holding `GetByCichemId9Error` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetByCichemId9Request` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetByCichemId9Request.kt` |
| `HttkFullResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/HttkFullResponse.kt` |
| `GetByCichemId9Error` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId9Error.kt` |
| `GetByCichemId9Exception` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId9Error.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

