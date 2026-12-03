<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureFunctionalUse — operations

Accessor: `client.exposureFunctionalUse()` · Async: `client.async().exposureFunctionalUse()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureFunctionalUse.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureFunctionalUse.kt` · 4 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchCollectedFunctionalUseBatchByCichemId

- **Route**: `POST /exposure/use/functional/collected/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `FunctionalUseFullSearchResponse searchCollectedFunctionalUseBatchByCichemId(SearchCollectedFunctionalUseBatchByCichemIdRequest request)`
  - builder: `SearchCollectedFunctionalUseBatchByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<FunctionalUseFullSearchResponse, SearchCollectedFunctionalUseBatchByCichemIdError> searchCollectedFunctionalUseBatchByCichemIdAsResult(SearchCollectedFunctionalUseBatchByCichemIdRequest request)`
- **Error**: `SearchCollectedFunctionalUseBatchByCichemIdException` holding `SearchCollectedFunctionalUseBatchByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchCollectedFunctionalUseBatchByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCollectedFunctionalUseBatchByCichemIdRequest.kt` |
| `FunctionalUseBatchRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/FunctionalUseBatchRequest.kt` |
| `FunctionalUseFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/FunctionalUseFullSearchResponse.kt` |
| `SearchCollectedFunctionalUseBatchByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCollectedFunctionalUseBatchByCichemIdError.kt` |
| `SearchCollectedFunctionalUseBatchByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCollectedFunctionalUseBatchByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchCollectedFunctionalUseByCichemId

- **Route**: `GET /exposure/use/functional/collected/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `FunctionalUseResponse searchCollectedFunctionalUseByCichemId(SearchCollectedFunctionalUseByCichemIdRequest request)`
  - builder: `SearchCollectedFunctionalUseByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<FunctionalUseResponse, SearchCollectedFunctionalUseByCichemIdError> searchCollectedFunctionalUseByCichemIdAsResult(SearchCollectedFunctionalUseByCichemIdRequest request)`
- **Error**: `SearchCollectedFunctionalUseByCichemIdException` holding `SearchCollectedFunctionalUseByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchCollectedFunctionalUseByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCollectedFunctionalUseByCichemIdRequest.kt` |
| `FunctionalUseResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/FunctionalUseResponse.kt` |
| `SearchCollectedFunctionalUseByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCollectedFunctionalUseByCichemIdError.kt` |
| `SearchCollectedFunctionalUseByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCollectedFunctionalUseByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchPredictedFunctionalUseBatchByCichemId

- **Route**: `POST /exposure/use/functional/predicted/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `PredictedFunctionalUseFullSearchResponse searchPredictedFunctionalUseBatchByCichemId(SearchPredictedFunctionalUseBatchByCichemIdRequest request)`
  - builder: `SearchPredictedFunctionalUseBatchByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<PredictedFunctionalUseFullSearchResponse, SearchPredictedFunctionalUseBatchByCichemIdError> searchPredictedFunctionalUseBatchByCichemIdAsResult(SearchPredictedFunctionalUseBatchByCichemIdRequest request)`
- **Error**: `SearchPredictedFunctionalUseBatchByCichemIdException` holding `SearchPredictedFunctionalUseBatchByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchPredictedFunctionalUseBatchByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchPredictedFunctionalUseBatchByCichemIdRequest.kt` |
| `PredictedFunctionalUseBatchRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/PredictedFunctionalUseBatchRequest.kt` |
| `PredictedFunctionalUseFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/PredictedFunctionalUseFullSearchResponse.kt` |
| `SearchPredictedFunctionalUseBatchByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPredictedFunctionalUseBatchByCichemIdError.kt` |
| `SearchPredictedFunctionalUseBatchByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPredictedFunctionalUseBatchByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchPredictedFunctionalUseByCichemId

- **Route**: `GET /exposure/use/functional/predicted/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `PredictedFunctionalUseResponse searchPredictedFunctionalUseByCichemId(SearchPredictedFunctionalUseByCichemIdRequest request)`
  - builder: `SearchPredictedFunctionalUseByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<PredictedFunctionalUseResponse, SearchPredictedFunctionalUseByCichemIdError> searchPredictedFunctionalUseByCichemIdAsResult(SearchPredictedFunctionalUseByCichemIdRequest request)`
- **Error**: `SearchPredictedFunctionalUseByCichemIdException` holding `SearchPredictedFunctionalUseByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchPredictedFunctionalUseByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchPredictedFunctionalUseByCichemIdRequest.kt` |
| `PredictedFunctionalUseResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/PredictedFunctionalUseResponse.kt` |
| `SearchPredictedFunctionalUseByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPredictedFunctionalUseByCichemIdError.kt` |
| `SearchPredictedFunctionalUseByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPredictedFunctionalUseByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

