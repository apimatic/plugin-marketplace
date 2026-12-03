<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardTargetedAssaysMinimumBioactivity — operations

Accessor: `client.hazardTargetedAssaysMinimumBioactivity()` · Async: `client.async().hazardTargetedAssaysMinimumBioactivity()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysMinimumBioactivity.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysMinimumBioactivity.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchMinimumBioactivityByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/minimum/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `MinimumBioactivitySearchResponse searchMinimumBioactivityByCichemId(SearchMinimumBioactivityByCichemIdRequest request)`
  - builder: `SearchMinimumBioactivityByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<MinimumBioactivitySearchResponse, SearchMinimumBioactivityByCichemIdError> searchMinimumBioactivityByCichemIdAsResult(SearchMinimumBioactivityByCichemIdRequest request)`
- **Error**: `SearchMinimumBioactivityByCichemIdException` holding `SearchMinimumBioactivityByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchMinimumBioactivityByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchMinimumBioactivityByCichemIdRequest.kt` |
| `MinimumBioactivitySearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/MinimumBioactivitySearchResponse.kt` |
| `SearchMinimumBioactivityByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMinimumBioactivityByCichemIdError.kt` |
| `SearchMinimumBioactivityByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMinimumBioactivityByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

