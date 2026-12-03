<!-- Generated file — do not edit; regenerated with the SDK. -->

# Invivo — operations

Accessor: `client.invivo()` · Async: `client.async().invivo()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/Invivo.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncInvivo.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### batchSearchByCichemIds1

- **Route**: `POST /exposure/ivive/invivo/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<InvivoFullResponse> batchSearchByCichemIds1(BatchSearchByCichemIds1Request request)`
  - builder: `BatchSearchByCichemIds1Request.builder().body(…).build()`
- **Result**: `ApiResult<List<InvivoFullResponse>, BatchSearchByCichemIds1Error> batchSearchByCichemIds1AsResult(BatchSearchByCichemIds1Request request)`
- **Error**: `BatchSearchByCichemIds1Exception` holding `BatchSearchByCichemIds1Error` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `BatchSearchByCichemIds1Request` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/BatchSearchByCichemIds1Request.kt` |
| `InvivoBatchRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/InvivoBatchRequest.kt` |
| `InvivoFullResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/InvivoFullResponse.kt` |
| `BatchSearchByCichemIds1Error` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds1Error.kt` |
| `BatchSearchByCichemIds1Exception` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds1Error.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### getByCichemId7

- **Route**: `GET /exposure/ivive/invivo/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<InvivoFullResponse> getByCichemId7(GetByCichemId7Request request)`
  - builder: `GetByCichemId7Request.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<InvivoFullResponse>, GetByCichemId7Error> getByCichemId7AsResult(GetByCichemId7Request request)`
- **Error**: `GetByCichemId7Exception` holding `GetByCichemId7Error` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetByCichemId7Request` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetByCichemId7Request.kt` |
| `InvivoFullResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/InvivoFullResponse.kt` |
| `GetByCichemId7Error` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId7Error.kt` |
| `GetByCichemId7Exception` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId7Error.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

