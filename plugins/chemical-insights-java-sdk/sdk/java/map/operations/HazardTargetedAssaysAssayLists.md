<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardTargetedAssaysAssayLists — operations

Accessor: `client.hazardTargetedAssaysAssayLists()` · Async: `client.async().hazardTargetedAssaysAssayLists()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysAssayLists.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysAssayLists.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchAssayListsByAeid

- **Route**: `GET /hazard/targeted-assays/assay-lists/search/by-aeid/{aeid}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `AssayListsSearchResponse searchAssayListsByAeid(SearchAssayListsByAeidRequest request)`
  - builder: `SearchAssayListsByAeidRequest.builder().aeid(…).build()`
- **Result**: `ApiResult<AssayListsSearchResponse, SearchAssayListsByAeidError> searchAssayListsByAeidAsResult(SearchAssayListsByAeidRequest request)`
- **Error**: `SearchAssayListsByAeidException` holding `SearchAssayListsByAeidError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchAssayListsByAeidRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchAssayListsByAeidRequest.kt` |
| `AssayListsSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayListsSearchResponse.kt` |
| `SearchAssayListsByAeidError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayListsByAeidError.kt` |
| `SearchAssayListsByAeidException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayListsByAeidError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchAssayListsByName

- **Route**: `GET /hazard/targeted-assays/assay-lists/search/by-name/{name}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `AssayListsSearchResponse searchAssayListsByName(SearchAssayListsByNameRequest request)`
  - builder: `SearchAssayListsByNameRequest.builder().name(…).build()`
- **Result**: `ApiResult<AssayListsSearchResponse, SearchAssayListsByNameError> searchAssayListsByNameAsResult(SearchAssayListsByNameRequest request)`
- **Error**: `SearchAssayListsByNameException` holding `SearchAssayListsByNameError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchAssayListsByNameRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchAssayListsByNameRequest.kt` |
| `AssayListsSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayListsSearchResponse.kt` |
| `SearchAssayListsByNameError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayListsByNameError.kt` |
| `SearchAssayListsByNameException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayListsByNameError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

