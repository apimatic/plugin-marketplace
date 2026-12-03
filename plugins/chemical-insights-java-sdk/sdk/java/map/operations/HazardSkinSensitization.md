<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardSkinSensitization — operations

Accessor: `client.hazardSkinSensitization()` · Async: `client.async().hazardSkinSensitization()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardSkinSensitization.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardSkinSensitization.kt` · 3 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchSkinSensitization

- **Route**: `GET /hazard/skin-sensitization/search`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `SkinSensitizationSummarySearchResponse searchSkinSensitization(SearchSkinSensitizationRequest request)`
  - builder: `SearchSkinSensitizationRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<SkinSensitizationSummarySearchResponse, SearchSkinSensitizationError> searchSkinSensitizationAsResult(SearchSkinSensitizationRequest request)`
- **Error**: `SearchSkinSensitizationException` holding `SearchSkinSensitizationError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchSkinSensitizationRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchSkinSensitizationRequest.kt` |
| `SkinSensitizationSummarySearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/SkinSensitizationSummarySearchResponse.kt` |
| `SearchSkinSensitizationError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationError.kt` |
| `SearchSkinSensitizationException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchSkinSensitizationBatchByCichemId

- **Route**: `POST /hazard/skin-sensitization/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `SkinSensitizationSummarySearchResponse searchSkinSensitizationBatchByCichemId(SearchSkinSensitizationBatchByCichemIdRequest request)`
  - builder: `SearchSkinSensitizationBatchByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<SkinSensitizationSummarySearchResponse, SearchSkinSensitizationBatchByCichemIdError> searchSkinSensitizationBatchByCichemIdAsResult(SearchSkinSensitizationBatchByCichemIdRequest request)`
- **Error**: `SearchSkinSensitizationBatchByCichemIdException` holding `SearchSkinSensitizationBatchByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchSkinSensitizationBatchByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchSkinSensitizationBatchByCichemIdRequest.kt` |
| `SkinSensitizationByCichemIdBatchRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/SkinSensitizationByCichemIdBatchRequest.kt` |
| `SkinSensitizationSummarySearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/SkinSensitizationSummarySearchResponse.kt` |
| `SearchSkinSensitizationBatchByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationBatchByCichemIdError.kt` |
| `SearchSkinSensitizationBatchByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationBatchByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchSkinSensitizationByCichemId

- **Route**: `GET /hazard/skin-sensitization/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `SkinSensitizationSummarySearchResponse searchSkinSensitizationByCichemId(SearchSkinSensitizationByCichemIdRequest request)`
  - builder: `SearchSkinSensitizationByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<SkinSensitizationSummarySearchResponse, SearchSkinSensitizationByCichemIdError> searchSkinSensitizationByCichemIdAsResult(SearchSkinSensitizationByCichemIdRequest request)`
- **Error**: `SearchSkinSensitizationByCichemIdException` holding `SearchSkinSensitizationByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchSkinSensitizationByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchSkinSensitizationByCichemIdRequest.kt` |
| `SkinSensitizationSummarySearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/SkinSensitizationSummarySearchResponse.kt` |
| `SearchSkinSensitizationByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationByCichemIdError.kt` |
| `SearchSkinSensitizationByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

