<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardTargetedAssaysScBioactivitySummary — operations

Accessor: `client.hazardTargetedAssaysScBioactivitySummary()` · Async: `client.async().hazardTargetedAssaysScBioactivitySummary()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysScBioactivitySummary.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysScBioactivitySummary.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchScBioactivitySummaryByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc/summary/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ScBioactivitySummarySearchResponse searchScBioactivitySummaryByCichemId(SearchScBioactivitySummaryByCichemIdRequest request)`
  - builder: `SearchScBioactivitySummaryByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<ScBioactivitySummarySearchResponse, SearchScBioactivitySummaryByCichemIdError> searchScBioactivitySummaryByCichemIdAsResult(SearchScBioactivitySummaryByCichemIdRequest request)`
- **Error**: `SearchScBioactivitySummaryByCichemIdException` holding `SearchScBioactivitySummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchScBioactivitySummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchScBioactivitySummaryByCichemIdRequest.kt` |
| `ScBioactivitySummarySearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ScBioactivitySummarySearchResponse.kt` |
| `SearchScBioactivitySummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByCichemIdError.kt` |
| `SearchScBioactivitySummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

