<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureCdrIndustrialData — operations

Accessor: `client.exposureCdrIndustrialData()` · Async: `client.async().exposureCdrIndustrialData()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureCdrIndustrialData.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureCdrIndustrialData.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchCdrIndustrialDataBatchByCichemId

- **Route**: `POST /exposure/use/cdr/industrial/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `CdrIndustrialDataFullSearchResponse searchCdrIndustrialDataBatchByCichemId(SearchCdrIndustrialDataBatchByCichemIdRequest request)`
  - builder: `SearchCdrIndustrialDataBatchByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<CdrIndustrialDataFullSearchResponse, SearchCdrIndustrialDataBatchByCichemIdError> searchCdrIndustrialDataBatchByCichemIdAsResult(SearchCdrIndustrialDataBatchByCichemIdRequest request)`
- **Error**: `SearchCdrIndustrialDataBatchByCichemIdException` holding `SearchCdrIndustrialDataBatchByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchCdrIndustrialDataBatchByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCdrIndustrialDataBatchByCichemIdRequest.kt` |
| `CdrIndustrialDataBatchRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrIndustrialDataBatchRequest.kt` |
| `CdrIndustrialDataFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrIndustrialDataFullSearchResponse.kt` |
| `SearchCdrIndustrialDataBatchByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialDataBatchByCichemIdError.kt` |
| `SearchCdrIndustrialDataBatchByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialDataBatchByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchCdrIndustrialDataByCichemId

- **Route**: `GET /exposure/use/cdr/industrial/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `CdrIndustrialDataResponse searchCdrIndustrialDataByCichemId(SearchCdrIndustrialDataByCichemIdRequest request)`
  - builder: `SearchCdrIndustrialDataByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<CdrIndustrialDataResponse, SearchCdrIndustrialDataByCichemIdError> searchCdrIndustrialDataByCichemIdAsResult(SearchCdrIndustrialDataByCichemIdRequest request)`
- **Error**: `SearchCdrIndustrialDataByCichemIdException` holding `SearchCdrIndustrialDataByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchCdrIndustrialDataByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCdrIndustrialDataByCichemIdRequest.kt` |
| `CdrIndustrialDataResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrIndustrialDataResponse.kt` |
| `SearchCdrIndustrialDataByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialDataByCichemIdError.kt` |
| `SearchCdrIndustrialDataByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialDataByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

