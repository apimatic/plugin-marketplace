<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureIntakeExposurePathways — operations

Accessor: `client.exposureIntakeExposurePathways()` · Async: `client.async().exposureIntakeExposurePathways()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureIntakeExposurePathways.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureIntakeExposurePathways.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchExposurePathwaysBatchByCichemId

- **Route**: `POST /exposure/intake/pathways/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ExposurePathwaysFullSearchResponse searchExposurePathwaysBatchByCichemId(SearchExposurePathwaysBatchByCichemIdRequest request)`
  - builder: `SearchExposurePathwaysBatchByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<ExposurePathwaysFullSearchResponse, SearchExposurePathwaysBatchByCichemIdError> searchExposurePathwaysBatchByCichemIdAsResult(SearchExposurePathwaysBatchByCichemIdRequest request)`
- **Error**: `SearchExposurePathwaysBatchByCichemIdException` holding `SearchExposurePathwaysBatchByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchExposurePathwaysBatchByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchExposurePathwaysBatchByCichemIdRequest.kt` |
| `ExposurePathwaysBatchRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposurePathwaysBatchRequest.kt` |
| `ExposurePathwaysFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposurePathwaysFullSearchResponse.kt` |
| `SearchExposurePathwaysBatchByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchExposurePathwaysBatchByCichemIdError.kt` |
| `SearchExposurePathwaysBatchByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchExposurePathwaysBatchByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchExposurePathwaysByCichemId

- **Route**: `GET /exposure/intake/pathways/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ExposurePathwaysFullSearchResponse searchExposurePathwaysByCichemId(SearchExposurePathwaysByCichemIdRequest request)`
  - builder: `SearchExposurePathwaysByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<ExposurePathwaysFullSearchResponse, SearchExposurePathwaysByCichemIdError> searchExposurePathwaysByCichemIdAsResult(SearchExposurePathwaysByCichemIdRequest request)`
- **Error**: `SearchExposurePathwaysByCichemIdException` holding `SearchExposurePathwaysByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchExposurePathwaysByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchExposurePathwaysByCichemIdRequest.kt` |
| `ExposurePathwaysFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposurePathwaysFullSearchResponse.kt` |
| `SearchExposurePathwaysByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchExposurePathwaysByCichemIdError.kt` |
| `SearchExposurePathwaysByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchExposurePathwaysByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

