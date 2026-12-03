<!-- Generated file — do not edit; regenerated with the SDK. -->

# Emission — operations

Accessor: `client.emission()` · Async: `client.async().emission()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/Emission.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncEmission.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### batchEmissionByCichemId

- **Route**: `POST /exposure/emission/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<String> batchEmissionByCichemId(BatchEmissionByCichemIdRequest request)`
  - builder: `BatchEmissionByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<List<String>, BatchEmissionByCichemIdError> batchEmissionByCichemIdAsResult(BatchEmissionByCichemIdRequest request)`
- **Error**: `BatchEmissionByCichemIdException` holding `BatchEmissionByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `BatchEmissionByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/BatchEmissionByCichemIdRequest.kt` |
| `EmissionCichemIdBatchRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/EmissionCichemIdBatchRequest.kt` |
| `BatchEmissionByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchEmissionByCichemIdError.kt` |
| `BatchEmissionByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchEmissionByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### getEmissionByCichemId

- **Route**: `GET /exposure/emission/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<String> getEmissionByCichemId(GetEmissionByCichemIdRequest request)`
  - builder: `GetEmissionByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<String>, GetEmissionByCichemIdError> getEmissionByCichemIdAsResult(GetEmissionByCichemIdRequest request)`
- **Error**: `GetEmissionByCichemIdException` holding `GetEmissionByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetEmissionByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetEmissionByCichemIdRequest.kt` |
| `EmissionProjection` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/enums/EmissionProjection.kt` |
| `GetEmissionByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetEmissionByCichemIdError.kt` |
| `GetEmissionByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetEmissionByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

