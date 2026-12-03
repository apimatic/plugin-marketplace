<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardTargetedAssaysScBioactivitySummaryByAssayList — operations

Accessor: `client.hazardTargetedAssaysScBioactivitySummaryByAssayList()` · Async: `client.async().hazardTargetedAssaysScBioactivitySummaryByAssayList()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysScBioactivitySummaryByAssayList.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysScBioactivitySummaryByAssayList.kt` · 3 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchScBioactivitySummaryByAssayListByAssayListId

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc/summary/assay-list/search/by-assay-list-id/{assayListId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ScBioactivitySummaryByAssayListSearchResponse searchScBioactivitySummaryByAssayListByAssayListId(SearchScBioactivitySummaryByAssayListByAssayListIdRequest request)`
  - builder: `SearchScBioactivitySummaryByAssayListByAssayListIdRequest.builder().assayListId(…).build()`
- **Result**: `ApiResult<ScBioactivitySummaryByAssayListSearchResponse, SearchScBioactivitySummaryByAssayListByAssayListIdError> searchScBioactivitySummaryByAssayListByAssayListIdAsResult(SearchScBioactivitySummaryByAssayListByAssayListIdRequest request)`
- **Error**: `SearchScBioactivitySummaryByAssayListByAssayListIdException` holding `SearchScBioactivitySummaryByAssayListByAssayListIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchScBioactivitySummaryByAssayListByAssayListIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchScBioactivitySummaryByAssayListByAssayListIdRequest.kt` |
| `ScBioactivitySummaryByAssayListSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ScBioactivitySummaryByAssayListSearchResponse.kt` |
| `SearchScBioactivitySummaryByAssayListByAssayListIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByAssayListIdError.kt` |
| `SearchScBioactivitySummaryByAssayListByAssayListIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByAssayListIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchScBioactivitySummaryByAssayListByAssayListName

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc/summary/assay-list/search/by-assay-list-name/{assayListName}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ScBioactivitySummaryByAssayListSearchResponse searchScBioactivitySummaryByAssayListByAssayListName(SearchScBioactivitySummaryByAssayListByAssayListNameRequest request)`
  - builder: `SearchScBioactivitySummaryByAssayListByAssayListNameRequest.builder().assayListName(…).build()`
- **Result**: `ApiResult<ScBioactivitySummaryByAssayListSearchResponse, SearchScBioactivitySummaryByAssayListByAssayListNameError> searchScBioactivitySummaryByAssayListByAssayListNameAsResult(SearchScBioactivitySummaryByAssayListByAssayListNameRequest request)`
- **Error**: `SearchScBioactivitySummaryByAssayListByAssayListNameException` holding `SearchScBioactivitySummaryByAssayListByAssayListNameError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchScBioactivitySummaryByAssayListByAssayListNameRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchScBioactivitySummaryByAssayListByAssayListNameRequest.kt` |
| `ScBioactivitySummaryByAssayListSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ScBioactivitySummaryByAssayListSearchResponse.kt` |
| `SearchScBioactivitySummaryByAssayListByAssayListNameError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByAssayListNameError.kt` |
| `SearchScBioactivitySummaryByAssayListByAssayListNameException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByAssayListNameError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchScBioactivitySummaryByAssayListByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc/summary/assay-list/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ScBioactivitySummaryByAssayListSearchResponse searchScBioactivitySummaryByAssayListByCichemId(SearchScBioactivitySummaryByAssayListByCichemIdRequest request)`
  - builder: `SearchScBioactivitySummaryByAssayListByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<ScBioactivitySummaryByAssayListSearchResponse, SearchScBioactivitySummaryByAssayListByCichemIdError> searchScBioactivitySummaryByAssayListByCichemIdAsResult(SearchScBioactivitySummaryByAssayListByCichemIdRequest request)`
- **Error**: `SearchScBioactivitySummaryByAssayListByCichemIdException` holding `SearchScBioactivitySummaryByAssayListByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchScBioactivitySummaryByAssayListByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchScBioactivitySummaryByAssayListByCichemIdRequest.kt` |
| `ScBioactivitySummaryByAssayListSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ScBioactivitySummaryByAssayListSearchResponse.kt` |
| `SearchScBioactivitySummaryByAssayListByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByCichemIdError.kt` |
| `SearchScBioactivitySummaryByAssayListByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

