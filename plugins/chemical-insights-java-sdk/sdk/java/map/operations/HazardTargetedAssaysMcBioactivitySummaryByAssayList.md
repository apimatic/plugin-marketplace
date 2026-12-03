<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardTargetedAssaysMcBioactivitySummaryByAssayList — operations

Accessor: `client.hazardTargetedAssaysMcBioactivitySummaryByAssayList()` · Async: `client.async().hazardTargetedAssaysMcBioactivitySummaryByAssayList()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysMcBioactivitySummaryByAssayList.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysMcBioactivitySummaryByAssayList.kt` · 3 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchMcBioactivitySummaryByAssayListByAssayListId

- **Route**: `GET /hazard/targeted-assays/bioactivity/mc/summary/assay-list/search/by-assay-list-id/{assayListId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `McBioactivitySummaryByAssayListSearchResponse searchMcBioactivitySummaryByAssayListByAssayListId(SearchMcBioactivitySummaryByAssayListByAssayListIdRequest request)`
  - builder: `SearchMcBioactivitySummaryByAssayListByAssayListIdRequest.builder().assayListId(…).build()`
- **Result**: `ApiResult<McBioactivitySummaryByAssayListSearchResponse, SearchMcBioactivitySummaryByAssayListByAssayListIdError> searchMcBioactivitySummaryByAssayListByAssayListIdAsResult(SearchMcBioactivitySummaryByAssayListByAssayListIdRequest request)`
- **Error**: `SearchMcBioactivitySummaryByAssayListByAssayListIdException` holding `SearchMcBioactivitySummaryByAssayListByAssayListIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchMcBioactivitySummaryByAssayListByAssayListIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchMcBioactivitySummaryByAssayListByAssayListIdRequest.kt` |
| `McBioactivitySummaryByAssayListSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/McBioactivitySummaryByAssayListSearchResponse.kt` |
| `SearchMcBioactivitySummaryByAssayListByAssayListIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByAssayListIdError.kt` |
| `SearchMcBioactivitySummaryByAssayListByAssayListIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByAssayListIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchMcBioactivitySummaryByAssayListByAssayListName

- **Route**: `GET /hazard/targeted-assays/bioactivity/mc/summary/assay-list/search/by-assay-list-name/{assayListName}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `McBioactivitySummaryByAssayListSearchResponse searchMcBioactivitySummaryByAssayListByAssayListName(SearchMcBioactivitySummaryByAssayListByAssayListNameRequest request)`
  - builder: `SearchMcBioactivitySummaryByAssayListByAssayListNameRequest.builder().assayListName(…).build()`
- **Result**: `ApiResult<McBioactivitySummaryByAssayListSearchResponse, SearchMcBioactivitySummaryByAssayListByAssayListNameError> searchMcBioactivitySummaryByAssayListByAssayListNameAsResult(SearchMcBioactivitySummaryByAssayListByAssayListNameRequest request)`
- **Error**: `SearchMcBioactivitySummaryByAssayListByAssayListNameException` holding `SearchMcBioactivitySummaryByAssayListByAssayListNameError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchMcBioactivitySummaryByAssayListByAssayListNameRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchMcBioactivitySummaryByAssayListByAssayListNameRequest.kt` |
| `McBioactivitySummaryByAssayListSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/McBioactivitySummaryByAssayListSearchResponse.kt` |
| `SearchMcBioactivitySummaryByAssayListByAssayListNameError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByAssayListNameError.kt` |
| `SearchMcBioactivitySummaryByAssayListByAssayListNameException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByAssayListNameError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchMcBioactivitySummaryByAssayListByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/mc/summary/assay-list/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `McBioactivitySummaryByAssayListSearchResponse searchMcBioactivitySummaryByAssayListByCichemId(SearchMcBioactivitySummaryByAssayListByCichemIdRequest request)`
  - builder: `SearchMcBioactivitySummaryByAssayListByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<McBioactivitySummaryByAssayListSearchResponse, SearchMcBioactivitySummaryByAssayListByCichemIdError> searchMcBioactivitySummaryByAssayListByCichemIdAsResult(SearchMcBioactivitySummaryByAssayListByCichemIdRequest request)`
- **Error**: `SearchMcBioactivitySummaryByAssayListByCichemIdException` holding `SearchMcBioactivitySummaryByAssayListByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchMcBioactivitySummaryByAssayListByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchMcBioactivitySummaryByAssayListByCichemIdRequest.kt` |
| `McBioactivitySummaryByAssayListSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/McBioactivitySummaryByAssayListSearchResponse.kt` |
| `SearchMcBioactivitySummaryByAssayListByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByCichemIdError.kt` |
| `SearchMcBioactivitySummaryByAssayListByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

