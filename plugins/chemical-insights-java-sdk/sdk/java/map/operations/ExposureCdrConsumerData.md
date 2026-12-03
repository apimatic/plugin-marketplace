<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureCdrConsumerData — operations

Accessor: `client.exposureCdrConsumerData()` · Async: `client.async().exposureCdrConsumerData()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureCdrConsumerData.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureCdrConsumerData.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchCdrConsumerDataBatchByCichemId

- **Route**: `POST /exposure/use/cdr/consumer/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `CdrConsumerDataFullSearchResponse searchCdrConsumerDataBatchByCichemId(SearchCdrConsumerDataBatchByCichemIdRequest request)`
  - builder: `SearchCdrConsumerDataBatchByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<CdrConsumerDataFullSearchResponse, SearchCdrConsumerDataBatchByCichemIdError> searchCdrConsumerDataBatchByCichemIdAsResult(SearchCdrConsumerDataBatchByCichemIdRequest request)`
- **Error**: `SearchCdrConsumerDataBatchByCichemIdException` holding `SearchCdrConsumerDataBatchByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchCdrConsumerDataBatchByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCdrConsumerDataBatchByCichemIdRequest.kt` |
| `CdrConsumerDataBatchRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrConsumerDataBatchRequest.kt` |
| `CdrConsumerDataFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrConsumerDataFullSearchResponse.kt` |
| `SearchCdrConsumerDataBatchByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerDataBatchByCichemIdError.kt` |
| `SearchCdrConsumerDataBatchByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerDataBatchByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchCdrConsumerDataByCichemId

- **Route**: `GET /exposure/use/cdr/consumer/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `CdrConsumerDataResponse searchCdrConsumerDataByCichemId(SearchCdrConsumerDataByCichemIdRequest request)`
  - builder: `SearchCdrConsumerDataByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<CdrConsumerDataResponse, SearchCdrConsumerDataByCichemIdError> searchCdrConsumerDataByCichemIdAsResult(SearchCdrConsumerDataByCichemIdRequest request)`
- **Error**: `SearchCdrConsumerDataByCichemIdException` holding `SearchCdrConsumerDataByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchCdrConsumerDataByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCdrConsumerDataByCichemIdRequest.kt` |
| `CdrConsumerDataResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrConsumerDataResponse.kt` |
| `SearchCdrConsumerDataByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerDataByCichemIdError.kt` |
| `SearchCdrConsumerDataByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerDataByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

