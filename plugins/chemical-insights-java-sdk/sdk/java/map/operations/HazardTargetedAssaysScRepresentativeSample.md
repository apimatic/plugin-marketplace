<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardTargetedAssaysScRepresentativeSample — operations

Accessor: `client.hazardTargetedAssaysScRepresentativeSample()` · Async: `client.async().hazardTargetedAssaysScRepresentativeSample()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysScRepresentativeSample.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysScRepresentativeSample.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchScRepresentativeSampleByAeid

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc/representative/search/by-aeid/{aeid}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ScRepresentativeSampleSearchResponse searchScRepresentativeSampleByAeid(SearchScRepresentativeSampleByAeidRequest request)`
  - builder: `SearchScRepresentativeSampleByAeidRequest.builder().aeid(…).build()`
- **Result**: `ApiResult<ScRepresentativeSampleSearchResponse, SearchScRepresentativeSampleByAeidError> searchScRepresentativeSampleByAeidAsResult(SearchScRepresentativeSampleByAeidRequest request)`
- **Error**: `SearchScRepresentativeSampleByAeidException` holding `SearchScRepresentativeSampleByAeidError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchScRepresentativeSampleByAeidRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchScRepresentativeSampleByAeidRequest.kt` |
| `ScRepresentativeSampleSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ScRepresentativeSampleSearchResponse.kt` |
| `SearchScRepresentativeSampleByAeidError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScRepresentativeSampleByAeidError.kt` |
| `SearchScRepresentativeSampleByAeidException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScRepresentativeSampleByAeidError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchScRepresentativeSampleByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc/representative/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ScRepresentativeSampleSearchResponse searchScRepresentativeSampleByCichemId(SearchScRepresentativeSampleByCichemIdRequest request)`
  - builder: `SearchScRepresentativeSampleByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<ScRepresentativeSampleSearchResponse, SearchScRepresentativeSampleByCichemIdError> searchScRepresentativeSampleByCichemIdAsResult(SearchScRepresentativeSampleByCichemIdRequest request)`
- **Error**: `SearchScRepresentativeSampleByCichemIdException` holding `SearchScRepresentativeSampleByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchScRepresentativeSampleByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchScRepresentativeSampleByCichemIdRequest.kt` |
| `ScRepresentativeSampleSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ScRepresentativeSampleSearchResponse.kt` |
| `SearchScRepresentativeSampleByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScRepresentativeSampleByCichemIdError.kt` |
| `SearchScRepresentativeSampleByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScRepresentativeSampleByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

