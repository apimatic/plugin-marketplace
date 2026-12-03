<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureCdrConsumerSummary — operations

Accessor: `client.exposureCdrConsumerSummary()` · Async: `client.async().exposureCdrConsumerSummary()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureCdrConsumerSummary.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureCdrConsumerSummary.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchCdrConsumerSummaryByCichemId

- **Route**: `GET /exposure/use/cdr/consumer/summary/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `CdrConsumerSummaryResponse searchCdrConsumerSummaryByCichemId(SearchCdrConsumerSummaryByCichemIdRequest request)`
  - builder: `SearchCdrConsumerSummaryByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<CdrConsumerSummaryResponse, SearchCdrConsumerSummaryByCichemIdError> searchCdrConsumerSummaryByCichemIdAsResult(SearchCdrConsumerSummaryByCichemIdRequest request)`
- **Error**: `SearchCdrConsumerSummaryByCichemIdException` holding `SearchCdrConsumerSummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchCdrConsumerSummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCdrConsumerSummaryByCichemIdRequest.kt` |
| `CdrConsumerSummaryResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrConsumerSummaryResponse.kt` |
| `SearchCdrConsumerSummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerSummaryByCichemIdError.kt` |
| `SearchCdrConsumerSummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerSummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

