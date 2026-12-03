<!-- Generated file — do not edit; regenerated with the SDK. -->

# PredictedEmission — operations

Accessor: `client.predictedEmission()` · Async: `client.async().predictedEmission()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/PredictedEmission.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncPredictedEmission.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### batchPredictedEmissionByCichemId

- **Route**: `POST /exposure/emission/predicted/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<String> batchPredictedEmissionByCichemId(BatchPredictedEmissionByCichemIdRequest request)`
  - builder: `BatchPredictedEmissionByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<List<String>, BatchPredictedEmissionByCichemIdError> batchPredictedEmissionByCichemIdAsResult(BatchPredictedEmissionByCichemIdRequest request)`
- **Error**: `BatchPredictedEmissionByCichemIdException` holding `BatchPredictedEmissionByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `BatchPredictedEmissionByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/BatchPredictedEmissionByCichemIdRequest.kt` |
| `EmissionCichemIdBatchRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/EmissionCichemIdBatchRequest.kt` |
| `BatchPredictedEmissionByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchPredictedEmissionByCichemIdError.kt` |
| `BatchPredictedEmissionByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchPredictedEmissionByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### getPredictedEmissionByCichemId

- **Route**: `GET /exposure/emission/predicted/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<String> getPredictedEmissionByCichemId(GetPredictedEmissionByCichemIdRequest request)`
  - builder: `GetPredictedEmissionByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<String>, GetPredictedEmissionByCichemIdError> getPredictedEmissionByCichemIdAsResult(GetPredictedEmissionByCichemIdRequest request)`
- **Error**: `GetPredictedEmissionByCichemIdException` holding `GetPredictedEmissionByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetPredictedEmissionByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetPredictedEmissionByCichemIdRequest.kt` |
| `EmissionProjection` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/enums/EmissionProjection.kt` |
| `GetPredictedEmissionByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetPredictedEmissionByCichemIdError.kt` |
| `GetPredictedEmissionByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetPredictedEmissionByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

