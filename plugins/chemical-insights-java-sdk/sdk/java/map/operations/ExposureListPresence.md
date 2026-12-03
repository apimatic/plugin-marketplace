<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureListPresence — operations

Accessor: `client.exposureListPresence()` · Async: `client.async().exposureListPresence()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureListPresence.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureListPresence.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### getListPresenceByCichemId

- **Route**: `GET /exposure/use/list-presence/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ListPresenceResponse getListPresenceByCichemId(GetListPresenceByCichemIdRequest request)`
  - builder: `GetListPresenceByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<ListPresenceResponse, GetListPresenceByCichemIdError> getListPresenceByCichemIdAsResult(GetListPresenceByCichemIdRequest request)`
- **Error**: `GetListPresenceByCichemIdException` holding `GetListPresenceByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetListPresenceByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetListPresenceByCichemIdRequest.kt` |
| `ListPresenceResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ListPresenceResponse.kt` |
| `GetListPresenceByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetListPresenceByCichemIdError.kt` |
| `GetListPresenceByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetListPresenceByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchListPresenceBatchByCichemId

- **Route**: `POST /exposure/use/list-presence/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ListPresenceFullSearchResponse searchListPresenceBatchByCichemId(SearchListPresenceBatchByCichemIdRequest request)`
  - builder: `SearchListPresenceBatchByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<ListPresenceFullSearchResponse, SearchListPresenceBatchByCichemIdError> searchListPresenceBatchByCichemIdAsResult(SearchListPresenceBatchByCichemIdRequest request)`
- **Error**: `SearchListPresenceBatchByCichemIdException` holding `SearchListPresenceBatchByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchListPresenceBatchByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchListPresenceBatchByCichemIdRequest.kt` |
| `ListPresenceBatchRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ListPresenceBatchRequest.kt` |
| `ListPresenceFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ListPresenceFullSearchResponse.kt` |
| `SearchListPresenceBatchByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchListPresenceBatchByCichemIdError.kt` |
| `SearchListPresenceBatchByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchListPresenceBatchByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

