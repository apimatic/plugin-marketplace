<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureExposureInferences — operations

Accessor: `client.exposureExposureInferences()` · Async: `client.async().exposureExposureInferences()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureExposureInferences.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureExposureInferences.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### getExposureInferencesByCichemId

- **Route**: `GET /exposure/intake/inferences/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<ExposureInferencesFullResponse> getExposureInferencesByCichemId(GetExposureInferencesByCichemIdRequest request)`
  - builder: `GetExposureInferencesByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<ExposureInferencesFullResponse>, GetExposureInferencesByCichemIdError> getExposureInferencesByCichemIdAsResult(GetExposureInferencesByCichemIdRequest request)`
- **Error**: `GetExposureInferencesByCichemIdException` holding `GetExposureInferencesByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetExposureInferencesByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetExposureInferencesByCichemIdRequest.kt` |
| `ExposureInferencesFullResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureInferencesFullResponse.kt` |
| `GetExposureInferencesByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureInferencesByCichemIdError.kt` |
| `GetExposureInferencesByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureInferencesByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### getExposureInferencesByCichemIds

- **Route**: `POST /exposure/intake/inferences/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<ExposureInferencesFullResponse> getExposureInferencesByCichemIds(GetExposureInferencesByCichemIdsRequest request)`
  - builder: `GetExposureInferencesByCichemIdsRequest.builder().body(…).build()`
- **Result**: `ApiResult<List<ExposureInferencesFullResponse>, GetExposureInferencesByCichemIdsError> getExposureInferencesByCichemIdsAsResult(GetExposureInferencesByCichemIdsRequest request)`
- **Error**: `GetExposureInferencesByCichemIdsException` holding `GetExposureInferencesByCichemIdsError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetExposureInferencesByCichemIdsRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetExposureInferencesByCichemIdsRequest.kt` |
| `ExposureInferencesBatchRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureInferencesBatchRequest.kt` |
| `ExposureInferencesFullResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureInferencesFullResponse.kt` |
| `GetExposureInferencesByCichemIdsError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureInferencesByCichemIdsError.kt` |
| `GetExposureInferencesByCichemIdsException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureInferencesByCichemIdsError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

