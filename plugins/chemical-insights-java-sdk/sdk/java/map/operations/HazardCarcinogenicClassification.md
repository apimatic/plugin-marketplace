<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardCarcinogenicClassification — operations

Accessor: `client.hazardCarcinogenicClassification()` · Async: `client.async().hazardCarcinogenicClassification()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardCarcinogenicClassification.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardCarcinogenicClassification.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchCarcinogenicClassificationBatchByCichemId

- **Route**: `POST /hazard/carcinogenic-classifications/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `CarcinogenicClassificationSearchResponse searchCarcinogenicClassificationBatchByCichemId(SearchCarcinogenicClassificationBatchByCichemIdRequest request)`
  - builder: `SearchCarcinogenicClassificationBatchByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<CarcinogenicClassificationSearchResponse, SearchCarcinogenicClassificationBatchByCichemIdError> searchCarcinogenicClassificationBatchByCichemIdAsResult(SearchCarcinogenicClassificationBatchByCichemIdRequest request)`
- **Error**: `SearchCarcinogenicClassificationBatchByCichemIdException` holding `SearchCarcinogenicClassificationBatchByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchCarcinogenicClassificationBatchByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCarcinogenicClassificationBatchByCichemIdRequest.kt` |
| `CarcinogenicClassificationBatchByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/CarcinogenicClassificationBatchByCichemIdRequest.kt` |
| `CarcinogenicClassificationSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/CarcinogenicClassificationSearchResponse.kt` |
| `SearchCarcinogenicClassificationBatchByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCarcinogenicClassificationBatchByCichemIdError.kt` |
| `SearchCarcinogenicClassificationBatchByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCarcinogenicClassificationBatchByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchCarcinogenicClassificationByCichemId

- **Route**: `GET /hazard/carcinogenic-classifications/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `CarcinogenicClassificationSearchResponse searchCarcinogenicClassificationByCichemId(SearchCarcinogenicClassificationByCichemIdRequest request)`
  - builder: `SearchCarcinogenicClassificationByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<CarcinogenicClassificationSearchResponse, SearchCarcinogenicClassificationByCichemIdError> searchCarcinogenicClassificationByCichemIdAsResult(SearchCarcinogenicClassificationByCichemIdRequest request)`
- **Error**: `SearchCarcinogenicClassificationByCichemIdException` holding `SearchCarcinogenicClassificationByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchCarcinogenicClassificationByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCarcinogenicClassificationByCichemIdRequest.kt` |
| `CarcinogenicClassificationSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/CarcinogenicClassificationSearchResponse.kt` |
| `SearchCarcinogenicClassificationByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCarcinogenicClassificationByCichemIdError.kt` |
| `SearchCarcinogenicClassificationByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCarcinogenicClassificationByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

