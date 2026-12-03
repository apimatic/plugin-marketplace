<!-- Generated file — do not edit; regenerated with the SDK. -->

# ProductionUse — operations

Accessor: `client.productionUse()` · Async: `client.async().productionUse()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ProductionUse.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncProductionUse.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### batchProductionUseByCichemId

- **Route**: `POST /exposure/emission/production-use/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<String> batchProductionUseByCichemId(BatchProductionUseByCichemIdRequest request)`
  - builder: `BatchProductionUseByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<List<String>, BatchProductionUseByCichemIdError> batchProductionUseByCichemIdAsResult(BatchProductionUseByCichemIdRequest request)`
- **Error**: `BatchProductionUseByCichemIdException` holding `BatchProductionUseByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `BatchProductionUseByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/BatchProductionUseByCichemIdRequest.kt` |
| `EmissionCichemIdBatchRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/EmissionCichemIdBatchRequest.kt` |
| `BatchProductionUseByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchProductionUseByCichemIdError.kt` |
| `BatchProductionUseByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchProductionUseByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### getProductionUseByCichemId

- **Route**: `GET /exposure/emission/production-use/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<String> getProductionUseByCichemId(GetProductionUseByCichemIdRequest request)`
  - builder: `GetProductionUseByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<String>, GetProductionUseByCichemIdError> getProductionUseByCichemIdAsResult(GetProductionUseByCichemIdRequest request)`
- **Error**: `GetProductionUseByCichemIdException` holding `GetProductionUseByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetProductionUseByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetProductionUseByCichemIdRequest.kt` |
| `ProductionUseProjection` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/enums/ProductionUseProjection.kt` |
| `GetProductionUseByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetProductionUseByCichemIdError.kt` |
| `GetProductionUseByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetProductionUseByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

