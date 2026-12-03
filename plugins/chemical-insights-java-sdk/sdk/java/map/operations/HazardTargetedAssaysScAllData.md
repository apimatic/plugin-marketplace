<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardTargetedAssaysScAllData — operations

Accessor: `client.hazardTargetedAssaysScAllData()` · Async: `client.async().hazardTargetedAssaysScAllData()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysScAllData.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysScAllData.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchScAllDataByAeid

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc/search/by-aeid/{aeid}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ScAllDataSearchResponse searchScAllDataByAeid(SearchScAllDataByAeidRequest request)`
  - builder: `SearchScAllDataByAeidRequest.builder().aeid(…).build()`
- **Result**: `ApiResult<ScAllDataSearchResponse, SearchScAllDataByAeidError> searchScAllDataByAeidAsResult(SearchScAllDataByAeidRequest request)`
- **Error**: `SearchScAllDataByAeidException` holding `SearchScAllDataByAeidError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchScAllDataByAeidRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchScAllDataByAeidRequest.kt` |
| `ScAllDataSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ScAllDataSearchResponse.kt` |
| `SearchScAllDataByAeidError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScAllDataByAeidError.kt` |
| `SearchScAllDataByAeidException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScAllDataByAeidError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchScAllDataByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ScAllDataSearchResponse searchScAllDataByCichemId(SearchScAllDataByCichemIdRequest request)`
  - builder: `SearchScAllDataByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<ScAllDataSearchResponse, SearchScAllDataByCichemIdError> searchScAllDataByCichemIdAsResult(SearchScAllDataByCichemIdRequest request)`
- **Error**: `SearchScAllDataByCichemIdException` holding `SearchScAllDataByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchScAllDataByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchScAllDataByCichemIdRequest.kt` |
| `ScAllDataSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ScAllDataSearchResponse.kt` |
| `SearchScAllDataByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScAllDataByCichemIdError.kt` |
| `SearchScAllDataByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScAllDataByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

