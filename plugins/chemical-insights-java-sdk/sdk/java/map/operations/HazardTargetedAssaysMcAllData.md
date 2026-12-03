<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardTargetedAssaysMcAllData — operations

Accessor: `client.hazardTargetedAssaysMcAllData()` · Async: `client.async().hazardTargetedAssaysMcAllData()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysMcAllData.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysMcAllData.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchMcAllDataByAeid

- **Route**: `GET /hazard/targeted-assays/bioactivity/mc/search/by-aeid/{aeid}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `McAllDataSearchResponse searchMcAllDataByAeid(SearchMcAllDataByAeidRequest request)`
  - builder: `SearchMcAllDataByAeidRequest.builder().aeid(…).build()`
- **Result**: `ApiResult<McAllDataSearchResponse, SearchMcAllDataByAeidError> searchMcAllDataByAeidAsResult(SearchMcAllDataByAeidRequest request)`
- **Error**: `SearchMcAllDataByAeidException` holding `SearchMcAllDataByAeidError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchMcAllDataByAeidRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchMcAllDataByAeidRequest.kt` |
| `McAllDataSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/McAllDataSearchResponse.kt` |
| `SearchMcAllDataByAeidError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcAllDataByAeidError.kt` |
| `SearchMcAllDataByAeidException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcAllDataByAeidError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchMcAllDataByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/mc/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `McAllDataSearchResponse searchMcAllDataByCichemId(SearchMcAllDataByCichemIdRequest request)`
  - builder: `SearchMcAllDataByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<McAllDataSearchResponse, SearchMcAllDataByCichemIdError> searchMcAllDataByCichemIdAsResult(SearchMcAllDataByCichemIdRequest request)`
- **Error**: `SearchMcAllDataByCichemIdException` holding `SearchMcAllDataByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchMcAllDataByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchMcAllDataByCichemIdRequest.kt` |
| `McAllDataSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/McAllDataSearchResponse.kt` |
| `SearchMcAllDataByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcAllDataByCichemIdError.kt` |
| `SearchMcAllDataByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcAllDataByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

