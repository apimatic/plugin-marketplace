<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardTargetedAssaysBioactivity — operations

Accessor: `client.hazardTargetedAssaysBioactivity()` · Async: `client.async().hazardTargetedAssaysBioactivity()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysBioactivity.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysBioactivity.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchBioactivityByAeid

- **Route**: `GET /hazard/targeted-assays/bioactivity/search/by-aeid/{aeid}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `BioactivitySearchResponse searchBioactivityByAeid(SearchBioactivityByAeidRequest request)`
  - builder: `SearchBioactivityByAeidRequest.builder().aeid(…).build()`
- **Result**: `ApiResult<BioactivitySearchResponse, SearchBioactivityByAeidError> searchBioactivityByAeidAsResult(SearchBioactivityByAeidRequest request)`
- **Error**: `SearchBioactivityByAeidException` holding `SearchBioactivityByAeidError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchBioactivityByAeidRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchBioactivityByAeidRequest.kt` |
| `BioactivitySearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/BioactivitySearchResponse.kt` |
| `SearchBioactivityByAeidError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchBioactivityByAeidError.kt` |
| `SearchBioactivityByAeidException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchBioactivityByAeidError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

