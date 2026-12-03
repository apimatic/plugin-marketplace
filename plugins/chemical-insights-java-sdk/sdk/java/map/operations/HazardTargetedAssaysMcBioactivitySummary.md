<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardTargetedAssaysMcBioactivitySummary — operations

Accessor: `client.hazardTargetedAssaysMcBioactivitySummary()` · Async: `client.async().hazardTargetedAssaysMcBioactivitySummary()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysMcBioactivitySummary.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysMcBioactivitySummary.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchMcBioactivitySummaryByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/mc/summary/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `McBioactivitySummarySearchResponse searchMcBioactivitySummaryByCichemId(SearchMcBioactivitySummaryByCichemIdRequest request)`
  - builder: `SearchMcBioactivitySummaryByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<McBioactivitySummarySearchResponse, SearchMcBioactivitySummaryByCichemIdError> searchMcBioactivitySummaryByCichemIdAsResult(SearchMcBioactivitySummaryByCichemIdRequest request)`
- **Error**: `SearchMcBioactivitySummaryByCichemIdException` holding `SearchMcBioactivitySummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchMcBioactivitySummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchMcBioactivitySummaryByCichemIdRequest.kt` |
| `McBioactivitySummarySearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/McBioactivitySummarySearchResponse.kt` |
| `SearchMcBioactivitySummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByCichemIdError.kt` |
| `SearchMcBioactivitySummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

